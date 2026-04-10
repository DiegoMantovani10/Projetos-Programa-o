#include <iostream>
#include <locale>
using namespace std;

int menor_numero(int, int, int);

int main()
{   setlocale(LC_ALL,"Portuguese");

    int num1, num2, menor;

    cout<<"Digite o primeiro número: ";
    cin>>num1;
    cout<<endl<<"Digite o segundo número: ";
    cin>>num2;

    cout<<endl<<"O menor número é: "<<menor_numero(num1,num2, menor)<<endl<<endl;
    return 0;
}

int menor_numero(int numero1, int numero2, int menor)
{
    if(numero1<numero2)
    {
        menor = numero1;
        return menor;
    }
    else if(numero1>numero2)
    {
        menor = numero2;
        return menor;
    }
    else
    {
        cout<<endl<<"Nenhum"<<endl<<endl;
    }

}
