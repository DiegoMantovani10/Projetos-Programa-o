#include <iostream>
#include <locale>
#include "Pilha.h"
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    int opc;
    Pilha pilha;
    criarPilha(&pilha);
    cout<<"\nPilha Estática!\n";
    do
    {
        cout<<"Informe a opção desejada:\n"
              "1 - para inserir um elemento na pilha.\n"
              "2 - para exibir um elemento da pilha.\n"
              "3 - para remover um elemento da pilha.\n"
              "0 - para sair do menu.\n--> ";
              cin>>opc;

              switch(opc)
              {

              case 1:
                inserirPilha(&pilha);
                break;


              case 2:
                exibirElemento(&pilha);
                break;

              case 3:
                removerElemento(&pilha);
                break;

              case 0:
                cout<<"Saindo do menu!\n";
                break;

                default: cout<<"Opcão Inválida!\n";
              }
              cout<<"\n-------------------------------\n\n";
    }

    while(opc!=0);

    return 0;
}
