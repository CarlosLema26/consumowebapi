/**
 * Exporta una tabla HTML a un archivo CSV que Excel abre directamente.
 *
 * Se activa sobre cualquier boton que declare data-exportar-tabla="<id de la tabla>".
 * Atributos opcionales:
 *   data-exportar-nombre   - nombre base del archivo (por defecto "reporte")
 *   data-exportar-omitir   - indices de columna a excluir, separados por coma
 *
 * Se genera con BOM UTF-8 y separador ";" para que Excel en espanol respete
 * los acentos y reparta el contenido en columnas sin pedir configuracion.
 *
 * Ejemplo:
 *   <button data-exportar-tabla="tablaMovimientos"
 *           data-exportar-nombre="movimientos_inventario"
 *           data-exportar-omitir="8">Exportar</button>
 */
(function () {
    'use strict';

    var SEPARADOR = ';';
    var BOM = '\uFEFF';

    function escapar(valor) {
        var texto = (valor || '').toString().trim().replace(/\s+/g, ' ');
        if (texto.indexOf(SEPARADOR) !== -1 || texto.indexOf('"') !== -1 || texto.indexOf('\n') !== -1) {
            return '"' + texto.replace(/"/g, '""') + '"';
        }
        return texto;
    }

    function columnasOmitidas(boton) {
        var crudo = boton.getAttribute('data-exportar-omitir');
        if (!crudo) {
            return [];
        }
        return crudo.split(',').map(function (indice) {
            return parseInt(indice.trim(), 10);
        });
    }

    /** Solo exporta las filas visibles, para respetar el filtro aplicado. */
    function esVisible(fila) {
        return fila.style.display !== 'none' && !fila.hasAttribute('data-fila-vacia');
    }

    function filaACsv(fila, omitir) {
        var celdas = Array.prototype.slice.call(fila.cells);
        return celdas
            .filter(function (celda, indice) {
                return omitir.indexOf(indice) === -1;
            })
            .map(function (celda) {
                return escapar(celda.textContent);
            })
            .join(SEPARADOR);
    }

    function marcaDeTiempo() {
        var ahora = new Date();
        function dosDigitos(numero) {
            return numero < 10 ? '0' + numero : '' + numero;
        }
        return ahora.getFullYear() +
            dosDigitos(ahora.getMonth() + 1) +
            dosDigitos(ahora.getDate()) + '_' +
            dosDigitos(ahora.getHours()) +
            dosDigitos(ahora.getMinutes());
    }

    function exportar(boton) {
        var tabla = document.getElementById(boton.getAttribute('data-exportar-tabla'));
        if (!tabla) {
            return;
        }

        var omitir = columnasOmitidas(boton);
        var lineas = [];

        Array.prototype.forEach.call(tabla.tHead ? tabla.tHead.rows : [], function (fila) {
            lineas.push(filaACsv(fila, omitir));
        });

        var cuerpo = tabla.tBodies[0];
        if (cuerpo) {
            Array.prototype.forEach.call(cuerpo.rows, function (fila) {
                if (esVisible(fila)) {
                    lineas.push(filaACsv(fila, omitir));
                }
            });
        }

        if (lineas.length <= 1) {
            window.alert('No hay datos para exportar.');
            return;
        }

        var nombre = boton.getAttribute('data-exportar-nombre') || 'reporte';
        var contenido = BOM + lineas.join('\r\n');
        var blob = new Blob([contenido], { type: 'text/csv;charset=utf-8;' });

        var enlace = document.createElement('a');
        enlace.href = URL.createObjectURL(blob);
        enlace.download = nombre + '_' + marcaDeTiempo() + '.csv';
        document.body.appendChild(enlace);
        enlace.click();
        document.body.removeChild(enlace);
        URL.revokeObjectURL(enlace.href);
    }

    document.addEventListener('DOMContentLoaded', function () {
        var botones = document.querySelectorAll('[data-exportar-tabla]');

        Array.prototype.forEach.call(botones, function (boton) {
            boton.addEventListener('click', function () {
                exportar(boton);
            });
        });
    });
})();
