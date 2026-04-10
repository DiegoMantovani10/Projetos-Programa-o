#include <iostream>
#include <cstring>
#include <windows.h>
#include <locale>
using namespace std;
int main()
{   setlocale(LC_ALL,"Portuguese");

    SetConsoleCP(1252);
    SetConsoleOutputCP(1252);

int nota1, nota2, nota3;
float media;
string nome;
cout << "Esse programa faz a soma e três notas de uma pessoa e mede a média delas"<<endl;
cout<< "Digite seu nome completo: ";
getline(cin,nome);
cout<< "Digite a primeira nota: \n";
cin>>nota1;
cout<< "Digite a segunda nota: \n";
cin>>nota2;
cout<< "Digite a terceira nota: \n";
cin>>nota3;

media = (nota1 + nota2 +nota3)/3;

cout<<endl<<nome<<", sua média é "<<media<<endl;


    return 0;
}
