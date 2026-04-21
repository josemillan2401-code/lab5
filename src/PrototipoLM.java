public class PrototipoLM extends CocheDeCarreras{
    private boolean sistemaHibrido;

    public PrototipoLM(String marca, String modelo, int velocidadMaxima, boolean sistemaHibrido){
        super(marca, modelo, velocidadMaxima);
        this.sistemaHibrido = sistemaHibrido;
    }

    public boolean isSistemaHibrido(){
        return sistemaHibrido = sistemaHibrido;
    }
    public void setSistemaHibrido(boolean sistemaHibrido){
        this.sistemaHibrido = sistemaHibrido;
    }

    @Override
    public void competir() {
        if (sistemaHibrido){
            System.out.println("El Prototipo: " + getMarca() + "está compitiendo usando su MOTOR HIBRIDO de alta tecnología");
        } else {
            System.out.println("El prototipo " + getMarca() + " " + getModelo() + "está compitiendo usando su MOTOR DE COMBUSTION");
        }
    }
}
