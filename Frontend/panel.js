// Obtener token
const token = localStorage.getItem("jwt");

// Si no está logueado → volver al login
if (!token) {
    window.location.href = "index.html";
}

async function loadPanel() {
    try {
        const res = await fetch("http://localhost:8080/admin/panel", {
            headers: {
                "Authorization": "Bearer " + token
            }
        });

        if (!res.ok) {
            document.getElementById("panelMsg").innerText = "Acceso denegado";
            return;
        }

        const data = await res.json();

        const form = document.getElementById("jsonForm");
        form.innerHTML = ""; // Limpiar

        // Crear inputs de solo lectura según el JSON recibido
        for (const key in data) {
            const label = document.createElement("label");
            label.textContent = key;

            const input = document.createElement("input");
            input.value = data[key];
            input.readOnly = true;

            form.appendChild(label);
            form.appendChild(input);
        }

    } catch (e) {
        document.getElementById("panelMsg").innerText = "Error conectando al servidor";
    }
}

// Cerrar sesión
function logout() {
    localStorage.removeItem("jwt");
    window.location.href = "index.html";
}

// Ejecutar al entrar
loadPanel();
