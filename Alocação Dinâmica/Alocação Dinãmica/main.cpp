#include <iostream>
#include <locale>
using namespace std;

int main()
{ setlocale(LC_ALL,"Portuguese");

    int **p, i, j, N = 2 , M = 3;

    p = new int* [N];


    for(i=0; i<N ;i++)
    {
    p[i]= new int [M];
    for(j=0 ; j<M; j++)
    {
    cout<<"Digite o valor da Matriz 2x3: ";
    cin >> *p[i];
    p[i]++;
    }
    p++;
    }
    p -= N;
    (*p) -= M;

    cout<<endl<<endl<<"Matriz 2x3: "<<endl;

    for(i=0; i<N; i++)
    {
     cout<<endl;
     for(j=0 ; j<M; j++)
     {
     cout << *p[i] << " ";
     p[i]++;
     }
      p++;
      p[i+1] -= M;
    }
    cout<<endl;

    for (i=0; i<M; i++)
    delete[] p[i];

    delete[] p;

    return 0;
}
