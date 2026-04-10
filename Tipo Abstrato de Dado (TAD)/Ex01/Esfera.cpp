#include <iostream>
#include <cmath>
#include "Esfera.h"

using namespace std;

void recebeRaio(Esfera *ptr)
{
    do
    {
        cout<<"Digite o valor do Raio: ";
        cin>>ptr->raio;
    }
    while(ptr->raio <= 0);
}

void calculaArea(Esfera *ptr)
{
    ptr->area = 4 * M_PI*pow(ptr->raio,2);
}
void calculaVolume(Esfera *ptr)
{
    ptr->volume = (4.0/3) * M_PI*pow(ptr->raio,2);
}
void exibeResultado(Esfera *ptr)
{
    cout<<"\nInformações da Esfera: \n"<<
    "\nRaio: "<<ptr->raio<<
    "\nArea: "<<ptr->area<<
    "\nVolume: "<<ptr->volume;

}
