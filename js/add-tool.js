// Paste your domain prefix right here
    const BACKEND_URL = "https://reliably-daytime-bacon.ngrok-free.dev";
    const baseUrl = `${BACKEND_URL}/createTool`;
    

document.getElementById("addToolForm").addEventListener("submit", async (e) => {
    e.preventDefault();

    const name = document.getElementById("formName").value.trim();
    const company = document.getElementById("formCompany").value.trim();
    const description = document.getElementById("formDescription").value.trim();
    const category = document.getElementById("formCategory").value;
    const license = document.getElementById("formLicense").value;
    const releaseYear = document.getElementById("formReleaseYear").value.trim();
    const rating = document.getElementById("formRating").value.trim();
    const platforms = document.getElementById("formPlatforms").value.trim();
    
    // Extract the local filename from the file upload element path
    const fileInput = document.getElementById("formLogoFile");
    const filename = fileInput.files[0] ? fileInput.files[0].name : "default.png";
    const finalImageUrl = `./assets/logo/${filename}`;

    // IMPORTANT: Every tool now links to the same unified dynamic details layout page
    const finalDetailsUrl = `details.html?id=DYNAMIC`;

    const baseUrl = "http://localhost:8080/createTool";
    const queryString = `?name=${encodeURIComponent(name)}` +
                        `&company=${encodeURIComponent(company)}` +
                        `&description=${encodeURIComponent(description)}` +
                        `&category=${encodeURIComponent(category)}` +
                        `&license=${encodeURIComponent(license)}` +
                        `&releaseYear=${releaseYear}` +
                        `&rating=${rating}` +
                        `&image=${encodeURIComponent(finalImageUrl)}` +
                        `&details=${encodeURIComponent(finalDetailsUrl)}` +
                        `&platforms=${encodeURIComponent(platforms)}`;

    try {
        const response = await fetch(baseUrl + queryString);
        if (response.ok) {
            alert("🎉 Success! Custom tool written into your database repository mapping successfully!");
            window.location.href = "browse.html";
        } else {
            alert("Submission error from server handler: " + response.status);
        }
    } catch(err) {
        console.error("Network issue:", err);
        alert("Failed to connect to backend engine container.");
    }
});