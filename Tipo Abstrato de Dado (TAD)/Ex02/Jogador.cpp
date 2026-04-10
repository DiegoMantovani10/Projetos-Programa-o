#include <iostream>
#include "Jogador.h"

using namespace std;

void recebeValor(Jogador *ptr)
{
    for(int i=0; i<3; i++)
    {
        cout<<i+1<<"º Partida: \n";
        cout<<"Digite o nome do jogador: ";
        getline(cin, ptr[i].nome);
        cout<<"Digite o time do jogador: ";
        getline(cin, ptr[i].time);
        cout<<"Digite a posição do jogador: ";
        getline(cin, ptr[i].posicao);
        do
        {
        cout<<"Digite o numero de partidas jogadas: ";
        cin>>ptr[i].partida;
        if(ptr[i].partida < 0)
        {
            cout<<"\nERRO: Digite uma quantidade válida de partidas\n";
        }
        }
        while(ptr[i].partida < 0);
        cout<<"Digite o numero de gols: ";
        cin>>ptr[i].gol;
        cin.ignore();
        cout<<endl<<endl;
    }
}
void mostraValor(Jogador *ptr)
{
     for(int i=0; i<3; i++)
    {
        cout<<"\n\n"<<i+1<<"º Partida: \n";
        cout<<"Nome do jogador: "<<ptr[i].nome;
        cout<<"Time do jogador: "<<ptr[i].time;
        cout<<"Número de partidas jogadas: "<<ptr[i].partida;
        if(ptr[i].partida == 0)
        {
           ptr[i].posicao =  "Nenhuma";
           ptr[i].gol = 0;
        }
        cout<<"Posição do jogador: "<<ptr[i].posicao;
        cout<<"Quantos gols o jogador fez: "<<ptr[i].gol;
        cout<<endl<<endl;
    }
}

