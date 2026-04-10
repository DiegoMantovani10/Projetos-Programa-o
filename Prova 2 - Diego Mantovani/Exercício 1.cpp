#include <iostream>
#include <locale>
#include <fstream>
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    int n;
    cout<<"Programa para cadastrar Participantes em Campeonato de Taekwondo."<<endl;
    cout<<"Quantos participantes você vai cadastrar? ";
    cin>>n;

    struct Dados
    {
        char nome[20];
        float peso;
        int idade;
        char faixa[10];
        char sexo[10];
    } dados[n];

cout<<endl<<endl;

    for(int i=0; i<n; i++)
    {
        cout<<"INFORME O NOME DO COMPETIDOR: ";
        cin>>dados[i].nome;
        cout<<"INFORME O PESO DO COMPETIDOR: ";
        cin>>dados[i].peso;
        cout<<"INFORME A IDADE DO COMPETIDOR: ";
        cin>>dados[i].idade;
        cout<<"INFORME A FAIXA DO COMPETIDOR: ";
        cin>>dados[i].faixa;
        cout<<"INFORME O SEXO DO COMPETIDOR: ";
        cin>>dados[i].sexo;
        cout<<endl<<endl;
    }

    ofstream arquivo;
    arquivo.open("Participantes.txt",ios::app);
    if(arquivo.is_open())
    {
          for(int i=0; i<n; i++)
    {
        arquivo<<"NOME DO COMPETIDOR: "<<dados[i].nome;
        arquivo<<endl<<"PESO DO COMPETIDOR: "<<dados[i].peso;
        arquivo<<endl<<"IDADE DO COMPETIDOR: "<<dados[i].idade;
        arquivo<<endl<<"FAIXA DO COMPETIDOR: "<<dados[i].faixa;
        arquivo<<endl<<"SEXO DO COMPETIDOR: "<<dados[i].sexo;
        arquivo<<endl;
        arquivo<<"-----------------------------------------------------------------------";
        arquivo<<endl;
    }
    arquivo.close();
    }
    else
    {
        cout<<"ERRO: ARQUIVO NÃO ESTÁ ABERTO OU NÃO EXISTE";
    }

    return 0;
}
