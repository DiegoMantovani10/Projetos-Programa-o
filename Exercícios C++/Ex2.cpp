#include <iostream>
#include <locale>

using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    string nome;

    cout << "Olá, vamos conversar?" << endl<<endl;
    //PERGUNTA 1
    cout<< "Qual é seu nome ? ";
    getline(cin,nome);
    cout << "\n Nossa, "<<nome<< ", que nome feio. \n";

    return 0;
}
