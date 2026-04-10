#include <iostream>
#include <locale>
using namespace std;

int obtem_valor(void)
{
    int valor;
    cout<<"Entre um valor: ";
    cin>>valor;
    return valor;
}

int main()
{   setlocale(LC_ALL,"Portuguese");
    int a, b;

    a=obtem_valor();
    b=obtem_valor();
    cout<<"Soma = "<<a+b<<endl;
    return 0;
}
