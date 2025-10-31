public class Estudiante {
    private String id;
    private String nombre;
    private int edad;
    private double promedio;

    public Estudiante(String id, String nombre, int edad,
                      double promedio) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }
    @Override
    public String toString(){
        return "ID: "+id+"| Nombre: "+nombre+"| Edad: "+edad+"| Promedio: "+promedio;
    }
}
