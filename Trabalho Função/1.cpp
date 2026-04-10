#include <iostream>
#include <locale>
using namespace std;

float divisao(float a, float b)
{
    a / b;

    return a/b;
}


int main()
{   setlocale(LC_ALL,"Portuguese");
    int num1, num2;

    cout<<"Digite dois números para serem divididos: ";
    cin>>num1>>num2;

    divisao(num1,num2);

    cout<<"O valor da divisão é "<<divisao(num1,num2)<<endl;

    return 0;
}
