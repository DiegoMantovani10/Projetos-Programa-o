#include <iostream>
#include <locale>
#include <fstream>
using namespace std;

int main()
{   setlocale(LC_ALL,"Portuguese");

    ofstream arquivo;
    //ofstream - Arquivo para saída de daods

    arquivo.open ("Arquivo.txt");
    //Abre o arquivo. Cria o arquivo caso ele não exista

    arquivo << "Gabriel" << endl;
    arquivo << "Lucas" << endl;
    arquivo << "Ricardo" << endl;
    arquivo << "Diego" << endl;
    arquivo << "Danilo" << endl;
    arquivo << "Davi" << endl;

    arquivo.close(); //Fecha o arquivo
    return 0;
}
