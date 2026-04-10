#include <iostream>
#include <locale>
using namespace std;

float temperatura (float);


int main()
{   setlocale(LC_ALL,"Portuguese");
    float f;
    cout<<"Digite uma temperatura em Fahrenheit: ";
    cin>>f;

    temperatura(f);

    cout<<"Essa temperatura em Celsius é : "<<temperatura(f)<<"º"<<endl;

    return 0;
}

float temperatura (float f)
{
    (f - 32) * 5 / 9;
    return (f - 32) * 5 / 9;
}
