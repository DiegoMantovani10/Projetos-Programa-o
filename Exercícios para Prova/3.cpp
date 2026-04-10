#include <iostream>

using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    int vetor1[10];

for(int i=0; i<10; i++)
    {
    cout<<"Digite o "<<i+1<<"º valor do Vetor 1: ";
    cin>>vetor1[i];
    }

    cout<<endl<<endl<<"O vetor em ordem inversa é: "<<endl<<endl;

    for(int i=9; i>-1; i--)
    {
    cout<<vetor1[i]<<" - ";
    }

    return 0;
}
