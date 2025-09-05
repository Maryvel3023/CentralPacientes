package central;

public class Paciente {
    private int id;
    private String nombre;
    private int edad;
    private String clinica;

    public Paciente(int id, String nombre, int edad, String clinica) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.clinica = clinica;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "ID=" + id +
                ", Nombre='" + nombre + '\'' +
                ", Edad=" + edad +
                ", Clínica='" + clinica + '\'' +
                '}';
    }
}
