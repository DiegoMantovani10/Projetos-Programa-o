#include <iostream>
#include "Lista_Dinamica.h"

using namespace std;

Lista* criarLista(){
    Lista *lista = new (std::nothrow) Lista;
    if(lista==nullptr){
        cout<<"Erro na alocação da lista!";
        exit(0);
    }
    lista->inicio=nullptr;
    lista->qtd=0;
    return lista;
}

int listaEhVazia(Lista *lista){
    if(lista->inicio==nullptr){
        cout<<"Lista está vazia!\n";
        return 0;
    }
    else
        return 1;
}

void inserirElementoLista(Lista *lista, int dado){
    No *novoNo = new (std::nothrow) No;
    if(novoNo==nullptr) //não alocou espaço na memória
        cout << "Erro de alocação! Novo nó não foi criado!\n";
    else{ // novoNo alocado na memória corretamente
        novoNo->info = dado;
        novoNo->prox=nullptr;

        if(lista->inicio==nullptr){ //se a lista for vazia
            lista->inicio = novoNo;
        }
        else{ // se a lista tiver elemento
            No *noAnt, *noAux;
            noAux = lista->inicio;
            while(noAux!=nullptr && novoNo->info > noAux->info){
                noAnt = noAux;
                noAux = noAux->prox;
            }
            if(noAux == lista->inicio){ // inserção no início da lista
                novoNo->prox = noAux;
                lista->inicio = novoNo;
            }
            else{ // inserção no meio ou final da lista
                noAnt->prox = novoNo;
                novoNo->prox = noAux;
            }
        }
        lista->qtd++;

        if((novoNo->info%5) == 0)
            lista->qtd5++;

        if(novoNo->info>5)
            lista->qtd05++;
    }
}

void removerElementoLista(Lista *lista, int dado){
    if(listaEhVazia(lista)!=0){
        No *noAux, *noAnt;
        noAux = lista->inicio;
        while(noAux!=nullptr && dado>noAux->info){
            noAnt = noAux;
            noAux = noAux->prox;
        }
        if(dado==noAux->info){ //encontrei o dado
            if(noAux==lista->inicio)
                lista->inicio = noAux->prox;
            else
                noAnt->prox = noAux->prox;

            lista->qtd--;
            if((noAux->info%5) == 0)
            {
                lista->qtd5--;
            }

            if(noAux->info>5)
            {
                lista->qtd05--;
            }

            delete noAux;
            cout<<"Elemento encontrado e removido com sucesso!\n";
        }
        else  // não encontrei o dado
            cout << "O dado não está presente na lista!\n";
    }
}

void exibirElementosLista(Lista *lista){
    if(listaEhVazia(lista)!=0){
        No *noAux = lista->inicio;
        while(noAux!=nullptr){
            cout << noAux->info << " -> ";
            noAux= noAux->prox;
        }
        cout << " nulo.";
    }
}

void consultarElementoLista(Lista *lista, int dado){
    if(listaEhVazia(lista)!=0){
        No *noAux = lista->inicio;
        while(noAux!=nullptr && dado > noAux->info)
            noAux=noAux->prox;

        if(noAux->info == dado)
            cout << "Elemento está contido na lista!\n";

        else
            cout << "Elemento não está contido na lista.\n";
    }
}

void exibirElementosDivisiveisLista(Lista *lista){
    if(listaEhVazia(lista)!=0){
        No *noAux = lista->inicio;
        cout << "Elementos divisíveis por cinco: ";
        while(noAux!=nullptr){
            if((noAux->info%5) == 0)
            {
            cout << noAux->info << " -> ";
            }
            else
            {
             cout<<" ";
            }
            noAux= noAux->prox;
        }
        cout << "\n--------------------";
        cout << "\nQuantidade de elementos na lista divisíveis por cinco: " << lista->qtd5;
    }
}

void exibirElementosMaioresLista(Lista *lista){
    if(listaEhVazia(lista)!=0){
        No *noAux = lista->inicio;
        int posicao = 0;
        cout << "Elementos maiores que cinco: \n";
        while(noAux!=nullptr){
                posicao++;
            if(noAux->info > 5)
            {
            cout << noAux->info
            << " -> Posição: " << posicao
            << "\n";
            }
            noAux= noAux->prox;
        }
        cout << "\n--------------------";
        cout << "\nQuantidade de elementos na lista maiores que cinco: " << lista->qtd05;
    }
}

void excluirLista(Lista *lista){
    No *noAux;
    while(lista->inicio!=nullptr){
        noAux=lista->inicio;
        lista->inicio = noAux->prox;
        delete noAux;
    }
    delete lista;
}
