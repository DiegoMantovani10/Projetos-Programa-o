#ifndef ESFERA_H_INCLUDED
#define ESFERA_H_INCLUDED

struct Esfera
{
    float raio;
    float area;
    float volume;
};

void recebeRaio(Esfera *ptr);
void calculaArea(Esfera *ptr);
void calculaVolume(Esfera *ptr);
void exibeResultado(Esfera *ptr);

#endif // ESFERA_H_INCLUDED
