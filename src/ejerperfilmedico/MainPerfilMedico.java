package ejerperfilmedico;

import javax.swing.JOptionPane;

public class MainPerfilMedico {
    public static void main(String[] args) {
        // Mostrar mensaje de bienvenida
        JOptionPane.showMessageDialog(null,
                "SISTEMA DE PERFIL MÉDICO\n" +
                        "Este sistema calculará su perfil médico completo incluyendo:\n" +
                        "- Índice de Masa Corporal (BMI)\n" +
                        "- Frecuencia cardiaca máxima y rango esperado\n" +
                        "- Clasificación según estándares médicos",
                "Bienvenida", JOptionPane.INFORMATION_MESSAGE);

        // Ingreso de datos básicos
        String primerNombre = JOptionPane.showInputDialog("Ingrese su primer nombre:");
        String apellido = JOptionPane.showInputDialog("Ingrese su apellido:");
        String sexo = JOptionPane.showInputDialog("Ingrese su sexo:");

        // Crear objeto PerfilMedico
        PerfilMedico paciente = new PerfilMedico();
        paciente.setPrimerNombre(primerNombre);
        paciente.setApellido(apellido);
        paciente.setSexo(sexo);

        // Pedir fecha de nacimiento con validación
        paciente.pedirFechaNacimientoConValidacion();

        // Pedir altura con validación
        boolean alturaValida = false;
        while (!alturaValida) {
            try {
                String inputAltura = JOptionPane.showInputDialog("Ingrese su altura en centímetros:");
                if (inputAltura == null) System.exit(0);

                double altura = Double.parseDouble(inputAltura);
                if (altura > 0) {
                    paciente.setAltura(altura);
                    alturaValida = true;
                } else {
                    JOptionPane.showMessageDialog(null, "Error: La altura debe ser mayor a 0", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Debe ingresar un número válido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Pedir peso con validación
        boolean pesoValido = false;
        while (!pesoValido) {
            try {
                String inputPeso = JOptionPane.showInputDialog("Ingrese su peso en kilogramos:");
                if (inputPeso == null) System.exit(0);

                double peso = Double.parseDouble(inputPeso);
                if (peso > 0) {
                    paciente.setPeso(peso);
                    pesoValido = true;
                } else {
                    JOptionPane.showMessageDialog(null, "Error: El peso debe ser mayor a 0", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Debe ingresar un número válido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Mostrar resultados en consola
        System.out.println("=" .repeat(50));
        paciente.mostrarPerfilCompleto();
        System.out.println("=" .repeat(50));

        // Mostrar resumen en ventana emergente
        String mensajeResumen = "PERFIL MÉDICO DE " + paciente.getPrimerNombre().toUpperCase() + " " + paciente.getApellido().toUpperCase() +
                "\n\nDatos Personales:" +
                "\n• Sexo: " + paciente.getSexo() +
                "\n• Fecha de nacimiento: " + paciente.getDiaNacimiento() + "/" + paciente.getMesNacimiento() + "/" + paciente.getAnioNacimiento() +
                "\n• Altura: " + paciente.getAltura() + " cm" +
                "\n• Peso: " + paciente.getPeso() + " kg" +
                "\n\nResultados Médicos:" +
                "\n• Edad: " + paciente.calcularEdad() + " años" +
                "\n• Índice de Masa Corporal (BMI): " + String.format("%.2f", paciente.calcularBMI()) +
                "\n• Clasificación: " + paciente.clasificacionBMI() +
                "\n• Frecuencia cardiaca máxima: " + paciente.frecuenciaCardiacaMaxima() + " pulsos/min" +
                "\n• Rango de frecuencia esperada: " + paciente.rangoFrecuenciaCardiacaEsperada() +
                "\n\n" + paciente.mostrarTablaBMI();

        JOptionPane.showMessageDialog(null, mensajeResumen, "RESULTADOS DEL PERFIL MÉDICO", JOptionPane.INFORMATION_MESSAGE);

        // Mensaje final
        JOptionPane.showMessageDialog(null,
                "¡Gracias por usar el Sistema de Perfil Médico!\n" +
                        "Recuerde consultar con su médico para una evaluación profesional.",
                "Fin del Programa", JOptionPane.INFORMATION_MESSAGE);
    }
}