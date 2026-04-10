#include <iostream>
#include <locale>
using namespace std;

int main()
{   fflush(stdin);
    setlocale(LC_ALL,"Portuguese");

    int NMAQUINA = 2;

    struct EstruturaMaquina
    {
     char nome[60];
     char modelo[10];
     int codigo;
     char local[20];
     char objetivo[60];
     int ano;
    } strMaquina[NMAQUINA];

    int i;
    for(i=0;i<NMAQUINA;i++)
    {
        fflush(stdin);
        cout<<"Informe o nome da empresa fabricante:  ";
        fflush(stdin);
        cin.getline(strMaquina[i].nome,60);
        cout<<"Informe o modelo da máquina:  ";
        fflush(stdin);
        cin.getline(strMaquina[i].modelo,10);
        cout<<"Informe o código ID da máquina:  ";
        fflush(stdin);
        cin>>strMaquina[i].codigo;
        cout<<"Informe a localização da máquina:  ";
        fflush(stdin);
        cin.getline(strMaquina[i].local,20);
        cout<<"Informe o objetivo da máquina:  ";
        fflush(stdin);
        cin.getline(strMaquina[i].objetivo,60);
        cout<<"Informe o ano de fabricação da máquina:  ";
        fflush(stdin);
        cin>>strMaquina[i].ano;
        cout<<endl;

        fflush(stdin);
    }

    cout<<"\nMáquinas registradas com sucesso!\n\n";

    for(i=0;i<NMAQUINA;i++)
    {   fflush(stdin);
        cout<<"Empresa Fabricante: "<<strMaquina[i].nome<<endl;
        fflush(stdin);
        cout<<"Modelo: "<<strMaquina[i].modelo<<endl;
        fflush(stdin);
        cout<<"Código ID: "<<strMaquina[i].codigo<<endl;
        fflush(stdin);
        cout<<"Localização: "<<strMaquina[i].local<<endl;
        fflush(stdin);
        cout<<"Objetivo: "<<strMaquina[i].objetivo<<endl;
        fflush(stdin);
        cout<<"Ano de Fabricação: "<<strMaquina[i].ano<<endl<<endl;
        fflush(stdin);
    }
    return 0;
}
