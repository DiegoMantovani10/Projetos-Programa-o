#include <iostream>
#include <locale>
using namespace std;

float area(float a, float b)
{
    return a*b;
}





int main()
{   setlocale(LC_ALL,"Portuguese");

    int n;
    float largura, comprimento, soma;

    cout<<"Quantos cômodos têm o imóvel?"<<endl;
    cin>>n;

    cout<<endl<<endl;

    for(int i=0; i<n; i++)
    {
        cout<<"Digite a largura do cômodo "<<i+1<<endl;
        cin>>largura;
        cout<<"Digite o comprimento do cômodo "<<i+1<<endl;
        cin>>comprimento;
        cout<<"O cômodo possui "<<area(largura,comprimento)<<" metros de construção.";
        cout<<endl<<endl<<endl;
        soma += area(largura,comprimento);
    }

    cout<<endl<<endl<<endl<<"O imóvel possui ao menos: "<<soma<<"m²"<<endl<<endl<<endl;

    return 0;
}
