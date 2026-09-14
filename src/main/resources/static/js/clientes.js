
const API_URL = "http://localhost:8080/api";

console.log("clientes.js cargado");

async function cargarClientes() {

    try {

        const respuesta = await fetch(`${API_URL}/empresas`);

        console.log("Código de respuesta:", respuesta.status);

        const clientes = await respuesta.json();

        console.log("Clientes recibidos:", clientes);

        const tabla = document.querySelector("#tablaClientes");

        tabla.innerHTML = "";

        clientes.forEach(cliente => {

            const fila = document.createElement("tr");

            fila.innerHTML = `
                <td>${cliente.idempresacliente}</td>
                <td>${cliente.nombre}</td>
                <td>${cliente.nit}</td>
                <td>${cliente.telefono || ""}</td>
                <td><button class="btn-editar" data-id="${cliente.idempresacliente}">Editar</button></td>
                <td><button class="btn-eliminar" data-id="${cliente.idempresacliente}">Eliminar</button></td>
            `;

            tabla.appendChild(fila);
        });

    } catch (error) {

        console.error("Error al cargar clientes:", error);

    }
}

cargarClientes();

const btnAgregarCliente = document.querySelector("#btnAgregarCliente");
const formularioCliente = document.querySelector("#formularioCliente");

btnAgregarCliente.addEventListener("click", function() {
    formularioCliente.style.display = "block";
});

const formCliente = document.querySelector("#formCliente");

formCliente.addEventListener("submit", async function(event) {

    event.preventDefault();

    const cliente = {
        nombre: document.querySelector("#nombre").value.trim(),
        nit: document.querySelector("#nit").value.trim(),
        direccion: document.querySelector("#direccion").value.trim(),
        telefono: document.querySelector("#telefono").value.trim()
    };

    console.log("Cliente a registrar:", cliente);

try {

    let respuesta;

    if (clienteEditando) {

        respuesta = await fetch(`${API_URL}/empresas/${clienteEditando}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(cliente)
        });

    } else {

        respuesta = await fetch(`${API_URL}/empresas`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(cliente)
        });

    }

    console.log("Código de respuesta:", respuesta.status);
    if (respuesta.status === 400) {
    alert("El NIT ingresado ya se encuentra registrado.");
    return;
}
    const datos = await respuesta.json();

    console.log("Respuesta del servidor:", datos);

    if (respuesta.ok) {

        alert(
            clienteEditando
                ? "Cliente actualizado correctamente"
                : "Cliente registrado correctamente"
        );

        formCliente.reset();

        formularioCliente.style.display = "none";

        clienteEditando = null;

        cargarClientes();

    } else {

        alert("No fue posible guardar el cliente");

    }

} catch (error) {

    console.error("Error al guardar cliente:", error);

    alert("Error de conexión con el servidor");

}

});

let clienteEditando = null;
document.addEventListener("click", async function(event) {

    if (event.target.classList.contains("btn-editar")) {

        const id = event.target.dataset.id;

        console.log("Cliente seleccionado para editar:", id);

        clienteEditando = id;

        try {

            const respuesta = await fetch(`${API_URL}/empresas/${id}`);

            console.log("Código de respuesta:", respuesta.status);

            const cliente = await respuesta.json();

            console.log("Datos del cliente:", cliente);

            document.querySelector("#nombre").value = cliente.nombre;
            document.querySelector("#nit").value = cliente.nit;
            document.querySelector("#direccion").value = cliente.direccion || "";
            document.querySelector("#telefono").value = cliente.telefono || "";

            formularioCliente.style.display = "block";

        } catch (error) {

            console.error("Error al consultar cliente:", error);

        }
    }

});
document.addEventListener("click", async function(event) {

    if (event.target.classList.contains("btn-eliminar")) {

        const id = event.target.dataset.id;

        const confirmar = confirm("¿Está seguro de eliminar este cliente?");

        if (!confirmar) {
            return;
        }

        try {

            const respuesta = await fetch(`${API_URL}/empresas/${id}`, {
                method: "DELETE"
            });

            console.log("Código de respuesta al eliminar:", respuesta.status);

            if (respuesta.status === 204) {

                alert("Cliente eliminado correctamente");

                cargarClientes();

            } else {

                alert("No fue posible eliminar el cliente");

            }

        } catch (error) {

            console.error("Error al eliminar cliente:", error);

            alert("Error de conexión con el servidor");

        }
    }

});