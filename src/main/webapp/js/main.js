 var username = new URL(location.href).searchParams.get("username");
var user;

$(document).ready(function () {

    $(function () {
        $('[data-toggle="tooltip"]').tooltip();
    });

    getUsuario().then(function () {

        $("#mi-perfil-btn").attr("href", "profile.html?username=" + username);

        getProductos(false, "ASC");

        $("#ordenar-nombre").click(ordenarProductos);
    });
});


async function getUsuario() {

    await $.ajax({
        type: "GET",
        dataType: "html",
        url: "./ServletUsuarioPedir",
        data: $.param({
            username: username
        }),
        success: function (result) {
            let parsedResult = JSON.parse(result);

            if (parsedResult != false) {
                user = parsedResult;
            } else {
                console.log("Error recuperando los datos del usuario");
            }
        }
    });

}
function getProductos(ordenar, orden) {

    $.ajax({
        type: "GET",
        dataType: "html",
        url: "./ServletProductoListar",
        data: $.param({
            ordenar: ordenar,
            orden: orden
        }),
        success: function (result) {
            let parsedResult = JSON.parse(result);

            if (parsedResult != false) {
                mostrarProductos(parsedResult);
            } else {
                console.log("Error recuperando los datos de lOs productos");
            }
        }
    });
}
function mostrarProductos(productos) {

    let contenido = "";

    $.each(productos, function (index, producto) {

        producto = JSON.parse(producto);
        let precio;

        if (producto.stock > 0) {

        }

        contenido += '<tr><th scope="row">' + producto.id + '</th>' +
                '<td>' + producto.nombre + '</td>' +
                '<td>' + producto.descripcion + '</td>' +
                '<td>' + producto.precio + '</td>' +
                '<td>' + producto.color + '</td>' +
                '<td>' + producto.talla + '</td>' +
                '<td>' + producto.stock + '</td>';

        contenido += '></td>' +
                '<td><button onclick="compraProducto(' + producto.id + ',' + precio + ');" class="btn btn-primary" ';
        contenido += '>Modificar</button></td></tr>'
    }
    );
    $("#productos-tbody").html(contenido);
}

function ordenarProductos() {

    if ($("#icono-ordenar").hasClass("fa-sort")) {
        getProductos(true, "ASC");
        $("#icono-ordenar").removeClass("fa-sort");
        $("#icono-ordenar").addClass("fa-sort-down");
    } else if ($("#icono-ordenar").hasClass("fa-sort-down")) {
        getProductos(true, "DESC");
        $("#icono-ordenar").removeClass("fa-sort-down");
        $("#icono-ordenar").addClass("fa-sort-up");
    } else if ($("#icono-ordenar").hasClass("fa-sort-up")) {
        getProductos(false, "ASC");
        $("#icono-ordenar").removeClass("fa-sort-up");
        $("#icono-ordenar").addClass("fa-sort");
    }
}




