#include <iostream>
#include <locale.h>
#include <windows.h>
#include "Fila_Dinamica.h"
using namespace std;

int main()
{setlocale(LC_ALL,"Portuguese");
    SetConsoleCP(1252);
    SetConsoleOutputCP(1252);

    char op;

    Fila *fila;
    fila = criarfila();

    do
    {
        cout<<"\nFILA ESTÁTICA!\n"
              "Informe a opção desejada:\n"
              "1 - Para inserir um elemento na fila.\n"
              "2 - Para remover um elemento da fila.\n"
              "3 - Para exibir o primeiro elemento.\n"
              "4 - Para exibir os elementos da fila.\n"
              "5 - Para exibir o último elemento da fila.\n"
              "6 - Para exibir a Fila em ordem inversa.\n"
              "7 - Para exibir a quantidade de elementos na Fila.\n"
              "S - Para sair do menu.\n"
              "--> ";
              cin>>op;
              op = toupper(op);

              switch(op)
              {
                  case '1':
                  inserirElemento(fila);
                  break;

                  case '2':
                  removerElemento(fila);
                  break;

                  case '3':
                  exibirPrimeiroElemento(fila);
                  break;

                  case '4':
                  exibirElementosFila(fila);
                  break;

                  case '5':
                  exibirUltimoElemento(fila);
                  break;

                  case '6':
                  ordemInversa(fila);
                  break;

                  case '7':
                  quantidadeElementos(fila);
                  break;

                  case 'S':
                      cout<<"Saindo do Menu!\n";
                  break;

                  default:
                    cout<<"Opção inválida! Digite Novamente\n";
              }
              cout<<"\n---------------------------------\n\n";
    }
    while(op != 'S');

    deletarFila(fila);

    return 0;
}
