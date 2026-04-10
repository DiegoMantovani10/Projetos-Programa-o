#ifndef FILA_H_INCLUDED
#define FILA_H_INCLUDED
#define MAX 6
#include <iostream>
using namespace std;

struct FILA
{
    int qt, inicio, fim, dados[MAX];
};

void criarFila(FILA *Fila);
int filaCheia(FILA *Fila);
int filaEhVazia(FILA *Fila);
void inserirElemento(FILA *Fila);
void removerElemento(FILA *Fila);
void exibirElementosFila(FILA *Fila);
void exibirElemento(int elemento);
void exibirPar(FILA *Fila);
void exibirReverso(FILA *Fila);

#endif // FILA_H_INCLUDED
