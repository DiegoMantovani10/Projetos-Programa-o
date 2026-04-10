#include <iostream>
#include <locale>
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");
    int linha, coluna;

    cout<<"Quantas linhas terá a Matriz: ";
    cin>>linha;
    cout<<"Quantas colunas terá a Matriz: ";
    cin>>coluna;

    int matriz[linha][coluna];
    int soma=0, total=0, n=0, i=0, j=0;

    for(int i=0; i<linha; i++)
    {
         for(int j=0; j<coluna; j++)
         {
             cout<<endl<<"Digite o valor da posição: "<<i<<", "<<j<<" da matriz: ";
             cin>>matriz[i][j];
         }
    }
        cout<<endl<<endl<<"OS ELEMENTOS DA MATRIZ SÃO: "<<endl<<endl;

        for(int i=0; i<linha; i++)
    {
         for(int j=0; j<coluna; j++)
         {
             cout<<matriz[i][j]<<"\t";
         }
         cout<<endl<<endl<<endl;
    }

         for(int i=0; i<linha; i++)
    {
         for(int j=0; j<coluna; j++)
         {
            if(i==n)
            {
                soma += matriz[i][j];
            }
         }
         total += soma;
         cout<<"O total da linha "<<i+1<<" é: "<<soma;
         n +=1;
         soma = 0;
         cout<<endl<<endl<<endl;
    }

    cout<<"O total da matriz é: "<<total<<endl<<endl<<endl;

    return 0;
}
