#include <iostream>
#include <locale.h>
#include <windows.h>
#include "Fila2.h"

using namespace std;

void criarFila(FILA *Fila)
{
    Fila->inicio=0;
    Fila->fim=-1;
    Fila->qt=0;
}

int filaCheia(FILA *Fila)
{
    if(Fila->qt==MAX)
    {
        cout<<"Fila está cheia!\n";
        return 0;
    }
    return 1;
}

int filaEhVazia(FILA *Fila)
{
    if(Fila->qt==0)
    {
        cout<<"Fila está vazia!\n";
        return 0;
    }
    return 1;
}

void inserirElemento(FILA *Fila)
{
    int x=filaCheia(Fila);
    if(x==1)
    {
        Fila->fim++;
        if(Fila->fim==MAX)
            Fila->fim=0;

        cout<<"Informe o valor a ser inserido: ";
        cin>>Fila->dados[Fila->fim];
        Fila->qt++;
    }
    else cout<<"Não é possível fazer inserção!\n";
}

void removerElemento(FILA *Fila)
{
    int x=filaEhVazia(Fila);
    if(x==1)
    {
        Fila->inicio++;
        if(Fila->inicio==MAX)
            Fila->inicio=0;
        Fila->qt--;
        if(Fila->qt==0){
            Fila->inicio=0;
            Fila->fim-1;
        }
    }
    else cout<<"Não é possível remover!\n";
}

void exibirElementosFila(FILA *Fila)
{
    int x = filaEhVazia(Fila);
    if(x==1){
        int j;
        for(int i=0, j=Fila->inicio; i<Fila->qt; i++){

        cout<<Fila->dados[j];
        j++;
        if(j==MAX)
            j=0;
    }
    }
    else cout<<"Não há elementos para exibir!\n";
    cout<<"\n";
}

void exibirElemento(int elemento)
{
    cout << elemento << " \n";
}

void exibirPar(FILA *Fila)
{
    int x = filaEhVazia(Fila);
    if(x==1)
    {
        cout<<"\nElementos pares da fila: ";
       int j, cont=0;
        for(int i=0, j=Fila->inicio; i<Fila->qt; i++)
        {
            if((Fila->dados[j]%2) == 0)
            {
            cout<<Fila->dados[j];
            cont++;
            }
            else cout <<"  ";
            j++;
            if(j==MAX)
            j=0;
        }
        cout<<"\nQuantidade de elementos pares na fila: "<<cont<<"\n";
    }
    else cout<<"Não há elementos para exibir!\n";
}

void exibirReverso(FILA *Fila)
{
    int x = filaEhVazia(Fila);
    if(x==1){
        cout<<"\n Fila Reversa: ";
        int j;
        for(int i=0, j=Fila->fim; i<Fila->qt; i++){

        cout<<Fila->dados[j];
        j--;
        if(j<0)
            j=MAX - 1;
    }
    }
    else cout<<"Não há elementos para exibir!\n";
    cout<<"\n";
}
