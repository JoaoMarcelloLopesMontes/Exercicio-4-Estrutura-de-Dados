/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Metodo;


public class Metodo {
    
    public Metodo(){
    super();
    
    }
    
    public int SomaNegativo(int vet[],int tamanho,int contador){
     //Caso tamanho = 0 implica que o vetor inteiro ja foi percorrido, pois  tamanho = 1 ira fazer  1-1 na chamada da função.
     //Verificando assim a posição [0] do vetor 
     //Quando tamanho for = 0 fara  0 - 1, o que resulta em -1, implicando que o vetor inteiro ja foi percorrido
     
     //retorna o contador que contem a soma da quantidade de numeros negativos do vetor
     if(tamanho == 0)return contador;
     
    //(posição que esta sendo verificada está passado para variavel "ultima".

     int ultima = tamanho - 1;
                   
     //verificação se o valor contido na posição que esta sendo verificado é negativo
    if(vet[ultima] < 0)contador ++;
   
    //Looping que esta percorrendo o vetor.
    //Onde vet é o próprio vetor sendo passado.
    //tamanho - 1 é a variavel que esta sendo utilizado para percorrer o vetor (-1 para ser a proxima em ordem decrescente até 0).
    //Contador é passado de função para função com seu valor sendo atualizado para no final quando caso base (tamanho = 0 ) seja atingido retorne o valor total de numeros negativos.
    return SomaNegativo(vet,tamanho - 1 ,contador);
    
    }
}
