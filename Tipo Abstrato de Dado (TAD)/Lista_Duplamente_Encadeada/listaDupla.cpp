#include <iostream>
#include "listaDupla.h"
using namespace std;

Lista* criarLista()
{
    Lista *lista = new (std::nothrow) Lista;
    if(lista==nullptr)
    {
        cout<<"Erro! Não alocou espaço na memória para a lista!\n";
        exit(0);
    }
    lista->inicioLista = nullptr;
    lista->qtd = 0;
    return lista;
}

void listaEhVazia(Lista *lista)
{
    if(lista->inicioLista==nullptr)
    {
        cout<<"Lista está vazia!!\n";
        return 0;
    }

    return 1;
}

void inserirElementoListaDupla(Lista *lista, int info)
{

    No *novoNo = new (std::nothrow) No;

    if(novoNo==nullptr)
    {
        cout<<"Erro na alocação de memória para o novoNo.\n";
    }

    else
    {
        novoNo->info = info;
        novoNo->prox = nullptr;
        novoNo->ant = nullptr;

        if(listaEhVazia(lista)==0)
        {
            lista->inicioLista = novoNo;
        }
        else
        {
            No *noAux = lista->inicioLista;
            while(noAux->prox!=nullptr && novoNo->info>noAux->info)
            {
            noAux=noAux->prox;
            }
        }
        if(novoNo->info < noAux->info && noAux->prox==nullptr)
        {
            novoNo->prox=noAux;
            noAux->ant=novoNo;
            lista->inicioLista=novoNo;
        }
        else if(novoNo->info > noAux->info)
        {
           noAux->prox = novoNo;
           novoNo->ant = noAux;
        }
        else
        {
            novoNo->prox = noAux;
            novoNo->ant = noAux->ant;
            novoNo->ant->prox = novoNo;
            noAux->ant = novoNo;
        }

             lista->qtd++;
    }

}

void removerElementoListaDupla(Lista *lista, int info)
{
    if(listaEhVazia(lista)!=0)
    {
        No *noAux = lista->inicioLista;
        while(noAux->prox!=nullptr && info > noAux->info)
        {
            noAux = noAux->prox;
        }
    }
}

