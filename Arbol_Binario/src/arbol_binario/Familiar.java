
package arbol_binario;

public class Familiar {
    private String nombre;
    private int edad;
    private String ocupacion;
    private boolean finado;
    private String lugarNacimiento;

    public Familiar(String nombre, int edad, String ocupacion, boolean finado,
            String lugarNacimiento) {
        
        this.nombre = nombre;
        this.edad = edad;
        this.ocupacion = ocupacion;
        this.finado = finado;
        this.lugarNacimiento = lugarNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getOcupacion() {
        return ocupacion;
    }

    public boolean isFinado() {
        return finado;
    }

    public String getLugarNacimiento() {
        return lugarNacimiento;
    }

    @Override
    public String toString() {
        String estado = finado ? "Finado" : "Vivo";
        return "Nombre: " + nombre
                + " | Edad: " + edad
                + " | Ocupacion: " + ocupacion
                + " | Estado: " + estado
                + " | Lugar de nacimiento: " + lugarNacimiento;
    }
}
