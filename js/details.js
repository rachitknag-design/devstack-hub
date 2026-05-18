document.addEventListener("DOMContentLoaded", () => {
    const favButton = document.querySelector(".fav-btn");
    
    if (!favButton) {
        console.error("Favorite button element not found on this page.");
        return;
    }

    favButton.addEventListener("click", async () => {
        // Read the custom data attribute embedded on the button
        const toolId = favButton.getAttribute("data-tool-id");
        
        if (!toolId) {
            console.error("Missing data-tool-id attribute on the button configuration.");
            alert("Error: Tool configuration signature could not be read.");
            return;
        }

        console.log(`Sending addFavorite request from details view for Tool ID: ${toolId}`);

        try {
            // Speak directly with your fresh bulletproof Java backend endpoint
            const response = await fetch(`http://localhost:8080/addFavorite?id=${toolId}`);
            
            if (response.ok) {
                // Instantly update the button state gracefully on success
                favButton.innerText = "❤️ Saved to Favorites";
                favButton.style.backgroundColor = "#e74c3c";
                favButton.disabled = true;
            } else {
                console.error("Backend server rejected transaction status:", response.status);
                alert("Could not add to favorites. Server returned status: " + response.status);
            }
        } catch (error) {
            console.error("Network interface connection failure:", error);
            alert("Backend server connection failed. Is your Java application running on port 8080?");
        }
    });
});