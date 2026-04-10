#include <iostream>
#include <locale>
using namespace std;

void soma(int, int);

int main()
{   setlocale(LC_ALL,"Portuguese");

    int x, y, *ptr1, *ptr2;

    cout<<"Digite um valor: ";
    cin>>x;
    cout<<endl<<"Digite outro valor: ";
    cin>>y;
    cout<<endl<<"A soma é: "<<soma(x,y)<<endl<<endl;
    return 0;
}


void soma(int a, int b)
{
    return a+b;
}
