package controller;

import java.util.Scanner;
import model.MuestraLaboratorio;
import structures.Lista;
import structures.Cola;
import structures.Pila;

public class SistemaDelCaso {

    public static void main(String[] args) {
        Lista registroGeneral = new Lista();
        Cola muestrasPendientes = new Cola();
        Pila historialProcesados = new Pila();

        Scanner leer = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n=============================================");
            System.out.println("      SISTEMA DE LABORATORIO CLÍNICO         ");
            System.out.println("=============================================");
            System.out.println("1. Registrar elemento (Muestra)");
            System.out.println("2. Ver todos los elementos registrados (Lista)");
            System.out.println("3. Ver elementos pendientes (Cola)");
            System.out.println("4. Procesar siguiente elemento (Cola -> Pila)");
            System.out.println("5. Ver historial de elementos procesados (Pila)");
            System.out.println("6. Buscar elemento por código");
            System.out.println("7. Cancelar elemento pendiente (Usa Cola Auxiliar)");
            System.out.println("8. Deshacer último procesamiento (Pila -> Cola)");
            System.out.println("9. Ver cantidad de elementos");
            System.out.println("10. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(leer.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingrese un número válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.println("\n--- REGISTRAR NUEVA MUESTRA ---");
                    System.out.print("Ingrese el código único de la muestra: ");
                    String codigo = leer.nextLine();

                    MuestraLaboratorio muestraBuscada = new MuestraLaboratorio(codigo, "", "", "");
                    if (registroGeneral.buscarDato(muestraBuscada) != null) {
                        System.out.println("Error: Ya existe una muestra registrada con ese código.");
                        break;
                    }

                    System.out.print("Ingrese el tipo de muestra (ej. Sangre, Orina): ");
                    String tipo = leer.nextLine();
                    System.out.print("Ingrese el nombre del paciente: ");
                    String paciente = leer.nextLine();

                    MuestraLaboratorio nuevaMuestra = new MuestraLaboratorio(codigo, tipo, paciente, "Pendiente");

                    registroGeneral.agregar(nuevaMuestra);
                    muestrasPendientes.encolar(nuevaMuestra);
                    System.out.println("Muestra registrada exitosamente y añadida a la cola de espera.");
                    break;

                case 2:
                    System.out.println("\n--- REGISTRO GENERAL DE ELEMENTOS (LISTA) ---");
                    registroGeneral.mostrarAdelante();
                    break;

                case 3:
                    System.out.println("\n--- MUESTRAS PENDIENTES POR ANALIZAR (COLA) ---");
                    muestrasPendientes.mostrar();
                    break;

                case 4:
                    System.out.println("\n--- PROCESAR SIGUIENTE MUESTRA (FIFO) ---");
                    if (muestrasPendientes.esVacia()) {
                        System.out.println("No hay muestras pendientes en la cola.");
                    } else {
                        MuestraLaboratorio muestraAProcesar = (MuestraLaboratorio) muestrasPendientes.desencolar();

                        if (muestraAProcesar.getEstado().equals("Cancelada")) {
                            System.out.println("La muestra " + muestraAProcesar.getCodigoMuestra() + " estaba Cancelada. Saltando...");
                        } else {
                            muestraAProcesar.setEstado("Analizada");
                            historialProcesados.apilar(muestraAProcesar);
                            System.out.println("Procesando muestra: " + muestraAProcesar);
                        }
                    }
                    break;

                case 5:
                    System.out.println("\n--- HISTORIAL DE MUESTRAS ANALIZADAS (PILA) ---");
                    historialProcesados.mostrar();
                    break;

                case 6:
                    System.out.print("\nIngrese el código de la muestra a buscar: ");
                    String codBuscar = leer.nextLine();
                    MuestraLaboratorio auxiliarBusqueda = new MuestraLaboratorio(codBuscar, "", "", "");

                    MuestraLaboratorio encontrada = (MuestraLaboratorio) registroGeneral.buscarDato(auxiliarBusqueda);
                    if (encontrada != null) {
                        System.out.println("Elemento encontrado: " + encontrada);
                    } else {
                        System.out.println("No se encontró ningún elemento con el código: " + codBuscar);
                    }
                    break;

                case 7:
                    System.out.println("\n--- CANCELAR MUESTRA PENDIENTE ---");
                    if (muestrasPendientes.esVacia()) {
                        System.out.println("No hay muestras en la cola para cancelar.");
                        break;
                    }
                    System.out.print("Ingrese el código de la muestra a cancelar: ");
                    String codCancelar = leer.nextLine();

                    Cola colaAuxiliar = new Cola();
                    boolean encontradaYCancelada = false;

                    while (!muestrasPendientes.esVacia()) {
                        MuestraLaboratorio m = (MuestraLaboratorio) muestrasPendientes.desencolar();
                        if (m.getCodigoMuestra().equals(codCancelar)) {
                            if (m.getEstado().equals("Pendiente")) {
                                m.setEstado("Cancelada");
                                encontradaYCancelada = true;

                            } else {
                                System.out.println("La muestra ya no está pendiente (Estado actual: " + m.getEstado() + ").");
                                colaAuxiliar.encolar(m);
                            }
                        } else {
                            colaAuxiliar.encolar(m);
                        }
                    }

                    while (!colaAuxiliar.esVacia()) {
                        muestrasPendientes.encolar(colaAuxiliar.desencolar());
                    }

                    if (encontradaYCancelada) {
                        System.out.println("La muestra con código " + codCancelar + " ha sido Cancelada correctamente.");
                    } else {
                        System.out.println("No se encontró la muestra con código " + codCancelar + " o no se pudo cancelar.");
                    }
                    break;

                case 8:
                    System.out.println("\n--- DESHACER ÚLTIMO PROCESAMIENTO (LIFO) ---");
                    if (historialProcesados.esVacia()) {
                        System.out.println("El historial está vacío. No hay nada que deshacer.");
                    } else {
                        MuestraLaboratorio ultimaAnalizada = (MuestraLaboratorio) historialProcesados.desapilar();
                        ultimaAnalizada.setEstado("Pendiente");

                        muestrasPendientes.encolar(ultimaAnalizada);
                        System.out.println("Deshecho: La muestra " + ultimaAnalizada.getCodigoMuestra() + " regresó a la cola de pendientes.");
                    }
                    break;

                case 9:
                    System.out.println("\n--- CANTIDAD DE ELEMENTOS EN EL SISTEMA ---");
                    System.out.println("• Total Histórico Registrado (Lista): " + registroGeneral.cuentaElementos());
                    System.out.println("• Total Pendientes en Espera (Cola): " + muestrasPendientes.tamanio());
                    System.out.println("• Total Procesadas en Historial (Pila): " + historialProcesados.tamanio());
                    break;

                case 10:
                    System.out.println("Saliendo del sistema. ¡Muchas gracias!");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 10);

        leer.close();
    }
}