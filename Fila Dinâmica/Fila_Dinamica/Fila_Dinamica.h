#ifndef FILA_DINAMICA_H_INCLUDED
#define FILA_DINAMICA_H_INCLUDED

struct No
{
    int inf;
    No *prox;
};

struct Fila
{
    No *inicio;
    No *fim;
    int qt;
    int vetor[];
};

Fila* criarfila();
void inserirElemento(Fila *fila);
void removerElemento(Fila *fila);
void exibirPrimeiroElemento(Fila *fila);
void exibirElementosFila(Fila *fila);
void deletarFila(Fila *fila);
void exibirUltimoElemento(Fila *fila);
void ordemInversa(Fila *fila);
void quantidadeElementos(Fila *fila);

#endif // FILA_DINAMICA_H_INCLUDED
