public class GranTurismo extends CocheDeCarreras {
    private int PesoExtraLastre;

    public GranTurismo(String marca, String modelo, int velocidadMaxima, int PesoExtraLastre){
        super(marca, modelo, velocidadMaxima);
        this.PesoExtraLastre = PesoExtraLastre;
    }

    public int getPesoExtraLastre(){
        return getPesoExtraLastre();
    }
    public void setPesoExtraLastre(int pesoExtraLastre){
        this.PesoExtraLastre = PesoExtraLastre;
    }

    @Override
    public void competir(){
        System.out.println("El Gran Turismo " + getMarca() + " " + getModelo() + " lleva " + this.PesoExtraLastre + " kg de lastre extra " );
        System.out.println("El piloto debe gestionar frenadas mas largas y curvas mas cerradas con este peso adicional");
    }
}
