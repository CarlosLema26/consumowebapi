/**
 * Filtro local de tablas.
 *
 * Se activa sobre cualquier input que declare data-filtro-tabla="<id de la tabla>".
 * Opcionalmente data-filtro-columna="<indice>" limita la busqueda a una sola columna;
 * si no se indica, se busca en todo el texto de la fila.
 *
 * Ejemplo:
 *   <input data-filtro-tabla="tablaCategorias" data-filtro-columna="1">
 *   <table id="tablaCategorias"> ... </table>
 */
(function () {
    'use strict';

    function normalizar(texto) {
        return (texto || '')
            .toString()
            .toLowerCase()
            .normalize('NFD')
            .replace(/[\u0300-\u036f]/g, '');
    }

    function aplicarFiltro(input) {
        var tabla = document.getElementById(input.getAttribute('data-filtro-tabla'));
        if (!tabla) {
            return;
        }

        var cuerpo = tabla.tBodies[0];
        if (!cuerpo) {
            return;
        }

        var columna = input.getAttribute('data-filtro-columna');
        var indiceColumna = columna === null ? null : parseInt(columna, 10);
        var criterio = normalizar(input.value.trim());
        var visibles = 0;

        Array.prototype.forEach.call(cuerpo.rows, function (fila) {
            if (fila.hasAttribute('data-fila-vacia')) {
                return;
            }

            var contenido;
            if (indiceColumna !== null && fila.cells[indiceColumna]) {
                contenido = fila.cells[indiceColumna].textContent;
            } else {
                contenido = fila.textContent;
            }

            var coincide = criterio === '' || normalizar(contenido).indexOf(criterio) !== -1;
            fila.style.display = coincide ? '' : 'none';
            if (coincide) {
                visibles++;
            }
        });

        var filaVacia = cuerpo.querySelector('[data-fila-vacia]');
        if (filaVacia) {
            filaVacia.style.display = visibles === 0 ? '' : 'none';
        }
    }

    document.addEventListener('DOMContentLoaded', function () {
        var inputs = document.querySelectorAll('[data-filtro-tabla]');

        Array.prototype.forEach.call(inputs, function (input) {
            input.addEventListener('input', function () {
                aplicarFiltro(input);
            });

            // Evita que Enter dispare un submit del formulario contenedor.
            input.addEventListener('keydown', function (evento) {
                if (evento.key === 'Enter') {
                    evento.preventDefault();
                }
            });
        });
    });
})();
