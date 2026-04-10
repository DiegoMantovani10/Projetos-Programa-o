#ifndef PILHA_DINAMICA_H_INCLUDED
#define PILHA_DINAMICA_H_INCLUDED

#include <iostream>
#include <string.h>

using namespace std;

struct Funcionario
{
    string nome, cargo;
    float salario;
};

struct PILHA
{
    Funcionario func;
    PILHA *prox;
};

typedef struct PILHA *Pilha;
typedef struct PILHA No;

Pilha *criarPilha();
int pilhaEhVazia(Pilha *topo);
void inserirElemento(Pilha *topo);
void exibirElemento(Pilha *topo);
void removerElemento(Pilha *topo);
void deletarPilha(Pilha *topo);

#endif // PILHA_DINAMICA_H_INCLUDED
