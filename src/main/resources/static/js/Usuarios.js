const API_URL = "http://localhost:8080/api";

console.log("usuarios.js cargado");
let roles = [];
let usuarioEditando = null;

async function cargarUsuarios() {
    try {
        const respuesta = await fetch(`${API_URL}/usuarios`);

        console.log("Código de respuesta:", respuesta.status);

        const usuarios = await respuesta.json();

        console.log("Usuarios recibidos:", usuarios);
        const tabla = document.querySelector("#tablaUsuarios");

tabla.innerHTML = "";

usuarios.forEach(usuario => {
    const rol = roles.find(r => r.idrol === usuario.idrol);
    const fila = document.createElement("tr");

    fila.innerHTML = `
        <td>${usuario.idusuario}</td>
        <td>${usuario.nombre}</td>
        <td>${usuario.correo}</td>
        <td>${usuario.telefono}</td>
        <td>${rol ? rol.rol : "Sin rol"}</td>
        <td><button class="btn-editar" data-id="${usuario.idusuario}">Editar</button></td>
        <td><button class="btn-eliminar" data-id="${usuario.idusuario}">Eliminar</button></td>
    `;

    tabla.appendChild(fila);
});

    } catch (error) {
        console.error("Error al cargar usuarios:", error);
    }
}


async function cargarRoles() {
    try {
        const respuesta = await fetch(`${API_URL}/roles`);

        console.log("Código de respuesta roles:", respuesta.status);

        roles = await respuesta.json();

        console.log("Roles recibidos:", roles);

        const selectorRol = document.querySelector("#idrol");

    roles.forEach(rol => {
    const opcion = document.createElement("option");

    opcion.value = rol.idrol;
    opcion.textContent = rol.rol;

    selectorRol.appendChild(opcion);
});

    } catch (error) {
        console.error("Error al cargar roles:", error);
    }
}

async function iniciar() {
    await cargarRoles();
    await cargarUsuarios();
}

iniciar();

    document.addEventListener("click", function(event) {
    if (event.target.classList.contains("btn-editar")) {
        const id = event.target.dataset.id;

        console.log("Usuario seleccionado para editar:", id);
        usuarioEditando = id;

         fetch(`${API_URL}/usuarios/${id}`)
    .then(respuesta => respuesta.json())
    .then(usuario => {
        console.log("Datos del usuario:", usuario);

        document.querySelector("#nombre").value = usuario.nombre;
        document.querySelector("#correo").value = usuario.correo;
        document.querySelector("#telefono").value = usuario.telefono;
        document.querySelector("#idrol").value = usuario.idrol;
        document.querySelector("#formularioUsuario").style.display = "block";
    })
    .catch(error => {
        console.error("Error al consultar usuario:", error);
    });
    }
   
});



const btnAgregarUsuario = document.querySelector("#btnAgregarUsuario");
const formularioUsuario = document.querySelector("#formularioUsuario");

btnAgregarUsuario.addEventListener("click", function() {
    usuarioEditando = null;
    formUsuario.reset();
    formularioUsuario.style.display = "block";
});
const formUsuario = document.querySelector("#formUsuario");

formUsuario.addEventListener("submit", async function(event) {
    event.preventDefault();

    const usuario = {
        nombre: document.querySelector("#nombre").value.trim(),
        correo: document.querySelector("#correo").value.trim(),
        contrasena: document.querySelector("#contrasena").value,
        telefono: document.querySelector("#telefono").value.trim(),
        idrol: Number(document.querySelector("#idrol").value)
    };

    console.log("Usuario a registrar:", usuario);

let respuesta;

if (usuarioEditando) {
    respuesta = await fetch(`${API_URL}/usuarios/${usuarioEditando}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(usuario)
    });
} else {
    respuesta = await fetch(`${API_URL}/usuarios`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(usuario)
    });
}

const datos = await respuesta.json();

console.log("Respuesta del servidor:", respuesta.status, datos);
});

document.addEventListener("click", async function(event) {

    if (event.target.classList.contains("btn-eliminar")) {

        const id = event.target.dataset.id;

        const confirmar = confirm("¿Está seguro de eliminar este usuario?");

        if (!confirmar) {
            return;
        }

        try {

            const respuesta = await fetch(`${API_URL}/usuarios/${id}`, {
                method: "DELETE"
            });

            console.log("Código de respuesta al eliminar:", respuesta.status);

            if (respuesta.status === 204) {
                alert("Usuario eliminado correctamente");
                cargarUsuarios();
            } else {
                alert("No fue posible eliminar el usuario");
            }

        } catch (error) {

            console.error("Error al eliminar usuario:", error);
            alert("Error de conexión con el servidor");

        }
    }

});