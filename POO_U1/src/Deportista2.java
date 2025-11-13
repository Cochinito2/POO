
public class Deportista2 {//clase
    
    private String curp;
    private String nombre;
    private String apellido;
    private short edad;
    private String deporte;
    private boolean altoRendi;
    
    public Deportista2(){//Contructor deafult
        this.curp = "Desconocido";
        this.apellido = "Desconocido";
        this.nombre = "Desconocido";
        this.edad = 0; 
        this.deporte = "Desconocido";
        this.altoRendi = false;
    }
    //Cosntructor 
    public Deportista2(String curp, String nombre, String apellido, short edad,
            String deporte, boolean altoRendi){
        this.curp = curp;
        this.apellido = apellido;
        this.nombre = nombre;
        this.edad = edad; 
        this.deporte = deporte;
        this.altoRendi = altoRendi;
        
    }
        //Getters
        public String getCurp(){
            return curp;
        }
        public String getNombre(){
            return nombre;
        }
        public String getApellido(){
            return apellido;
        }
        public short getEdad(){
            return edad;
        }
        public String deporte(){
            return deporte;
        }
        public boolean getAltoRendi(){
            return altoRendi;
        }
        //Setters
        public void setCurp(String curp){
            this.curp = curp;
        }
        public void setNombre(String nombre){
            this.nombre = nombre;
        }
        public void setApellido(String apellido){
            this.apellido = apellido;
        }
        public void setEdad(short edad){
            this.edad = edad;
        }
        public void setDeporte(String deporte){
            this.deporte = deporte;
        }
        public void setAltoRendi(boolean altoRendi){
            this.altoRendi = altoRendi;
        }
        //Metodo toString
    @Override
        public String toString(){
            return "CURP: " + curp + "\nNombre: " + nombre + "\nApellido: " + apellido
                    + "\nEdad: " + edad + "\nDeporte: " + deporte 
                    + "\nAlto Rendimiento: " + altoRendi;
        }
    }
