#include <iostream>
#include "sort.h"
#include <locale.h>
#define tam 10
using namespace std;

int main()
{   setlocale(LC_ALL, "Portuguese");
    char menu1, menu2;
    int vetor[tam];
    do{
    cout<<"\n========== MENU ==========\n";
    cout<<"\nSelecione uma opção:\n";
    cout<<"1 - Preencher Vetor\n"<<"0 - Sair do Programa\n"<<"-->";

    cin >> menu1;
    cin.ignore();

    switch(menu1)
    {
    case'1':
        preencherVetor(vetor);
        cout<<endl;
        cout<<"\nEscolha uma das opções de Ordenação:\n"<<
        "1 - Bubble Sort\n"<<
        "2 - Selection Sort\n"<<
        "3 - Insertion Sort\n"<<
        "0 - Sair do Menu\n";
        cin>> menu2;
        cin.ignore();

        switch(menu2)
        {
        case'1':
            bubbleSort(vetor);
            break;
        case'2':
            selection(vetor);
            break;
        case'3':
            insertion(vetor);
            break;
        default:
            cout<<"";
            break;
        }
        break;
    case'0':
        cout<<"\nEncerrando o Sistema\n";
        break;
    default:
        cout<<"\nOpção Inválida\n";
        break;
    }
    }while(menu1!='0');

    return 0;
}
