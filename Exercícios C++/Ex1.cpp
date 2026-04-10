#include <iostream>
#include <locale>
#include <cstring>
using namespace std;

int main()
{ setlocale(LC_ALL,"Portuguese");

   int nota1, nota2, nota3;
   float media;
   string nome;



    cout<<endl<<"Digite seu nome completo: "<<endl<<endl;
    getline(cin,nome);

    cout<<endl<<endl<<"Insira a primeira nota: "<<endl;
    cin>>nota1;

    cout<<endl<<endl<<"Insira a segunda nota: "<<endl;
    cin>>nota2;

    cout<<endl<<endl<<"Insira a terceira nota: "<<endl;
    cin>>nota3;

    media = (nota1 + nota2 + nota3) / 3;

    cout<<endl<<endl<<"Sua média é de "<<media<<endl;

    return 0;

}
