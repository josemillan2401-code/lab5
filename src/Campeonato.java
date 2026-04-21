import java.util.ArrayList;

public class Campeonato {
    public static void main(String[] args){
        ArrayList<CocheDeCarreras> autos = new ArrayList<>();
        autos.add(new PrototipoLM("Hyundai","NX4C TUCSON",189,true));
        autos.add(new PrototipoLM("TOYOTA","7YSN",200,true));
        autos.add(new GranTurismo("Porsche","911 GT3 R",285,45));
        autos.add(new GranTurismo("Volkswagen","28NHR",150,50));

        System.out.println("Campeonato Mundial de Resistencia");
        for (int i = 0; i <autos.size();
             i++){
            System.out.println("Vehículo" + (i + 1) + " ");
            autos.get(i).mostrarDatos();
            autos.get(i).competir();
            System.out.println();
        }
    }
}
