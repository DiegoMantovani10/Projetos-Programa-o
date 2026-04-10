#include <iostream>
#include <fstream>
using namespace std;

int main()
{   /*Outra forma: arquivo a ser aberto já é colocado diretamente após o nome da variável arquivo*/

    ofstream arql ("nomes.txt");
    //função is_open - testa se o arquivo está realmente aberto
    if (arql.is_open())
    {
        arql << "Willian Afton" << endl;
        arql << "Michael Afton" << endl;
        arql << "Henry Emilly" << endl;
        arql.close();
    }
    return 0;
}
