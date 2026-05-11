public class Transportadora{
    public void transportar(Transportavel item, String endereco){

        System.out.println("Transportando " + item.getClass().getSimpleName() +
                " para: " + endereco + ". Peso: " + item.getPeso() + "kg");

    }
}