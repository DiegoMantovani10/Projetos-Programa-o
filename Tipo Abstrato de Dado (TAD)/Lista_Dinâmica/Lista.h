#ifndef LISTA_H_INCLUDED
#define LISTA_H_INCLUDED

struct No
{
    int info;
    No *prox;
};

struct Lista
{
    No *inicio;
    int qtd;
};


#endif // LISTA_H_INCLUDED
