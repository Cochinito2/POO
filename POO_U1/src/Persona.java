
public class Persona {
        
    private String nombre;
    private String domicilio;
    private String telefono;  
    
    public Persona(String nombre, String domicilio, String telefono){
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.telefono = telefono;
}

    //getters
    public String getNombre(){
        return nombre;
    }
    
    public String getDomicilio(){
        return domicilio;
    }
    
    public String getTelefono(){
        return telefono;
    }
    
    //Setters
    public void setNombre(String nombre){
            this.nombre = nombre;
    }
    
    public void setDomicili(String domicilio){
        this.domicilio = domicilio;
    }
    
    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
    
    @Override
    public String toString(){
        return "Nombre: " + nombre + "\nDomicilio: " + domicilio + "\nTelefono: " + telefono;
    }
}
