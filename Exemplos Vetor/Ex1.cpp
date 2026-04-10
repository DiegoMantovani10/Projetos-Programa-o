#include <iostream>
#include <locale>
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    int vetor[5], i;

    for(i=0; i<5; i++)
    {
        cout<<"Digite um número para armazenar na posição: "<<i<<" do vetor."<<endl;
        cin>>vetor[i];
    }

    cout<<"Os valores armazenados no Vetor são: "<<endl;

    for(i=0; i<5; i++)
    {
        cout<<endl<<endl<<vetor[i]<<endl<<endl;
    }

    return 0;
}
