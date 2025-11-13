
public class Constructor_Persona {
    private String nombre;
    private String apellido;
    private int edad;
    private String correo;
    private String telefono;
    
    //Opcion 1
    public Constructor_Persona(){
        this.nombre = "Desconocido";
        this.apellido = "Desconocido";
        this.edad = 0;
        this.correo = "Desconocido";
        this.telefono = "Desconocido";
    }
    
    // Opcion 2
    public Constructor_Persona(String nombre, String apellido, int edad){
        setNombre(nombre);
        setApellido(apellido);
        setEdad(edad);
        this.correo = "Desconodcido";
        this.telefono = "Desconocido";
    }
    
    //Opcion 3
    public Constructor_Persona(String nombre, String apellido, int edad,String correo, String telefono){
        setNombre(nombre);
        setApellido(apellido);
        setEdad(edad);
        setCorreo(correo);
        setTelefono(telefono);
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
        if( nombre == null){
            System.out.println("ERROR: Nombre no tiene ningun valor");
        }
        else{
            this.nombre = nombre;
        }
    }
    public void setApellido(String apellido){
        if(apellido == null){
            System.out.println("ERROR: Nombre no tiene ningun valor");
        }
        else{
           this.apellido = apellido; 
        }
        
    }
    public void setEdad(int edad){
        if (edad > 0){
           this.edad = edad;
        }
        else{
            System.out.println("ERROR: Edad no tiene ningun valor");
        }
    }
    public void setCorreo(String correo){
        if(correo == null){
            System.out.println("ERROR: Correo no tiene ningun valor");
        }
        else{
            this.correo = correo;
        }
    }
    public void setTelefono(String telefono){
        if(telefono == null){
            System.out.println("ERROR: Telefono no tiene nungun valor");
        }
        else{
            this.telefono = telefono;
        }
    }
    
    //Metodo para mostrar info
    public void mostrarInfo(){
        System.out.println("-------------------------");
        System.out.println("\tNombre: " + nombre);
        System.out.println("\tApellidos: " + apellido);
        System.out.println("\tEdad: "+ edad);
        System.out.println("\tCorreo electronico: " + correo);
        System.out.println("\tTelefono: "+ telefono);
        System.out.println("-----------------------");
    }
}

