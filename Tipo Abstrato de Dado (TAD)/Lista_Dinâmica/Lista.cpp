#include <iostream>
#include "Lista.h"

using namespace std;

Lista* criarLista()
{
    Lista *lista = new (std::nothrow) Lista;
    if(lista == nullptr)
    {
        cout<<"Erro na alocação da lista";
        exit(0);
    }
    lista->inicio=nullptr;
    lista->qtd=0;
    return lista;
}

int listaEhVazia(Lista *lista)
{

 if(lista->inicio==nullptr)
 {
     cout<<"Lista está vazia\n";
     return 0;
 }

 else
 {
     return 1;
 }

}

void inserirElementoLista(Lista *lista, int dado)
{
    No *novoNo = new (std::nothrow) No;
    if(novoNo==nullptr)
    {
        cout<<"Erro de alocação! Novo nó não foi criado!\n";
    }
    else
    {
        novoNo->info = dado;
        novoNo->prox = nullptr;

        if(lista->inicio==nullptr)
        {
            lista->inicio = novoNo;
            lista->qtd++;
        }
        else
        {
            No *noAnt, *noAux;
            noAux = lista->inicio;
            while(noAux!=nullptr && novoNo->info > noAux->info)
            {
                noAnt = noAux;
                noAux = noAux->prox;
            }
            if(noAux==lista->inicio)
            {
                novoNo->prox = noAux;
                lista->inicio = novoNo;
                lista->qtd++;
            }
            else
            {
                noAnt->prox = novoNo;
                novoNo->prox = noAux;
                lista->qtd++;
            }
        }
    }
}

void removerElementoLista(Lista *lista, int dado)
{
    if(listaEhVazia(lista)!=0)
    {
        No *noAux, *noAnt;
        noAux = lista->inicio;
        while(noAux!=nullptr && dado>noAux->info)
            {
                noAnt = noAux;
                noAux = noAux->prox;
            }
            if(dado==noAux->info)
            {
                if(noAux==lista->inicio)
                {
                    lista->inicio = noAux->prox;
                    lista->qtd--;
                    delete noAux;
                }
                else
                {
                    noAnt->prox = noAux->prox;
                    lista->qtd--;
                    delete noAux;
                }
                cout<<"Elemento encontrado e removido com sucesso!\n";

            }
            else
                {
                    cout<<"O dado não está presente na lista\n";
                }
    }
}

void exibirElementosLista(Lista *lista)
{
    if(listaEhVazia(lista)!=0)
    {
        No *noAux = lista->inicio;
        while(noAux!=nullptr)
        {
            cout<< noAux->info << " -> ";
            noAux = noAux->prox;
        }
        cout<<" nulo. \n";
    }
}

void consultarElementoLista(Lista *lista, int dado)
{
     if(listaEhVazia(lista)!=0)
    {
        No *noAux = lista->inicio;
        while(noAux!=nullptr && dado!=noAux->info)
        {
            noAux = noAux->prox;
        }
        if(noAux->info==dado)
        {
            cout<<"Elemento está contido na lista!\n";
        }
        else
        {
             cout<<"Elemento não está contido na lista!\n";
        }

    }
}

void excluirLista(Lista *lista)
{

}
