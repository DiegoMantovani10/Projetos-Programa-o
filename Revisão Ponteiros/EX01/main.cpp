#include <iostream>
#include <locale>
using namespace std;

void calculaSoma(int a, int b, int *ptr);


int main()
{   setlocale(LC_ALL,"Portuguese");

    int a, b, r;

    cout<<"Informe o primeiro número: ";
    cin>>a;

    cout<<endl<<"Informe o segundo número: ";
    cin>>b;

    calculaSoma(a, b, &r);

    cout<<endl<<endl<<"O resultado é: "<<r<<endl<<endl;

    return 0;
}

void calculaSoma(int a, int b, int *ptr)
{
    *ptr = 2*a + 2*b;
}
