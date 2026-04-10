#include "Funcionario.h"
#include <iostream>
using namespace std;

void criarPilha(Pilha *funcionario)
{
    funcionario->topo=0;
}

void inserirFuncionario(Pilha *funcionario)
{
    if(funcionario->topo < 5)
    {
     cout<<"Digite o nome do funcionário: ";
     getline(cin, funcionario->dados[funcionario->topo].nome);
     cout<<"\nDigite o cargo do funcionário: ";
     getline(cin, funcionario->dados[funcionario->topo].cargo);
     cout<<"\nDigite o salário do funcionário: ";
     cin>>funcionario->dados[funcionario->topo].salario;
     funcionario->topo++;
    }
    else
    {
        cout<<"Pilha está cheia, impossível inseir!\n";
    }
}

void exibirFuncionario(Pilha *funcionario)
{
    if(funcionario->topo>0)
    {
        cout<<"Último funcionário da pilha é: "<<funcionario->dados[funcionario->topo-1];
    }
    else
    {
        cout<<"Não há funcionários na pilha.\n";
    }
}

void removerFuncionario(Pilha *funcionario)
{
    if(funcionario->topo>0)
    {
        funcionario->topo--;
    }
    else
    {
        cout<<"Não há funcionários na pilha.\n";
    }
}
