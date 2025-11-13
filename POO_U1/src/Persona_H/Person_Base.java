
package Persona_H;

public abstract class Person_Base {
    
    protected String nombre;
    protected String apellidoPaterno;
    protected String apellidoMaterno;
    protected int edad;
    protected int id;
    protected static int iD = 24240611;
 
    public Person_Base(String nombre, String apellidoPaterno, 
            String apellidoMaterno, int edad){
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.edad = edad;
        this.id = iD++;
    }
    
    @Override
    public String toString(){
        return "\nNombre: " + nombre + "\nApellido Paterno: " + apellidoPaterno +
                "\nApellido Materno: " + apellidoMaterno + "\nEdad: " + edad + 
                "\nID: " + id;
    }
}