import java.util.Arrays;

public class JogoPrincipal {

    public static void main(String[] args) {

        System.out.println("PASSO 1: Cadastrando itens no guarda-roupas virtual...");

        Item jaleco = new Item("Jaleco Branco", TipoItem.PARTE_CIMA, Arrays.asList("Médica", "Cientista"), Arrays.asList("Hospital", "Laboratório"));
        Item calcaSocial = new Item("Calça Social Branca", TipoItem.PARTE_BAIXO, Arrays.asList("Médica", "Advogada"), Arrays.asList("Hospital", "Escritório"));
        Item sapatoFechado = new Item("Sapato Fechado Confortável", TipoItem.SAPATO, Arrays.asList("Médica"), Arrays.asList("Hospital"));
        Item estetoscopio = new Item("Estetoscópio", TipoItem.ACESSORIO, Arrays.asList("Médica"), Arrays.asList("Hospital"));

        Item topBiquini = new Item("Top de Biquíni", TipoItem.PARTE_CIMA, Arrays.asList("Surfista"), Arrays.asList("Praia"));
        Item shortsPraia = new Item("Shorts de Praia", TipoItem.PARTE_BAIXO, Arrays.asList("Surfista"), Arrays.asList("Praia"));
        Item chinelo = new Item("Chinelo", TipoItem.SAPATO, Arrays.asList("Surfista"), Arrays.asList("Praia"));
        Item oculosSol = new Item("Óculos de Sol", TipoItem.ACESSORIO, Arrays.asList("Surfista", "Advogada"), Arrays.asList("Praia", "Parque"));

        System.out.println("\nPASSO 2: Cadastrando as bonecas...");
        Boneca barbieMedica = new Boneca("Barbie", "Médica");
        Boneca barbieSurfista = new Boneca("Barbie", "Surfista");

        System.out.println("\nPASSO 3: Criando looks...");

        Look lookHospital = new Look();
        lookHospital.setItemSuperior(jaleco);
        lookHospital.setItemInferior(calcaSocial);
        lookHospital.setSapato(sapatoFechado);
        lookHospital.adicionarAcessorio(estetoscopio);

        Look lookPraia = new Look();
        lookPraia.setItemSuperior(topBiquini);
        lookPraia.setItemInferior(shortsPraia);
        lookPraia.setSapato(chinelo);
        lookPraia.adicionarAcessorio(oculosSol);
        
        Look lookMisto = new Look();
        lookMisto.setItemSuperior(jaleco); 
        lookMisto.setItemInferior(shortsPraia); 
        lookMisto.setSapato(chinelo); 
        
        System.out.println("\nPASSO 4: Avaliando as combinações...");
        
        barbieMedica.avaliarLook(lookHospital, "Hospital");

        barbieMedica.avaliarLook(lookHospital, "Praia");
        
        barbieMedica.avaliarLook(lookMisto, "Hospital");

        barbieSurfista.avaliarLook(lookPraia, "Praia");
    }
}