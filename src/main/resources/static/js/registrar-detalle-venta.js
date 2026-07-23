/**
 * Pantalla de "nuevo detalle" de venta: agrega uno o varios productos a una
 * factura de venta ya existente, con la misma interaccion del Paso 2 del
 * registro de facturas.
 *
 * Espera tres variables globales definidas por la plantilla:
 *   PRODUCTOS          - lista de productos ya cargada desde el backend
 *   URL_REGISTRAR      - endpoint que guarda las lineas y recalcula totales
 *   URL_DETALLES_BASE  - prefijo al que se agrega el id de factura al terminar
 */
(function () {
    'use strict';

    var lineas = [];

    var selectorFactura = document.getElementById('idFactura');
    var buscadorProducto = document.getElementById('buscadorProducto');
    var contadorProductos = document.getElementById('contadorProductos');
    var selectorProducto = document.getElementById('selectorProducto');
    var campoPrecio = document.getElementById('precioUnitario');
    var campoStock = document.getElementById('stockDisponible');
    var campoCantidad = document.getElementById('cantidad');
    var btnAgregar = document.getElementById('btnAgregar');
    var btnConfirmar = document.getElementById('btnConfirmar');
    var cuerpoLineas = document.getElementById('cuerpoLineas');
    var filaSinLineas = document.getElementById('filaSinLineas');
    var alertaError = document.getElementById('alertaError');
    var mensajeError = document.getElementById('mensajeError');

    function redondear(valor) {
        return Math.round(valor * 100) / 100;
    }

    function formatear(valor) {
        return redondear(valor).toFixed(2);
    }

    function mostrarError(texto) {
        mensajeError.textContent = texto;
        alertaError.classList.remove('d-none');
        window.scrollTo({ top: 0, behavior: 'smooth' });
    }

    function ocultarError() {
        alertaError.classList.add('d-none');
    }

    function buscarProducto(idProducto) {
        for (var i = 0; i < PRODUCTOS.length; i++) {
            if (PRODUCTOS[i].idProducto === idProducto) {
                return PRODUCTOS[i];
            }
        }
        return null;
    }

    /** Cantidad de este producto ya comprometida en las lineas agregadas. */
    function cantidadYaAgregada(idProducto) {
        return lineas.reduce(function (acumulado, linea) {
            return linea.idProducto === idProducto ? acumulado + linea.cantidad : acumulado;
        }, 0);
    }

    function normalizar(texto) {
        return (texto || '')
            .toString()
            .toLowerCase()
            .normalize('NFD')
            .replace(/[\u0300-\u036f]/g, '');
    }

    function productosFiltrados() {
        var criterio = normalizar(buscadorProducto.value.trim());

        return PRODUCTOS.filter(function (producto) {
            if (producto.estado === 'INACTIVO') {
                return false;
            }
            if (criterio === '') {
                return true;
            }
            var etiqueta = normalizar(producto.codigoProducto + ' ' + producto.nombreProducto);
            return etiqueta.indexOf(criterio) !== -1;
        });
    }

    function llenarSelectorProductos() {
        var seleccionPrevia = selectorProducto.value;
        var coincidencias = productosFiltrados();

        selectorProducto.innerHTML = '';

        var opcionInicial = document.createElement('option');
        opcionInicial.value = '';
        opcionInicial.textContent = coincidencias.length === 0
            ? '-- Sin coincidencias --'
            : '-- Seleccione un producto --';
        selectorProducto.appendChild(opcionInicial);

        coincidencias.forEach(function (producto) {
            var opcion = document.createElement('option');
            opcion.value = producto.idProducto;
            opcion.textContent = producto.codigoProducto + ' - ' + producto.nombreProducto;
            selectorProducto.appendChild(opcion);
        });

        if (coincidencias.length === 1) {
            selectorProducto.value = coincidencias[0].idProducto;
        } else if (seleccionPrevia) {
            selectorProducto.value = seleccionPrevia;
        }

        contadorProductos.textContent = coincidencias.length + ' producto(s) disponibles';
        alSeleccionarProducto();
    }

    /** Al elegir producto se autocompleta el precio con su precioVenta. */
    function alSeleccionarProducto() {
        var producto = buscarProducto(parseInt(selectorProducto.value, 10));
        if (!producto) {
            campoPrecio.value = '';
            campoStock.value = '';
            return;
        }
        campoPrecio.value = producto.precioVenta;
        campoStock.value = (producto.stockActual || 0) - cantidadYaAgregada(producto.idProducto);
    }

    function agregarLinea() {
        ocultarError();

        var producto = buscarProducto(parseInt(selectorProducto.value, 10));
        if (!producto) {
            mostrarError('Seleccione un producto.');
            return;
        }

        var cantidad = parseInt(campoCantidad.value, 10);
        if (!cantidad || cantidad < 1) {
            mostrarError('La cantidad debe ser mayor a cero.');
            return;
        }

        // Validacion de stock en el frontend para no llegar a un guardado parcial.
        var disponible = (producto.stockActual || 0) - cantidadYaAgregada(producto.idProducto);
        if (cantidad > disponible) {
            mostrarError('Stock insuficiente para "' + producto.nombreProducto + '". Disponible: ' +
                disponible + ', cantidad solicitada: ' + cantidad + '.');
            return;
        }

        var precioUnitario = parseFloat(producto.precioVenta) || 0;

        lineas.push({
            idProducto: producto.idProducto,
            nombreProducto: producto.nombreProducto,
            codigoProducto: producto.codigoProducto,
            cantidad: cantidad,
            precioUnitario: precioUnitario,
            subtotal: redondear(cantidad * precioUnitario)
        });

        buscadorProducto.value = '';
        campoCantidad.value = 1;
        llenarSelectorProductos();
        selectorProducto.value = '';
        campoPrecio.value = '';
        campoStock.value = '';

        redibujar();
    }

    function quitarLinea(indice) {
        lineas.splice(indice, 1);
        redibujar();
        alSeleccionarProducto();
    }

    function redibujar() {
        Array.prototype.slice.call(cuerpoLineas.querySelectorAll('[data-linea]')).forEach(function (fila) {
            fila.remove();
        });

        lineas.forEach(function (linea, indice) {
            var fila = document.createElement('tr');
            fila.setAttribute('data-linea', indice);

            var celdaProducto = document.createElement('td');
            celdaProducto.textContent = linea.codigoProducto + ' - ' + linea.nombreProducto;

            var celdaCantidad = document.createElement('td');
            celdaCantidad.className = 'text-center';
            celdaCantidad.textContent = linea.cantidad;

            var celdaPrecio = document.createElement('td');
            celdaPrecio.className = 'text-right';
            celdaPrecio.textContent = formatear(linea.precioUnitario);

            var celdaSubtotal = document.createElement('td');
            celdaSubtotal.className = 'text-right';
            celdaSubtotal.textContent = formatear(linea.subtotal);

            var celdaAccion = document.createElement('td');
            celdaAccion.className = 'text-center';
            var boton = document.createElement('button');
            boton.type = 'button';
            boton.className = 'btn btn-danger btn-sm';
            boton.innerHTML = '<i class="fas fa-trash"></i>';
            boton.addEventListener('click', function () {
                quitarLinea(indice);
            });
            celdaAccion.appendChild(boton);

            fila.appendChild(celdaProducto);
            fila.appendChild(celdaCantidad);
            fila.appendChild(celdaPrecio);
            fila.appendChild(celdaSubtotal);
            fila.appendChild(celdaAccion);

            cuerpoLineas.appendChild(fila);
        });

        filaSinLineas.style.display = lineas.length === 0 ? '' : 'none';
        calcularSubtotal();
    }

    function calcularSubtotal() {
        var subtotal = redondear(lineas.reduce(function (acumulado, linea) {
            return acumulado + linea.subtotal;
        }, 0));
        document.getElementById('totalSubtotal').textContent = formatear(subtotal);
    }

    function confirmar() {
        ocultarError();

        var idFactura = parseInt(selectorFactura.value, 10);
        if (!idFactura) {
            mostrarError('Seleccione la factura de venta.');
            return;
        }
        if (lineas.length === 0) {
            mostrarError('Agregue al menos un producto.');
            return;
        }

        var carga = {
            idFacturaVenta: idFactura,
            lineas: lineas.map(function (linea) {
                return {
                    idProducto: linea.idProducto,
                    cantidad: linea.cantidad,
                    precioUnitario: linea.precioUnitario,
                    subtotal: linea.subtotal
                };
            })
        };

        btnConfirmar.disabled = true;
        btnConfirmar.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Agregando...';

        fetch(URL_REGISTRAR, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(carga)
        })
            .then(function (respuesta) {
                return respuesta.json();
            })
            .then(function (resultado) {
                if (resultado.ok) {
                    window.location.href = URL_DETALLES_BASE + idFactura;
                    return;
                }
                mostrarError(resultado.mensaje || 'No se pudieron agregar los productos.');
                btnConfirmar.disabled = false;
                btnConfirmar.innerHTML = '<i class="fas fa-check"></i> Agregar a la factura';
            })
            .catch(function () {
                mostrarError('Ocurrio un error de comunicacion con el servidor.');
                btnConfirmar.disabled = false;
                btnConfirmar.innerHTML = '<i class="fas fa-check"></i> Agregar a la factura';
            });
    }

    document.addEventListener('DOMContentLoaded', function () {
        llenarSelectorProductos();

        buscadorProducto.addEventListener('input', llenarSelectorProductos);
        buscadorProducto.addEventListener('keydown', function (evento) {
            if (evento.key === 'Enter') {
                evento.preventDefault();
            }
        });

        selectorProducto.addEventListener('change', alSeleccionarProducto);
        btnAgregar.addEventListener('click', agregarLinea);
        btnConfirmar.addEventListener('click', confirmar);
        calcularSubtotal();
    });
})();
