#ifndef FUNCIONARIO_H_INCLUDED
#define FUNCIONARIO_H_INCLUDED
#include <iostream>

using namespace std;

struct Funcionario
{
    string nome, cargo;
    float salario;
};

struct Pilha
{
    Funcionario dados[5];
    int topo;
};

void criarPilha(Funcionario *funcionario);
void inserirFuncionario(Funcionario *funcionario);
void exibirFuncionario(Funcionario *funcionario);
void removerFuncionario(Funcionario *funcionario);

#endif // FUNCIONARIO_H_INCLUDED
