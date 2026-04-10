#include <iostream>
#include <cstring>
#include <locale>
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    char texto[] = "Este exemplo busca por um determinado caracter dentro de uma string.";
    char *ptr;
    cout<<"Procurando por 's' no texto: \n\n"<<texto<< endl<<endl;
    ptr=strchr(texto,'s');

    if(*ptr)
    {
        cout<<endl<<"A letra s apareceu a primeira vez na posição: "<<ptr-texto+1<<endl;
    }

    else
    {
        cout<<"Letra não encontrada no texto.";
    }

    return 0;
}
