#ifndef LISTADUPLA_H_INCLUDED
#define LISTADUPLA_H_INCLUDED

struct No
{
    int info;
    No *prox, *ant;
};

struct Lista
{
    No inicioLista;
    int qtd;
};

#endif // LISTADUPLA_H_INCLUDED
