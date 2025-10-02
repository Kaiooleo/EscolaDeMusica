/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.escolamusica;

/**
 *
 * @author leona
 */
public class PianoExercicio extends InstrumentoMusical{
        private int numeroTeclas;
        
        public PianoExercicio(String nome, String material, int numeroTeclas) {
            super(nome, material);
            this.numeroTeclas = numeroTeclas;
        }
    
        @Override
        public void tocar() {
            System.out.println("Pressionando as " + numeroTeclas + " teclas do " + nome + " para criar uma harmonia clássica.");
            System.out.println("Uma sonata ecoa pelas cordas do piano.");
        }
        
        @Override
        public void afinar() {
            super.afinar();
            System.out.println("Ajustando a tensão das cordas com um diapasão para cada uma das " + numeroTeclas + " notas...");
        }
    
        @Override
        public void mostrarInformacoes() {
            super.mostrarInformacoes();
            System.out.println("Número de teclas: " + numeroTeclas);
        }
        
        public int getNumeroCordas() {
            return numeroTeclas;
        }
}
