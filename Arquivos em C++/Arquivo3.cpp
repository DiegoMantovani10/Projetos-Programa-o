#include <iostream>
#include <fstream>
using namespace std;

int main()
{   ofstream arql;
   //ios::app - abre o arquivo no final (depois do último caractere)
   arql.open("nomes.txt", ios::app);
   if (arql.is_open())
   //insere nomes no fianl do arquivo (foi aberto com ios::app)
   {
       arql << "Michael Afton" << endl;
       arql << "Dave Afton" << endl;
       arql.close();
   }

    else
    {
       cout << "ERRO: arquivo não foi aberto ou não existe" << endl;
    }
    return 0;
}
