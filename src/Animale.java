public class Animale {
    String nome;

    public void Animale(String nome) {
        this.nome = nome;
    }

    public void parla() {
        System.out.println(nome + " parla e si esprime in maniera articolata");
    }

    /*
        Per il multi threading la classe astratta Animale deve estendere Thread e implementare Serialize

        Crea una lista di thread per runnare tutti gli animali in loop
     */

    public static void gerarchia(){

    }

}
