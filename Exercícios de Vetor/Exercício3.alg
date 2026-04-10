algoritmo "Vetor3"

var
vet:vetor[1..10] de real
i:inteiro

inicio
 para i de 1 ate 10 faca
  escreva("Digite um número: ")
  leia(vet[i])
 fimpara
 
 para i de 1 ate 10 faca

 se (i mod 2 <> 0) entao
  vet[i] <- vet[i] * 1.05

  senao
   vet[i] <- vet[i] * 1.02

 fimse
 fimpara

 para i de 1 ate 10 faca
   escreval("O vetor resultante é equivalente à: ", vet[i])
   fimpara
   

fimalgoritmo
