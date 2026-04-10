numeros=[0.0]*10
i=0

for i in range(0,10,1):
    numeros[i] = float(input("Digite um número: "))

for i in range(9 , -1 , -1):
    print(f"[{numeros[i]}]", end=' ')