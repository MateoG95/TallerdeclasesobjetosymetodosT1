package ejerperfilmedico;

import javax.swing.JOptionPane;

public class PerfilMedico {
    // Atributos de la clase
    private String primerNombre;
    private String apellido;
    private String sexo;
    private int diaNacimiento;
    private int mesNacimiento;
    private int anioNacimiento;
    private double altura;  // en centímetros
    private double peso;    // en kilogramos

    // Constructor
    public PerfilMedico() {
    }

    // Constructor con parámetros
    public PerfilMedico(String primerNombre, String apellido, String sexo,
                        int diaNacimiento, int mesNacimiento, int anioNacimiento,
                        double altura, double peso) {
        this.primerNombre = primerNombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.diaNacimiento = diaNacimiento;
        this.mesNacimiento = mesNacimiento;
        this.anioNacimiento = anioNacimiento;
        this.altura = altura;
        this.peso = peso;
    }

    // MÉTODOS SET Y GET
    public void setPrimerNombre(String primerNombre) {
        if (primerNombre != null && !primerNombre.trim().isEmpty()) {
            this.primerNombre = primerNombre;
        }
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setApellido(String apellido) {
        if (apellido != null && !apellido.trim().isEmpty()) {
            this.apellido = apellido;
        }
    }

    public String getApellido() {
        return apellido;
    }

    public void setSexo(String sexo) {
        if (sexo != null && !sexo.trim().isEmpty()) {
            this.sexo = sexo;
        }
    }

    public String getSexo() {
        return sexo;
    }

    public void setDiaNacimiento(int diaNacimiento) {
        if (diaNacimiento >= 1 && diaNacimiento <= 31) {
            this.diaNacimiento = diaNacimiento;
        }
    }

    public int getDiaNacimiento() {
        return diaNacimiento;
    }

    public void setMesNacimiento(int mesNacimiento) {
        if (mesNacimiento >= 1 && mesNacimiento <= 12) {
            this.mesNacimiento = mesNacimiento;
        }
    }

    public int getMesNacimiento() {
        return mesNacimiento;
    }

    public void setAnioNacimiento(int anioNacimiento) {
        this.anioNacimiento = anioNacimiento;
    }

    public int getAnioNacimiento() {
        return anioNacimiento;
    }

    public void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setPeso(double peso) {
        if (peso > 0) {
            this.peso = peso;
        }
    }

    public double getPeso() {
        return peso;
    }

    // MÉTODOS DE VALIDACIÓN INTERACTIVA
    public void pedirFechaNacimientoConValidacion() {
        pedirMesConValidacion();
        pedirDiaConValidacion();
        pedirAnioConValidacion();
    }

    private void pedirMesConValidacion() {
        boolean mesValido = false;

        while (!mesValido) {
            try {
                String input = JOptionPane.showInputDialog("Ingrese su mes de nacimiento (1-12):");
                if (input == null) {
                    System.exit(0);
                }

                int mesInput = Integer.parseInt(input);

                if (mesInput >= 1 && mesInput <= 12) {
                    this.mesNacimiento = mesInput;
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

    private void pedirDiaConValidacion() {
        boolean diaValido = false;

        while (!diaValido) {
            try {
                String input = JOptionPane.showInputDialog("Ingrese su día de nacimiento:");
                if (input == null) {
                    System.exit(0);
                }

                int diaInput = Integer.parseInt(input);

                if (esDiaValido(diaInput, this.mesNacimiento)) {
                    this.diaNacimiento = diaInput;
                    diaValido = true;
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Error: Día no válido para el mes " + this.mesNacimiento +
                                    "\nDías válidos: " + obtenerMaximoDiasMes(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Error: Debe ingresar un número válido",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void pedirAnioConValidacion() {
        boolean anioValido = false;

        while (!anioValido) {
            try {
                String input = JOptionPane.showInputDialog("Ingrese su año de nacimiento:");
                if (input == null) {
                    System.exit(0);
                }

                int anioInput = Integer.parseInt(input);

                if (anioInput > 1900 && anioInput <= java.time.LocalDate.now().getYear()) {
                    this.anioNacimiento = anioInput;
                    anioValido = true;
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Error: Año no válido. Debe estar entre 1901 y " + java.time.LocalDate.now().getYear(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Error: Debe ingresar un número válido",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // MÉTODO PARA VALIDAR DÍA SEGÚN EL MES
    private boolean esDiaValido(int dia, int mes) {
        if (dia < 1) return false;

        int maxDias = obtenerMaximoDiasMes();
        return dia <= maxDias;
    }

    // MÉTODO PARA OBTENER MÁXIMO DE DÍAS SEGÚN EL MES
    private int obtenerMaximoDiasMes() {
        switch (this.mesNacimiento) {
            case 2: // Febrero
                return 29;
            case 4: case 6: case 9: case 11: // Meses con 30 días
                return 30;
            default: // Meses con 31 días
                return 31;
        }
    }

    // MÉTODOS DE CÁLCULO
    public int calcularEdad() {
        java.time.LocalDate hoy = java.time.LocalDate.now();
        java.time.LocalDate nacimiento = java.time.LocalDate.of(anioNacimiento, mesNacimiento, diaNacimiento);
        return java.time.Period.between(nacimiento, hoy).getYears();
    }

    public int frecuenciaCardiacaMaxima() {
        return 220 - calcularEdad();
    }

    public String rangoFrecuenciaCardiacaEsperada() {
        double min = frecuenciaCardiacaMaxima() * 0.50;
        double max = frecuenciaCardiacaMaxima() * 0.85;
        return String.format("%.1f - %.1f pulsos/min", min, max);
    }


    public double calcularBMI() {
        // BMI = peso (kg) / ((altura (m) * altura (m)))
        double alturaMetros = altura / 100; // Convertir cm a metros
        return peso / (alturaMetros * alturaMetros);
    }

    public String clasificacionBMI() {
        double bmi = calcularBMI();

        if (bmi < 18.5) {
            return "Bajo peso";
        } else if (bmi >= 18.5 && bmi <= 24.9) {
            return "Normal";
        } else if (bmi >= 25 && bmi <= 29.9) {
            return "Sobrepeso";
        } else {
            return "Obeso";
        }
    }

    // MÉTODO PARA MOSTRAR TABLA BMI
    public String mostrarTablaBMI() {
        return "VALORES DE BMI:\n" +
                "Bajo peso: menos de 18.5\n" +
                "Normal: entre 18.5 y 24.9\n" +
                "Sobrepeso: entre 25 y 29.9\n" +
                "Obeso: 30 o más";
    }

    // MÉTODO PARA MOSTRAR TODOS LOS DATOS
    public void mostrarPerfilCompleto() {
        System.out.println("=== PERFIL MÉDICO COMPLETO ===");
        System.out.println("Nombre: " + primerNombre + " " + apellido);
        System.out.println("Sexo: " + sexo);
        System.out.println("Fecha de nacimiento: " + diaNacimiento + "/" + mesNacimiento + "/" + anioNacimiento);
        System.out.println("Altura: " + altura + " cm");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Edad: " + calcularEdad() + " años");
        System.out.println("BMI: " + String.format("%.2f", calcularBMI()) + " - " + clasificacionBMI());
        System.out.println("Frecuencia cardiaca máxima: " + frecuenciaCardiacaMaxima() + " pulsos/min");
        System.out.println("Rango de frecuencia esperada: " + rangoFrecuenciaCardiacaEsperada());
        System.out.println("\n" + mostrarTablaBMI());
    }
}