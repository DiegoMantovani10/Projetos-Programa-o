#include <iostream>
#include <locale>
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    int vetor[5], i;

    for(i=0; i<5; i++)
    {
        cout<<"Digite o "<<i+1<<"º número: ";
        cin>>vetor[i];
    }


    for(i=0; i<5; i++)
    {
        if(vetor[i]%2==0)
        {
            cout<<vetor[i]<<" - Par "<<endl<<endl;
        }

        else
        {
            cout<<vetor[i]<<" - Ímpar "<<endl<<endl;
        }
    }

    return 0;
}
