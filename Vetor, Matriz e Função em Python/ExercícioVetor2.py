valores=[0.0]*50
i=0

for i in range(0,50,1):
    valores[i] = float(input("Digite um valor: "))

for i in range(0,50,1):
    print(f"[{valores[i]}]", end=' ')

for i in range(0,50,1):
    if(valores[i]%2 == 0):
     valores[i] = valores[i] + (valores[i] * 0.02)

    else:
         valores[i] = valores[i] + (valores[i] * 0.05)

print()
print("----------Vetor após a mudança---------- ")
for i in range(0,50,1):
    print(f"[{valores[i]}]", end=' ')