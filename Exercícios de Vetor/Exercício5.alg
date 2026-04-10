algoritmo "Matriz 3"

var
m1:vetor [1..5,1..5] de inteiro
linha,coluna:inteiro

inicio

para linha de 1 ate 5 faca
     para coluna de 1 ate 5 faca
          escreva("Digite um número: ")
          leia(m1[linha,coluna])
     fimpara
fimpara

para linha de 1 ate 5 faca
     para coluna de 1 ate 5 faca
          escreva(m1[linha,coluna])
     fimpara
     escreval()
     escreval()
fimpara

escreval("Diagonal Principal: ")

para linha de 1 ate 5 faca
     para coluna de 1 ate 5 faca
           se(linha = coluna) entao
            escreva(m1[linha,coluna])
           fimse
     fimpara
fimpara


fimalgoritmo
