#include <iostream>
#include "Fila_Dinamica.h"

using namespace std;


Fila* criarfila()
{
    Fila *fila = new (std::nothrow) Fila;
    if(fila==nullptr)
    {
        cout<<"Não foi possível criar a fila!";
        exit(0);
    }
    cout<<"Fila Criada!\n";
    fila->inicio=nullptr;
    fila->fim=nullptr;
    return fila;
}

int filaEhVazia(Fila *fila)
{
    if(fila->inicio==nullptr)
    {
        cout<<"Fila está vazia!\n";
        return 0;
    }
    return 1;
}

void inserirElemento(Fila *fila)
{
    No *novoNo = new (std::nothrow) No;
    if(novoNo==nullptr)
    {
        cout<<"Não é possível inserir! Memória insuficiente!\n";
    }
    else
    {
        cout<<"Informe o valor a ser inserido na fila: ";
        cin>>novoNo->inf;
        novoNo->prox=nullptr;

        if(fila->fim==nullptr)
        {
         fila->fim=novoNo;
         fila->inicio=novoNo;
        }
        else
        {
         fila->fim->prox = novoNo;
         fila->fim = fila->fim->prox;
        }

        cout<<"Elemento "<<novoNo->inf<<" inserido com sucesso!\n";
        fila->qt++;

        int vetor[fila->qt];

        fila->vetor[fila->qt - 1] = novoNo->inf;
    }
}

void removerElemento(Fila *fila)
{
    if(filaEhVazia(fila)==0)
    {
     cout<<"Não existe elemento para ser removido!\n";
    }
     else
     {
         No *noAux;
         noAux = fila->inicio;
         fila->inicio = fila->inicio->prox;
         if(fila->inicio==nullptr)
             fila->fim==nullptr;

        cout<<"Elemento " << noAux->inf<< " foi removido com sucesso!\n";
        delete noAux;
        fila->qt--;
     }

}

void exibirPrimeiroElemento(Fila *fila)
{
    if(filaEhVazia(fila)==0)
        cout<<"Não há elemento na fila\n";
    else
    cout<<"Primeiro Elemento é "<<fila->inicio->inf<<".";
}

void exibirElementosFila(Fila *fila)
{
    if(filaEhVazia(fila)==0)
        cout<<"Não há elemento na fila\n";
    else
    {
        cout<<"Exibindo os elementos da fila: ";
        No *noAux;
        noAux = fila->inicio;
        while(noAux!=nullptr)
        {
        cout<< noAux->inf<<" ";
        noAux = noAux->prox;
        }
    }
}

void deletarFila(Fila *fila)
{
    if(filaEhVazia(fila)==1)
    {
        No *noAux;
        noAux = fila->inicio;
        while(noAux!=nullptr)
        {
            fila->inicio = fila->inicio->prox;
            delete noAux;
            noAux=fila->inicio;
        }
    }
    delete fila;
}

void exibirUltimoElemento(Fila *fila)
{
      if(filaEhVazia(fila)==0)
        cout<<"Não há elemento na fila\n";
    else
    cout<<"Último Elemento é "<<fila->fim->inf<<".";
}

void ordemInversa(Fila *fila)
{
     if(filaEhVazia(fila)==0)
        cout<<"Não há elemento na fila\n";
    else
    {
    cout<<"A Fila Inversa é: ";
    for(int i=fila->qt-1; i>=0; i--)
        {
        cout<<fila->vetor[i]<<"  ";
        }
    }
}

void quantidadeElementos(Fila *fila)
{
    cout<<"A Fila possui "<<fila->qt<<" elemento(s)!\n";
}
