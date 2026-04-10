#include <iostream>
#include <locale>
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    int vetor1[5];
    int vetor2[5];
    int vetor3[5];

    for(int i=0; i<5; i++)
    {
        cout<<"Digite o valor da posição "<<i+1<<" do Vetor A: ";
        cin>>vetor1[i];
        cout<<"Digite o valor da posição "<<i+1<<" do Vetor B: ";
        cin>>vetor2[i];
        cout<<endl<<endl;
    }

    for(int i=0; i<5; i++)
    {
        vetor3[i] = vetor1[i] + vetor2[i];
    }

     cout<<"A soma de cada posição do vetor pode ser visualizada abaixo: "<<endl<<endl;

    for(int i=0; i<5; i++)
    {
        cout<<vetor3[i]<<"    ";
    }
    cout<<endl<<endl;
    return 0;
}
