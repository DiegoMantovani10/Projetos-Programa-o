#include "Pilha.h"
#include <iostream>
using namespace std;

void criarPilha(Pilha *pilha)
{
    pilha->topo=0;
}

void inserirPilha(Pilha *pilha)
{
    if(pilha->topo < 5)
    {
     cout<<"Informe o elemento que deseja inserir na pilha: ";
     cin>>pilha -> dados[pilha->topo];
     pilha->topo++;
    }
    else
    {
        cout<<"Pilha está cheio, impossível inseir!\n";
    }
}

void exibirElemento(Pilha *pilha)
{
    if(pilha->topo>0)
    {
        cout<<"Último elemento da pilha é: "<<pilha->dados[pilha->topo-1];
    }
    else
    {
        cout<<"Não há elementos na pilha.\n";
    }
}

void removerElemento(Pilha *pilha)
{
    if(pilha->topo>0)
    {
        pilha->topo--;
    }
    else
    {
        cout<<"Não há elementos na pilha.\n";
    }
}
