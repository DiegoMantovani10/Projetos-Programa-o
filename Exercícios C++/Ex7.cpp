#include <iostream>
#include <cstring>
#include <locale>
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    char palavra1[20], palavra2[20];
    cout<<"Digite a palavra 1: " <<endl<<endl;
    cin>> palavra1;
    cout <<"Digite a palavra 2: "<<endl<<endl;
    cin>>palavra2;
    if (strcmp(palavra1, palavra2)==0)
    {
        cout<<endl<<endl<<"As palavras são iguais";
    }


    else
    {
        cout<<"As palavras são diferentes";
    }

    return 0;
}
