#include <iostream>
#include <locale>
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    int matriz[2][3];
    int i, j;
    //preenchimento da matriz
    for(i=0; i<2; i++)
    {
        for(j=0; j<3; j++)
        {
            cout<<"Digite o valor para preencher a matriz ["<<i<<","<<j<<"]:"<<endl;
            cin>>matriz[i][j];
        }
    }

    //mostrando os valores na tela
    cout<<endl<<endl;
    for(i=0;i<2;i++)
    {
        for(j=0; j<3; j++)
        {
            cout<<matriz[i][j] << "\t";
        }
        cout<<endl<<endl<<endl;
    }

    return 0;
}
