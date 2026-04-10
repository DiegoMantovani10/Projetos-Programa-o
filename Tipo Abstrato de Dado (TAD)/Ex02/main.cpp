#include <iostream>
#include <locale>
#include "Jogador.h"

using namespace std;

int main()
{ setlocale(LC_ALL, "Portuguese");

    Jogador *ptrjog = new Jogador[3];

    recebeValor(ptrjog);
    mostraValor(ptrjog);

    delete[] ptrjog;

    return 0;
}
