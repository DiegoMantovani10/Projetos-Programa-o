#ifndef JOGADOR_H_INCLUDED
#define JOGADOR_H_INCLUDED

using namespace std;

struct Jogador
{
    string nome;
    string time;
    string posicao;
    int partida;
    int gol;

};


void recebeValor(Jogador *ptr);
void mostraValor(Jogador *ptr);

#endif // JOGADOR_H_INCLUDED
