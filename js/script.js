const BACKEND_URL = "https://reliably-daytime-bacon.ngrok-free.dev";

let allTools = []; 
let userFavorites = []; // Holds current session favorites tracking arrays

async function loadTools() {
    try {
        // Fetch saved items with the ngrok bypass header
        const favsResponse = await fetch(`${BACKEND_URL}/getFavorites`, {
            headers: { 'ngrok-skip-browser-warning': 'true' }
        });
        if (favsResponse.ok) {
            userFavorites = await favsResponse.json();
        }
        
        // Fetch all tools catalog with the ngrok bypass header
        const response = await fetch(`${BACKEND_URL}/tools`, {
            headers: { 'ngrok-skip-browser-warning': 'true' }
        });
        allTools = await response.json();
        
        displayTools(allTools); 
        setupFilters();
    } catch (error) {
        console.error("Error running application loader stack:", error);
    }
}

function displayTools(toolsToRender) {
    const container = document.getElementById("toolsContainer");
    if (!container) return;
    
    container.innerHTML = "";

    if (toolsToRender.length === 0) {
        container.innerHTML = "<p style='color: #fff; text-align: center; width: 100%;'>No matching tools found.</p>";
        return;
    }

    // Build unique tracking map array of IDs currently inside favorites table layout
    const favoriteIds = userFavorites.map(fav => fav.tool_id);

    toolsToRender.forEach((tool) => {
        const card = document.createElement("div");
        card.classList.add("tool-card");
        
        // Check if this tool is inside your user database favorites array rows data
        const isAlreadyFavorited = favoriteIds.includes(tool.tool_id);
        
        // Set up custom variable button properties depending on status signature
        const btnText = isAlreadyFavorited ? "❤️ Saved" : "Add to Favorites";
        const btnStyle = isAlreadyFavorited ? "background-color: #e74c3c; disabled: true;" : "";
        const isDisabled = isAlreadyFavorited ? "disabled" : "";

        card.innerHTML = `
            <img src="${tool.image_url}" alt="${tool.tool_name}" class="tool-logo" style="width:50px; height:50px; display:block; margin:0 auto 10px; object-fit: contain;">
            <h3>${tool.tool_name}</h3>
            <p>⭐ ${tool.rating}</p>
            
            <div class="card-buttons" style="display:flex; justify-content:space-around; align-items:center; margin-top:15px; gap: 10px;">
                <a href="details.html?id=${tool.tool_id}" class="details-btn">View Details</a>
                <button class="fav-btn" style="${btnStyle}" ${isDisabled} onclick="addFavorite(event, ${tool.tool_id})">${btnText}</button>
            </div>`;
        container.appendChild(card);
    });
}

function setupFilters() {
    const searchInput = document.getElementById("searchInput");
    const categorySelect = document.getElementById("categoryFilter");

    if (!searchInput || !categorySelect) {
        console.error("Filter inputs are missing from your HTML structure!");
        return;
    }

    function performFilter() {
        const query = searchInput.value.toLowerCase().trim();
        const selectedCategory = categorySelect.value.trim(); // Reads exactly 'all', 'IDE', 'DevOps', etc.

        console.log("Filtering system running: Query =", query, "| Category =", selectedCategory);

        const filtered = allTools.filter(tool => {
            // 1. Safe Name Filtering
            const toolName = tool.tool_name ? tool.tool_name.toLowerCase() : "";
            const matchesSearch = toolName.includes(query);
            
            // 2. Category Filtering (Handles 'all' or exact database column string matches)
            if (selectedCategory === "all" || selectedCategory === "") {
                return matchesSearch;
            }
            
            const toolCategory = tool.category ? tool.category : "";
            const matchesCategory = (toolCategory.toLowerCase() === selectedCategory.toLowerCase());
            
            return matchesSearch && matchesCategory;
        });

        displayTools(filtered);
    }

    // Attach immediate real-time event loops
    searchInput.addEventListener("input", performFilter);
    categorySelect.addEventListener("change", performFilter);
}

loadTools();

// ================= ADD FAVORITE =================
async function addFavorite(event, toolId) {
    try {
        const response = await fetch(`http://localhost:8080/addFavorite?id=${toolId}`);
        if (response.ok) {
            const clickedButton = event.target;
            clickedButton.innerText = "❤️ Saved";
            clickedButton.style.backgroundColor = "#e74c3c";
            clickedButton.disabled = true;
        } else {
            alert("Failed to save.");
        }
    } catch (error) {
        alert("Server not running!");
    }
}