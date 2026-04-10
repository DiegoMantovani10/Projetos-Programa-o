#include <iostream>
#include <fstream>
using namespace std;

int main()
{   ofstream nomes;
    nomes.open("nomes.txt", ios::app);
    char nome[10];
    for(int i=0; i<=5; i++)
    {
        cout<<endl<<i+1<<" - "<<"Digite seu nome: ";
        cin>>nome;
        nomes<<endl<<nome;
    }
    nomes.close();
    return 0;
}
