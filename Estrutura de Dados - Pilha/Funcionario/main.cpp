#include <iostream>
#include <locale>
#include "Funcionario.h"
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

 int opc;
    Pilha funcionario;
    criarPilha(&funcionario);
    cout<<"\nFuncionários!\n";
    do
    {
        cout<<"Informe a opção desejada:\n"
              "1 - para inserir um funcionário.\n"
              "2 - para exibir um funcionário.\n"
              "3 - para remover um funcionário.\n"
              "0 - para sair do menu.\n--> ";
              cin>>opc;

              switch(opc)
              {

              case 1:
                inserirFuncionario(&funcionario);
                break;


              case 2:
                exibirFuncionario(&funcionario);
                break;

              case 3:
                removerFuncionario(&funcionario);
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
