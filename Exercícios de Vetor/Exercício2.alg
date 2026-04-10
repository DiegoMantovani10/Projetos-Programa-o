algoritmo "Vetor2"

var
numero1:vetor[1..10] de inteiro
numero2:vetor[1..10] de inteiro
soma_numeros:vetor[1..10] de inteiro
contador:inteiro
inicio

  escreval("Números do primeiro vetor: ")
 para contador de 1 ate 10 faca
  escreva("Informe um número: ")
  leia (numero1[contador])
 fimpara
 
    escreval("Números do segundo vetor: ")
 para contador de 1 ate 10 faca
  escreva("Informe um número: ")
  leia (numero2[contador])
 fimpara
 
   para contador de 1 ate 10 faca
    soma_numeros[contador] <- numero1[contador] + numero2[contador]
   fimpara


  escreval("Soma dos valores contidos nas posições respectivas dos vetores originais: ")
 para contador de 1 ate 10 faca
  escreval(numero1[contador], " + " ,numero2[contador], " = " ,soma_numeros[contador])
 fimpara


fimalgoritmo
