#include <iostream>
#include <locale>
using namespace std;

int main()
{ setlocale(LC_ALL,"Portuguese");

    int vetor1[10], vetor2[10], vetor3[20], i, j;

    for(i=0; i<10; i++)
    {
        cout<<"Digite o "<<i+1<<"º valor do Vetor 1: ";
        cin>>vetor1[i];

    }
    cout<<endl<<endl;

      for(i=0; i<10; i++)
    {
        cout<<"Digite o "<<i+1<<"º valor do Vetor 2: ";
        cin>>vetor2[i];
    }

    cout<<endl<<endl;

    for(int i = 0, j = 0; i < 10; i++, j+=2)
    {
        vetor3[j] = vetor1[i];
        vetor3[j + 1] = vetor2[i];
    }

    cout<<"\nO vetor com os elementos intercalados dos vetores 1 e 2 é:\n";
    for(i=0; i<20; i++)
    {
        cout<<vetor3[i] << " - ";
    }

    return 0;
}
