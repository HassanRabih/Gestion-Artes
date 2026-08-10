const API_URL = "http://localhost:8080/api";

const formulario = document.querySelector("form");

formulario.addEventListener("submit", async function (event) {
    event.preventDefault();

    const correo = document.querySelector("#correo").value.trim();
    const contrasena = document.querySelector("#contrasena").value.trim();

    if (!correo || !contrasena) {
        alert("Por favor, ingresa el correo y la contraseña.");
        return;
    }

    const boton = document.querySelector(".btn-login");

    boton.disabled = true;
    boton.textContent = "Iniciando sesión...";

    try {
        const respuesta = await fetch(`${API_URL}/usuarios/login`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                correo: correo,
                contrasena: contrasena
            })
        });

        const datos = await respuesta.json();

        if (respuesta.ok && datos.success) {

            // Guardamos información básica de la sesión
            localStorage.setItem("usuarioCorreo", correo);
            localStorage.setItem("usuarioAutenticado", "true");

            // Redirigir al dashboard
            window.location.href = "Dashboard.html";

        } else {
            alert(datos.message || "Correo o contraseña incorrectos.");
        }

    } catch (error) {

        console.error("Error al conectar con el servidor:", error);

        alert(
            "No fue posible conectar con el servidor. " +
            "Verifica que el backend de Spring Boot esté ejecutándose."
        );

    } finally {

        boton.disabled = false;
        boton.textContent = "Iniciar sesión";
    }
});