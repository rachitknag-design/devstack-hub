public class Main {
    public static void main(String[] args) {
        try {
            ToolServer.main(args); 
        } catch (Exception e) {
            System.out.println("Error starting server: " + e.getMessage());
        }
    }
}