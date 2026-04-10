#include <iostream>
#include <locale>
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    int n, i;
    float vetor[n], soma;

    cout<<"Digite quantos produtos você deseja comprar: ";
    cin>>n;

    for(i=0; i<n; i++)
    {
        cout<<"Informe o valor do "<<i+1<<"º produto: ";
        cin>>vetor[n];

        soma += vetor[n];
    }

    cout<<endl<<endl<<"O valor total da compra é R$"<<soma<<endl<<endl;

    return 0;
}
