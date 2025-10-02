/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ucb.estudo.escolamusica;

/**
 *
 * @author leona
 */
public class EscolaDeMusica {

    public static void main(String[] args) {
        System.out.println("Iniciar a Orquestra");
        
        InstrumentoMusical[] banda = new InstrumentoMusical[4];
       //criando os objetos que compõem banda
        banda[0] = new ViolaoExercicio("Violão", "Madeira de Cedro", 6);
        banda[1] = new PianoExercicio("Piano", "Madeira e Metal", 88);
        banda[2] = new BateriaExercicio("Bateria", "Vários", 5);
        banda[3] = new SaxofoneExercicio("Saxofone", "Latão", "Alto");
        
        EscolaDeMusica escola = new EscolaDeMusica();
        escola.apresentar(banda);
}
    
    //método que simula a apresentação da banda
    public void apresentar(InstrumentoMusical[] banda) {
        System.out.println("---A Orquestra vai começar---");
        
        //Afinando os instrumentos
        System.out.println("--- Afinação dos Instrumentos ---");
        for (InstrumentoMusical instrumento : banda) {
            instrumento.afinar();
        }
        System.out.println();
        
        //apresentação dos instrumentos
        System.out.println("--- Instrumentos começam a tocar ---");
        for (InstrumentoMusical instrumento : banda) {
            instrumento.tocar();
        }
        System.out.println();
        
        //Mostrando informações dos instrumentos
        System.out.println("--- Mostrando informações dos Instrumentos ---");
        for (int i = 0; i < banda.length; i++) {
            System.out.println("Instrumento musical " + (i + 1) + ": ");
            banda[i].mostrarInformacoes();
            banda[i].tocar(); // Toca novamente após mostrar as informações
            System.out.println();
    } 
  }
}
