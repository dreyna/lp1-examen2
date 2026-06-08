document.addEventListener("DOMContentLoaded", listarProductos);

function listarProductos(){
    fetch("/productos/listar")
        .then(response => response.json())
        .then(data => {
            let tabla = document.getElementById('tablaProductos');
            tabla.innerHTML = "";

            data.forEach(producto => {
                tabla.innerHTML += `
                <tr>
                    <td>${producto.id}</td>
                    <td>${producto.nombre}</td>
                    <td>${producto.precio}</td>
                    <td>${producto.categoria ? producto.categoria.nombre:''}</td>
                    <td>${producto.proveedor ? producto.proveedor.nombre:''}</td>
                    <td>
                        <button onclick="editarProducto(${producto.id})">Editar</button>
                        <button onclick="eliminarProducto(${producto.id})">Eliminar</button>
                    </td>
                `
            })
        })
        .catch(error => console.log("Error al listar productos",error));
}
function setvalue(id, value){
    const element = document.getElementById(id);
    if(element== null){
        console.error("No existe el elemento con el id", id);
        return;
    }
    element.value = value;
}
function abrirModal(){
    document.getElementById("tituloModal").innerText = "Nuevo producto";
    setvalue("idProducto","");
    setvalue("nombre","");
    setvalue("precio","");
    setvalue("categoria","");
    setvalue("proveedor","");
    document.getElementById("modalProducto").style.display = "block";

}

function cerrarModal(){
    document.getElementById("modalProducto").style.display = "none";
}
function guardarProducto() {
    const nombre = document.getElementById("nombre").value.trim();
    const precio = document.getElementById("precio").value.trim();
    const categoria = document.getElementById("categoria").value;
    const proveedor = document.getElementById("proveedor").value;

    if (nombre === "") {
        alert("Ingrese el nombre del producto");
        return;
    }

    if (precio === "") {
        alert("Ingrese el precio del producto");
        return;
    }

    if (Number(precio) <= 0) {
        alert("El precio debe ser mayor a 0");
        return;
    }

    if (categoria === "") {
        alert("Seleccione una categoría");
        return;
    }

    if (proveedor === "") {
        alert("Seleccione un proveedor");
        return;
    }

    const producto = {
        id: document.getElementById("idProducto").value || null,
        nombre: nombre,
        precio: precio,
        categoria: {
            id: categoria
        },
        proveedor: {
            id: proveedor
        }
    };

    fetch("/productos/guardar", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(producto)
    })
        .then(response => {
            if (!response.ok) {
                return response.text().then(mensaje => {
                    throw new Error(mensaje);
                });
            }
            return response.json();
        })
        .then(() => {
            alert("Producto guardado correctamente");
            cerrarModal();
            listarProductos();
        })
        .catch(error => {
            alert(error.message);
        });
}
function editarProducto(id) {
    fetch("/productos/buscar/" + id)
        .then(response => response.json())
        .then(p => {
            document.getElementById("tituloModal").innerText = "Editar Producto";
            document.getElementById("idProducto").value = p.id;
            document.getElementById("nombre").value = p.nombre;
            document.getElementById("precio").value = p.precio;
            document.getElementById("categoria").value = p.categoria.id;
            document.getElementById("proveedor").value = p.proveedor.id;
            document.getElementById("modalProducto").style.display = "block";
        })
        .catch(error => console.error("Error al buscar producto:", error));
}

function eliminarProducto(id) {
    if (confirm("¿Desea eliminar este producto?")) {
        fetch("/productos/eliminar/" + id, {
            method: "DELETE"
        })
            .then(() => listarProductos())
            .catch(error => console.error("Error al eliminar producto:", error));
    }
}