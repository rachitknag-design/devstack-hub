import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class ToolServer {

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/tools", new ToolHandler());
        server.createContext("/addFavorite", new AddFavoriteHandler());
        server.createContext("/getFavorites", new GetFavoritesHandler());
        server.createContext("/removeFavorite", new RemoveFavoriteHandler());
        server.createContext("/createTool", new CreateToolHandler());
        server.createContext("/getSingleTool", new GetSingleToolHandler()); // New Dynamic Lookup Route

        server.setExecutor(null);
        server.start();

        System.out.println("🚀 Dynamic Global Production Engine Active on Port 8080");
    }

    // Reusable CORS configuration injector helper
    private static void applyCorsHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS, DELETE");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type, Authorization, ngrok-skip-browser-warning");
        
        // This line tells the browser to bypass ngrok's built-in anti-phishing interstitial intercept page
        exchange.getResponseHeaders().add("ngrok-skip-browser-warning", "true");
    }

    // ================= BROWSE CORES LOADER =================
    static class ToolHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) {
            try {
                applyCorsHeaders(exchange);
                Connection conn = DBConnection.getConnection();
                String query = "SELECT * FROM software_tools";
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query);

                StringBuilder json = new StringBuilder("[");
                while (rs.next()) {
                    json.append("{")
                        .append("\"tool_id\":").append(rs.getInt("tool_id")).append(",")
                        .append("\"tool_name\":\"").append(rs.getString("tool_name")).append("\",")
                        .append("\"rating\":").append(rs.getDouble("rating")).append(",")
                        .append("\"category\":\"").append(rs.getString("category") != null ? rs.getString("category") : "IDE").append("\",")
                        .append("\"image_url\":\"").append(rs.getString("image_url")).append("\",")
                        .append("\"details_url\":\"").append(rs.getString("details_url")).append("\"")
                        .append("},");
                }
                if (json.length() > 1) { json.setLength(json.length() - 1); }
                json.append("]");

                byte[] responseBytes = json.toString().getBytes();
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, responseBytes.length);
                exchange.getResponseBody().write(responseBytes);
                exchange.getResponseBody().close();
                conn.close();
            } catch (Exception e) {
                System.out.println("❌ Error ToolHandler: " + e.getMessage());
            }
        }
    }

    // ================= DYNAMIC SINGLE TOOL DATA LOOKUP =================
    // ================= DYNAMIC SINGLE TOOL DATA LOOKUP =================
    static class GetSingleToolHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) {
            try {
                // CRITICAL FIX: Inject the CORS headers immediately!
                applyCorsHeaders(exchange);
                
                // If the browser sends an OPTIONS pre-flight check, handle it cleanly
                if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                    exchange.sendResponseHeaders(204, -1);
                    return;
                }

                String query = exchange.getRequestURI().getQuery();
                int toolId = -1;
                if (query != null && query.contains("id=")) {
                    toolId = Integer.parseInt(query.split("id=")[1]);
                }

                String jsonResponse = "{}";
                if (toolId != -1) {
                    Connection conn = DBConnection.getConnection();
                    String sql = "SELECT * FROM software_tools WHERE tool_id = ?";
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.setInt(1, toolId);
                    ResultSet rs = pstmt.executeQuery();

                    if (rs.next()) {
                        jsonResponse = "{"
                            + "\"tool_id\":" + rs.getInt("tool_id") + ","
                            + "\"tool_name\":\"" + rs.getString("tool_name") + "\","
                            + "\"company\":\"" + (rs.getString("company") != null ? rs.getString("company") : "Unknown") + "\","
                            + "\"description\":\"" + (rs.getString("description") != null ? rs.getString("description").replace("\"", "\\\"") : "") + "\","
                            + "\"category\":\"" + rs.getString("category") + "\","
                            + "\"license\":\"" + (rs.getString("license") != null ? rs.getString("license") : "Free") + "\","
                            + "\"release_year\":" + rs.getInt("release_year") + ","
                            + "\"rating\":" + rs.getDouble("rating") + ","
                            + "\"platforms\":\"" + (rs.getString("platforms") != null ? rs.getString("platforms") : "Windows") + "\","
                            + "\"image_url\":\"" + rs.getString("image_url") + "\""
                            + "}";
                    }
                    rs.close();
                    pstmt.close();
                    conn.close();
                }

                byte[] responseBytes = jsonResponse.getBytes();
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, responseBytes.length);
                exchange.getResponseBody().write(responseBytes);
                exchange.getResponseBody().close();
            } catch (Exception e) {
                System.out.println("❌ Error Single Tool Parsing Trace: " + e.getMessage());
            }
        }
    }

    // ================= ADD TO FAVORITES HANDLER =================
    static class AddFavoriteHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) {
            try {
                applyCorsHeaders(exchange);
                String query = exchange.getRequestURI().getQuery();
                int toolId = -1;
                if (query != null && query.contains("id=")) {
                    toolId = Integer.parseInt(query.split("id=")[1]);
                }

                if (toolId != -1) {
                    Connection conn = DBConnection.getConnection();
                    String sql = "INSERT INTO favorites (user_id, tool_id) VALUES (1, ?) ON DUPLICATE KEY UPDATE tool_id = tool_id";
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.setInt(1, toolId);
                    pstmt.executeUpdate();
                    pstmt.close();
                    conn.close();
                }
                byte[] responseBytes = "{\"status\":\"success\"}".getBytes();
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, responseBytes.length);
                exchange.getResponseBody().write(responseBytes);
                exchange.getResponseBody().close();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    // ================= GET SAVED FAVORITES HANDLER =================
    static class GetFavoritesHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) {
            try {
                applyCorsHeaders(exchange);
                Connection conn = DBConnection.getConnection();
                String query = "SELECT t.* FROM favorites f JOIN software_tools t ON f.tool_id = t.tool_id WHERE f.user_id = 1";
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query);

                StringBuilder json = new StringBuilder("[");
                while (rs.next()) {
                    json.append("{")
                        .append("\"tool_id\":").append(rs.getInt("tool_id")).append(",")
                        .append("\"tool_name\":\"").append(rs.getString("tool_name")).append("\",")
                        .append("\"rating\":").append(rs.getDouble("rating")).append(",")
                        .append("\"image_url\":\"").append(rs.getString("image_url")).append("\",")
                        .append("\"details_url\":\"").append("details.html?id=" + rs.getInt("tool_id")).append("\"")
                        .append("},");
                }
                if (json.length() > 1) { json.setLength(json.length() - 1); }
                json.append("]");

                byte[] response = json.toString().getBytes();
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, response.length);
                exchange.getResponseBody().write(response);
                exchange.getResponseBody().close();
                conn.close();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    // ================= REMOVE FAVORITE HANDLER =================
    static class RemoveFavoriteHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) {
            try {
                applyCorsHeaders(exchange);
                String query = exchange.getRequestURI().getQuery();
                int toolId = -1;
                if (query != null && query.contains("id=")) {
                    toolId = Integer.parseInt(query.split("id=")[1]);
                }

                if (toolId != -1) {
                    Connection conn = DBConnection.getConnection();
                    String sql = "DELETE FROM favorites WHERE user_id = 1 AND tool_id = ?";
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.setInt(1, toolId);
                    pstmt.executeUpdate();
                    pstmt.close();
                    conn.close();
                }
                byte[] responseBytes = "{\"status\":\"success\"}".getBytes();
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, responseBytes.length);
                exchange.getResponseBody().write(responseBytes);
                exchange.getResponseBody().close();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    // ================= FULL SQL REPOSITORY WRITER ENGINE =================
    static class CreateToolHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) {
            try {
                applyCorsHeaders(exchange);
                String query = exchange.getRequestURI().getQuery();
                java.util.Map<String, String> params = new java.util.HashMap<>();
                
                if (query != null) {
                    for (String param : query.split("&")) {
                        String[] entry = param.split("=");
                        if (entry.length > 1) {
                            params.put(entry[0], java.net.URLDecoder.decode(entry[1], "UTF-8"));
                        }
                    }
                }

                String name = params.get("name");
                String company = params.get("company");
                String description = params.get("description");
                String category = params.get("category");
                String license = params.get("license");
                int releaseYear = params.containsKey("releaseYear") ? Integer.parseInt(params.get("releaseYear")) : 2026;
                double rating = params.containsKey("rating") ? Double.parseDouble(params.get("rating")) : 4.5;
                String imageUrl = params.get("image");
                String platforms = params.get("platforms");

                if (name != null) {
                    Connection conn = DBConnection.getConnection();
                    String sql = "INSERT INTO software_tools (tool_name, company, description, category, license, release_year, rating, platforms, image_url, details_url) " +
                                 "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                    
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.setString(1, name);
                    pstmt.setString(2, company);
                    pstmt.setString(3, description);
                    pstmt.setString(4, category);
                    pstmt.setString(5, license);
                    pstmt.setInt(6, releaseYear);
                    pstmt.setDouble(7, rating);
                    pstmt.setString(8, platforms);
                    pstmt.setString(9, imageUrl);
                    
                    // Set details link dynamically pointing back to the core data row ID
                    pstmt.setString(10, "details.html"); 
                    
                    pstmt.executeUpdate();
                    pstmt.close();
                    conn.close();
                    System.out.println("📦 Production Log: Fully spec'd custom tool record successfully written for: " + name);
                }

                byte[] responseBytes = "{\"status\":\"success\"}".getBytes();
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, responseBytes.length);
                exchange.getResponseBody().write(responseBytes);
                exchange.getResponseBody().close();
            } catch (Exception e) {
                System.out.println("❌ Error inside CreateToolHandler: " + e.getMessage());
            }
        }
    }
}