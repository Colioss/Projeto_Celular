// Classe Principal para testar o código
public class TesteCelular {
    public static void main(String[] args) {
        System.out.println("Gerenciando a bateria do meu Celular");
        Celular meuCelular = new Celular();

        // 1. usando o celular
        System.out.println("\nUsando o Youtube por um tempo...");
        meuCelular.usar(20); //Bateria vai para 30%
        //2. Usando mais ainda, até o limite
        System.out.println("\nJogando um jogo pesado...");
        meuCelular.usar(40); // Tenta tirar 40%, mas a bateria só tem 30%. O método vai zerar
        System.out.println("Bateria final após jogar: " + meuCelular.getNivelBateria() + "%");

        //3 Colocando para carregar
        System.out.println("\nConectando na tomada...");
        meuCelular.carregar(80); //Bateria vai para 80%

        //4. Tentando carregar mais do que o limite
        System.out.println("\nDeixando carregar mais um pouco...");
        meuCelular.carregar(30); //Tentaria ir para 110%, mas a lógica interna vai travar em 100%
        System.out.println("Bateria final após carregar: " + meuCelular.getNivelBateria() + "%");

        /*5. Tentativa de manipulação direta (ILEGAL)
        Se descomentar a linha abaixo, o código não compila
        meuCelular.nivelBateria = 5000; // ERRO: 'nivelBateria' has private access in 'Celular'
        */
    }
        }