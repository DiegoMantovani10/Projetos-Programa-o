#include <iostream>
#include <locale>
#include <cmath>
#include "Esfera.h"

using namespace std;

int main()
{setlocale(LC_ALL,"Portuguese");

    Esfera *ptrEsfera = new Esfera;
    recebeRaio(ptrEsfera);
    calculaArea(ptrEsfera);
    calculaVolume(ptrEsfera);
    exibeResultado(ptrEsfera);
    cout<<endl<<endl;

    delete ptrEsfera;

    return 0;
}
