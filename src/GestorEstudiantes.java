import java.util.ArrayList;

public class GestorEstudiantes {
    private  ArrayList<Estudiante> estudiantes= new ArrayList<>();

    //metodos para el sistema
    public void agregarEstudiante(Estudiante e){
        estudiantes.add(e);
        System.out.println("Se añadió estudiante correctamente");
    }

    public void mostrarEstudiantes(){
        if(estudiantes.isEmpty()){
            System.out.println("No hay estudiantes añadidos en el sistema");
        } else{
            System.out.println("Los estudiantes añadidos son:");
            for(Estudiante e: estudiantes) {
                System.out.println(e);
            }
        }
    }
    
    public Estudiante buscarEstudiante(String id){
        for(Estudiante e:estudiantes) {
            if (e.getId().equals(id)) {
                //estudiante encontrado
                return e;
            }
        }
        return null;
    }

    public void eliminarEstudiante(String id){
        Estudiante e=buscarEstudiante(id);
        if(e!= null){
            estudiantes.remove(e);
            System.out.println("Estudiante eliminado");
        } else {
            System.out.println("Estudiante no existente");
        }
    }
}
