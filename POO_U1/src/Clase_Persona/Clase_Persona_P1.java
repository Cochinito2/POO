
package Clase_Persona;

public class Clase_Persona_P1 {
    
    private String nombre;
    private String apellido;
    private int edad;
    private String correo;
    private String telefono;
    
    public Clase_Persona_P1(String nombre,String apellido, int edad,String correo,String telefono){
        
       this.nombre = nombre;
       this.apellido = apellido;
       this.edad = edad;
       this.correo = correo;
       this.telefono = telefono;
    }
        //Metodos Getters
    public String getNombre(){
        return nombre;
    }
    public String getApellido(){
        return apellido ;
    }
    public int getEdad(){
        return edad;
    }
    public String getCorreo(){
        return correo;
    }
    public String getTelefono(){
        return telefono;
    }
       //Metodos Setters
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setApellido(String apellido){
        this.apellido = apellido;
    }
    public void setEdad(int edad){
        this.edad = edad;
    }
    public void setCorreo(String correo){
        this.correo = correo;
    }
    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
    
    //Metodo para mostrar info
    public void mostrarInfo(){
        System.out.println("\tNombre: " + nombre);
        System.out.println("\tApellidos: " + apellido);
        System.out.println("\tEdad: "+ edad);
        System.out.println("\tCorreo electronico: " + correo);
        System.out.println("\tTelefono: "+ telefono);
    }
}
