#include <iostream>
#include <locale>

using namespace std;

void preencheVetor(int *ptr);
void exibeVetor(int *ptr);
void calculaSoma(int *ptr);

int main()
{   setlocale(LC_ALL,"Portuguese");

    int vet[10];
    preencheVetor(&vet[0]);
    exibeVetor(&vet[0]);
    calculaSoma(&vet[0]);



    return 0;
}

void preencheVetor(int *ptr)
{
    int i;

    for(i=0; i<10; i++)
    {
        cout<<"Informe o "<<i+1<<"º valor: ";
        cin>>ptr[i];
    }
}

void exibeVetor(int *ptr)
{
    for(int i=0; i<10; i++)
    {
        cout<<"Vetor: "<<ptr[i]<<"   ";
    }
}

void calculaSoma(int *ptr)
{
    int soma=0;

    for(int i=0; i<10; i++)
    {
    ptr[i] += soma;
    cout<<"Soma: "<<ptr[i];
    }
}
