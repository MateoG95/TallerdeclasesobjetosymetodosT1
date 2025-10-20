package ejerfrecuencardiaca;

import javax.swing.JOptionPane;

public class FrecuenciasCardiacas {
    private String nombre;
    private String apellido;
    private int dia;
    private int mes;
    private int anio;

    // Constructor
    public FrecuenciasCardiacas() {
    }

    // SETTER normal (sin interacción)
    public void setDia(int dia) {
        if (dia >= 1 && dia <= 31) {
            this.dia = dia;
        }
    }

    // MÉTODO PARA PEDIR DÍA CON VALIDACIÓN INTERACTIVA
    public void pedirDiaConValidacion() {
        boolean diaValido = false;

        while (!diaValido) {
            try {
                String input = JOptionPane.showInputDialog("Ingrese su día de nacimiento (1-31):");
                if (input == null) {
                    System.exit(0); // Salir si usuario cancela
                }

                int diaInput = Integer.parseInt(input);

                if (diaInput >= 1 && diaInput <= 31) {
                    this.dia = diaInput; // Asignar el valor válido
                    diaValido = true;     // Salir del bucle
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Error: Día no válido. Debe estar entre 1 y 31",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Error: Debe ingresar un número válido",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // MÉTODO PARA PEDIR MES CON VALIDACIÓN INTERACTIVA
    public void pedirMesConValidacion() {
        boolean mesValido = false;

        while (!mesValido) {
            try {
                String input = JOptionPane.showInputDialog("Ingrese su mes de nacimiento (1-12):");
                if (input == null) {
                    System.exit(0);
                }

                int mesInput = Integer.parseInt(input);

                if (mesInput >= 1 && mesInput <= 12) {
                    this.mes = mesInput;
                    mesValido = true;
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Error: Mes no válido. Debe estar entre 1 y 12",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Error: Debe ingresar un número válido",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // MÉTODO PARA PEDIR FECHA COMPLETA
    public void pedirFechaCompleta() {
        pedirMesConValidacion();
        pedirDiaConValidacion();
    }

    // Resto de tus métodos (getters, calcularEdad, etc.)
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setMes(int mes) {
        if (mes >= 1 && mes <= 12) {
            this.mes = mes;
        }
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    // Resto de tus métodos...
    public int calcularEdad() {
        java.time.LocalDate hoy = java.time.LocalDate.now();
        java.time.LocalDate nacimiento = java.time.LocalDate.of(anio, mes, dia);
        return java.time.Period.between(nacimiento, hoy).getYears();
    }

    public int frecuenciaMaxima() {
        return 220 - calcularEdad();
    }

    public String frecuenciaEsperada() {
        double min = frecuenciaMaxima() * 0.50;
        double max = frecuenciaMaxima() * 0.85;
        return String.format("%.1f - %.1f", min, max);
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Fecha de nacimiento: " + dia + "/" + mes + "/" + anio);
        System.out.println("Edad: " + calcularEdad() + " años");
        System.out.println("Frecuencia máxima: " + frecuenciaMaxima() + " pulsos/min");
        System.out.println("Rango esperado: " + frecuenciaEsperada() + " pulsos/min");
    }
}