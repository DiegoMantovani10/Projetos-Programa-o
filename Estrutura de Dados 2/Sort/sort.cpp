#include <iostream>
#include "sort.h"
#define tam 10
using namespace std;

void preencherVetor(int *vetor)
{
    for(int i=0; i<tam; i++)
    {
        cout<<"\nDigite o "<<i+1<<"º valor do Vetor: ";
        cin>>vetor[i];
    }
    cout<<"\nVetor preenchido com sucesso!\n";
    cout<<"\nVetor: ";
    for(int i=0; i<tam; i++)
    {
        cout<<vetor[i]<<"  ";
    }
}

void bubbleSort(int *vetor)
{
  int aux;
  int troca=0;
 for(int etapa=1; etapa<tam; etapa++)
 {
   troca = 0;
   for(int i=0; i <tam-etapa; i++)
   {
     if(vetor[i] > vetor[i+1])
     {
         aux = vetor[i];
         vetor[i] = vetor[i+1];
         vetor[i+1] = aux;
         troca = 1;
     }
   }
    if(troca==0)
    {
       etapa = tam;
       cout<<"\nO Vetor já está ordenado\n";
    }

 }

    cout<<"Vetor ordenado: ";
    for(int i=0; i<tam; i++)
    {
        cout<<vetor[i]<<"  ";
    }
 }


void selection(int *vetor)
{
 int aux, temp;
    for(int i=0; i<tam-1; i++)
    {
        aux = vetor[i];

    for(int j= i+1; j<tam; j++)
    {
        if(vetor[j] < vetor[i])
        {
            temp=aux;
            aux = vetor[j];
            vetor[j] = temp;
        }
        else
            cout<<"\nO Vetor já está ordenado\n";
    }
     vetor[i]=aux;
    }
    cout<<"Vetor ordenado: ";
    for(int i=0; i<tam; i++)
    {
        cout<<vetor[i]<<"  ";
    }
}

void insertion(int *vetor)
{
    int aux, i, j;
    for(i=0; i<tam; i++)
    {
     aux = vetor[i];
     j = i-1;
     while(j>=0 && vetor[j]>aux)
     {
         vetor[j+1] = vetor[j];
         j--;
     }
     vetor[j+1] = aux;
    }
    cout<<"Vetor ordenado: ";
    for(int i=0; i<tam; i++)
    {
        cout<<vetor[i]<<"  ";
    }
}
