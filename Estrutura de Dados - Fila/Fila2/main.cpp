#include <iostream>
#include <locale.h>
#include <windows.h>
#include "Fila2.h"
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");
    SetConsoleCP(1252);
    SetConsoleOutputCP(1252);

    char op;

    FILA Fila;
    criarFila(&Fila);

    do
    {
        cout<<"\nFILA ESTÁTICA!\n"
              "Informe a opção desejada:\n"
              "1 - Para inserir um elemento na fila.\n"
              "2 - Para exibir o primeiro elemento.\n"
              "3 - Para exibir o último elemento.\n"
              "4 - Para remover um elemento da fila.\n"
              "5 - Para exibir os elementos da fila.\n"
              "6 - Para exibir quantos elementos pares existem na fila e quais são eles.\n"
              "7 - Para exibir a fila de trás para frente.\n"
              "S - Para sair do menu.\n"
              "--> ";
              cin>>op;
              op = toupper(op);
              switch(op)
              {
                  case '1':
                      inserirElemento(&Fila);
                  break;

                  case '2':
                      {
                      int x=filaEhVazia(&Fila);
                      if(x==1)
                        exibirElemento(Fila.dados[Fila.inicio]);
                      }
                  break;

                  case '3':
                      {
                      int x=filaEhVazia(&Fila);
                      if(x==1)
                        exibirElemento(Fila.dados[Fila.fim]);
                      }
                  break;

                  case '4':
                      removerElemento(&Fila);
                  break;

                  case '5':
                      exibirElementosFila(&Fila);
                  break;

                  case '6':
                      exibirPar(&Fila);
                  break;

                  case '7':
                      exibirReverso(&Fila);
                  break;

                  case 'S':
                      cout<<"Saindo do Menu!\n";
                  break;
              }
    }

    while(op != 'S');

    return 0;
}
