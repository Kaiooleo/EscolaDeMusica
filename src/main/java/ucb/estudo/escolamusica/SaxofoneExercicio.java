/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.escolamusica;

/**
 *
 * @author leona
 */
public class SaxofoneExercicio extends InstrumentoMusical{
        private String tipo;
        
        public SaxofoneExercicio(String nome, String material, String tipo) {
            super(nome, material);
            this.tipo = tipo;
        }
    
        @Override
        public void tocar() {
            System.out.println("Soprando uma melodia de jazz aveludada no " + nome + ".");
            System.out.println("O som expressivo do saxofone preenche o ambiente.");
        }
        
        @Override
        public void afinar() {
            super.afinar();
            System.out.println("Ajustando a embocadura e a posição da boquilha...");
        }
    
        @Override
        public void mostrarInformacoes() {
            super.mostrarInformacoes();
            System.out.println("Tipo: " + tipo);
        }
        
        public String getTipo() {
            return tipo;
        }
}