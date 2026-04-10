valores=[0.0]*20
i=0

for i in range(0,10,1):
    valores[i] = int(input("Digite um valor: "))

for i in range(0,10,1):
    valores[i+10] = valores[9-i]


for i in range(0,20,1):
    print(f"[{valores[i]}]", end=' ')