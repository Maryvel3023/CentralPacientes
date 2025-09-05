package central;

public class ListaPacientes {
    private Nodo cabeza;

    public ListaPacientes() {
        this.cabeza = null;
    }

    // Agregar paciente
    public void agregarPaciente(Paciente paciente) {
        Nodo nuevo = new Nodo(paciente);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        System.out.println("✅ Paciente agregado correctamente.");
    }

    // Buscar paciente por ID
    public Paciente buscarPaciente(int id) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.paciente.getId() == id) {
                return actual.paciente;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    // Eliminar paciente por ID
    public boolean eliminarPaciente(int id) {
        if (cabeza == null) return false;

        if (cabeza.paciente.getId() == id) {
            cabeza = cabeza.siguiente;
            return true;
        }

        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.paciente.getId() == id) {
                actual.siguiente = actual.siguiente.siguiente;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    // Mostrar todos los pacientes
    public void mostrarPacientes() {
        if (cabeza == null) {
            System.out.println("⚠ No hay pacientes registrados.");
            return;
        }

        Nodo actual = cabeza;
        while (actual != null) {
            System.out.println(actual.paciente);
            actual = actual.siguiente;
        }
    }
}

