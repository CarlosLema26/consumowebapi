/**
 * Validacion de cedula / RUC en formularios (Ecuador).
 *
 * Se activa sobre cualquier input que declare:
 *   data-validar-documento="ruc"         -> exige exactamente 13 digitos
 *   data-validar-documento="cedula-ruc"  -> exige exactamente 10 o 13 digitos
 *
 * Comportamiento:
 *   - Deja escribir solo digitos (elimina cualquier otro caracter al vuelo).
 *   - Muestra un contador en el elemento [data-contador] del mismo grupo.
 *   - Marca el campo como valido/invalido (clases de Bootstrap).
 *   - Deshabilita el boton Guardar del formulario mientras el documento no sea valido.
 *
 * La validacion de duplicados, digito verificador y codigos de provincia la hace
 * el backend; aqui solo se cubren longitud y que sean digitos.
 */
(function () {
    'use strict';

    function soloDigitos(texto) {
        return (texto || '').replace(/\D/g, '');
    }

    function evaluar(input) {
        var modo = input.getAttribute('data-validar-documento');
        var valor = soloDigitos(input.value);

        // Fuerza que el campo contenga unicamente digitos.
        if (input.value !== valor) {
            input.value = valor;
        }

        var valido;
        var ayuda;
        if (modo === 'ruc') {
            valido = valor.length === 13;
            ayuda = valor.length + '/13 digitos';
        } else {
            // cedula-ruc
            valido = valor.length === 10 || valor.length === 13;
            if (valor.length === 10) {
                ayuda = '10 digitos (cedula)';
            } else if (valor.length === 13) {
                ayuda = '13 digitos (RUC)';
            } else {
                ayuda = valor.length + ' digitos - ingrese 10 (cedula) o 13 (RUC)';
            }
        }

        var grupo = input.closest('.form-group') || input.parentElement;
        var contador = grupo ? grupo.querySelector('[data-contador]') : null;
        if (contador) {
            contador.textContent = ayuda;
            contador.classList.toggle('text-danger', !valido && valor.length > 0);
            contador.classList.toggle('text-success', valido);
            contador.classList.toggle('text-muted', valor.length === 0);
        }

        input.classList.toggle('is-invalid', !valido && valor.length > 0);
        input.classList.toggle('is-valid', valido);

        return valido;
    }

    document.addEventListener('DOMContentLoaded', function () {
        var inputs = document.querySelectorAll('[data-validar-documento]');

        inputs.forEach(function (input) {
            var form = input.closest('form');
            var boton = form ? form.querySelector('button[type="submit"]') : null;

            function refrescar() {
                var valido = evaluar(input);
                if (boton) {
                    boton.disabled = !valido;
                }
            }

            input.addEventListener('input', refrescar);
            refrescar();
        });
    });
})();
