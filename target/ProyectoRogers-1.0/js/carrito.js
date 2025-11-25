document.addEventListener("DOMContentLoaded", () => {
    const botonAgregar = document.querySelector(".btn-agregar");
    const iconoCarrito = document.querySelector(".fa-shopping-cart");
    const botonesTalla = document.querySelectorAll(".btn-talla");
    const inputCantidad = document.getElementById("cantidad");

    let tallaSeleccionada = null;
    

    // Efecto visual al seleccionar talla
    botonesTalla.forEach(btn => {
        btn.addEventListener("click", () => {
            botonesTalla.forEach(b => b.classList.remove("active"));
            btn.classList.add("active");
            tallaSeleccionada = btn.textContent;
        });
    });

    // Crear contador si no existe
    let badge = document.createElement("span");
    badge.classList.add("cart-count");
    badge.style.cssText = `
        background-color: red;
        color: white;
        border-radius: 50%;
        font-size: 12px;
        padding: 2px 6px;
        position: relative;
        top: -10px;
        right: 10px;
    `;
    iconoCarrito.parentElement.appendChild(badge);

    // Mostrar contador inicial
    actualizarContador();

    // Acción al hacer clic en "Agregar a la bolsa"
    botonAgregar.addEventListener("click", () => {
        const cantidad = parseInt(inputCantidad.value) || 1;

        if (!tallaSeleccionada) {
            alert("⚠️ Por favor, selecciona una talla antes de agregar al carrito.");
            return;
        }

        const producto = {
            nombre: "Camisa Manga Larga Verde Claro",
            precio: 60000,
            cantidad: cantidad,
            talla: tallaSeleccionada,
            imagen: "img/camisa1.png"
        };

        agregarAlCarrito(producto);
        alert(`✅ ${cantidad} prenda(s) talla ${tallaSeleccionada} agregada(s) a la bolsa`);
    });
});

function agregarAlCarrito(producto) {
    let carrito = JSON.parse(localStorage.getItem("carrito")) || [];

    const existente = carrito.find(item => item.nombre === producto.nombre && item.talla === producto.talla);
    if (existente) {
        existente.cantidad += producto.cantidad;
    } else {
        carrito.push(producto);
    }

    localStorage.setItem("carrito", JSON.stringify(carrito));
    actualizarContador();
}

function actualizarContador() {
    const carrito = JSON.parse(localStorage.getItem("carrito")) || [];
    const totalItems = carrito.reduce((acc, item) => acc + item.cantidad, 0);
    const badge = document.querySelector(".cart-count");

    if (badge) {
        badge.textContent = totalItems;
    }
    
    
    
    
}
