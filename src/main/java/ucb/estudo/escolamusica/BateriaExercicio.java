/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.escolamusica;

/**
 *
 * @author leona
 */
public class BateriaExercicio extends InstrumentoMusical{
        private int numeroPecas;
        
        public BateriaExercicio(String nome, String material, int numeroPecas) {
            super(nome, material);
            this.numeroPecas = numeroPecas;
        }
    
        @Override
        public void tocar() {
            System.out.println("Marcando o ritmo com uma batida forte na " + nome + ".");
            System.out.println("Combinando bumbo, caixa e pratos para criar a base da música.");
        }
        
        @Override
        public void afinar() {
            super.afinar();
            System.out.println("Ajustando a tensão das peles dos " + numeroPecas + " tambores do kit...");
        }
    
        @Override
        public void mostrarInformacoes() {
            super.mostrarInformacoes();
            System.out.println("Número de peças: " + numeroPecas);
        }
        
        public int getNumeroPecas() {
            return numeroPecas;
        }
}