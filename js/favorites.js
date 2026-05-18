async function loadFavorites() {
    try {
        const response = await fetch("http://localhost:8080/getFavorites");
        const favs = await response.json();
        
        const container = document.getElementById("favoritesContainer");
        const emptyStateSection = document.querySelector(".empty-state");
        
        if (!container) return;
        container.innerHTML = "";

        if (favs.length === 0) {
            if (emptyStateSection) emptyStateSection.style.display = "block";
            return;
        } else {
            if (emptyStateSection) emptyStateSection.style.display = "none";
        }

        favs.forEach((tool) => {
            const card = document.createElement("div");
            card.classList.add("tool-card");
            
            card.innerHTML = `
                <img src="${tool.image_url}" alt="${tool.tool_name}" class="tool-logo" style="width:50px; height:50px; display:block; margin:0 auto 10px;">
                <h3>${tool.tool_name}</h3>
                <p>⭐ ${tool.rating}</p>
                
                <div class="card-buttons" style="display:flex; justify-content:space-around; align-items:center; margin-top:15px; gap:10px;">
                    <a href="${tool.details_url}" class="details-btn">View Details</a>
                    <button class="remove-btn" onclick="removeFavorite(${tool.tool_id})" style="background-color: #e74c3c; color: white; border:none; padding:8px 16px; border-radius:6px; cursor:pointer; flex:1; font-weight:500;">
                        ❌ Remove
                    </button>
                </div>
            `;
            container.appendChild(card);
        });
    } catch (error) {
        console.error("Error loading favorites:", error);
    }
}

// REAL Database removal function!
async function removeFavorite(toolId) {
    try {
        const response = await fetch(`http://localhost:8080/removeFavorite?id=${toolId}`);
        if(response.ok) {
            // Instantly refresh the screen after removing from DB
            loadFavorites(); 
        }
    } catch(e) {
        console.log("Error removing:", e);
    }
}

loadFavorites();