
package main;

import javax.swing.*;
import Metodo.Metodo;


public class main {
    public static void main(String args[]){
    int i;
    Metodo m = new Metodo();
 
    int vet = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor para ser o tamanho do seu vetor"));
    
    //Tamanho do vetor com base no valor do input 
    int[] vetor = new int[vet];
    
    //preenchimento do vetor
    for(i=0;i < vet;i++){
    vetor[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor para a " + i + " 'casa' do vetor"));
    }
    
    int QntNegativo = m.SomaNegativo(vetor,vet, 0);
    System.out.println("A QUANTIDADE DE NUMEROS NEGATIVOS NESTE VETOR CRIADO POR VOCE É => " + QntNegativo);
    }
}
