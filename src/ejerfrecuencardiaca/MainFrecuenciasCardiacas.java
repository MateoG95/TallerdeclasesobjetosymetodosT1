package ejerfrecuencardiaca;


import javax.swing.JOptionPane;

public class MainFrecuenciasCardiacas {
    public static void main(String[] args) {
        // Ingreso de datos
        String nombre = JOptionPane.showInputDialog("Ingrese su primer nombre:");
        String apellido = JOptionPane.showInputDialog("Ingrese su apellido:");

        // Crear objeto
        FrecuenciasCardiacas persona = new FrecuenciasCardiacas();
        persona.setNombre(nombre);
        persona.setApellido(apellido);

        // Pedir fecha con validación interactiva
        persona.pedirFechaCompleta();

        // Pedir año
        int anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su año de nacimiento:"));
        persona.setAnio(anio);

        // Mostrar resultados
        System.out.println("===== DATOS DE FRECUENCIA CARDIACA =====");
        persona.mostrarDatos();

        String mensaje = "Nombre: " + persona.getNombre() + " " + persona.getApellido() +
                "\nFecha de nacimiento: " + persona.getDia() + "/" + persona.getMes() + "/" + persona.getAnio() +
                "\nEdad: " + persona.calcularEdad() + " años" +
                "\nFrecuencia máxima: " + persona.frecuenciaMaxima() + " pulsos/min" +
                "\nRango esperado: " + persona.frecuenciaEsperada() + " pulsos/min";

        JOptionPane.showMessageDialog(null, mensaje, "Resultados", JOptionPane.INFORMATION_MESSAGE);
    }
}