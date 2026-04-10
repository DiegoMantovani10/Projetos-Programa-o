#include <iostream>
#include "Funcionario.h"
#include <locale.h>
#include <windows.h>
#include <string.h>

using namespace std;

int main()
{setlocale(LC_ALL,"Portuguese");
 SetConsoleCP(1252);
 SetConsoleOutputCP(1252);

    char opc;
    Pilha *topo;
    topo = criarPilha();
    do
    {
    cout<<"Pilha Dinâmica!\n"
           "Informe a opção desejada:\n"
           "1 - Inserir Funcionário na pilha.\n"
           "2 - Exibir o Funcionario do topo.\n"
           "3 - Remover o Funcionário do topo.\n"
           "0 - Sair do menu.\n"
           "--> ";
    cin>>opc;
    switch(opc)
    {
        case'1':
        inserirElemento(topo);
        break;


        case'2':
        exibirElemento(topo);
        break;


        case'3':
        removerElemento(topo);
        break;


        case'0':
        cout<<"Saindo do menu...\n";
        break;


        default: cout<<"Opção Inválida!\n";
    }

    cout<<"\n-------------------------------\n\n";

    }
    while(opc!='0');
    deletarPilha(topo);
    return 0;
}
