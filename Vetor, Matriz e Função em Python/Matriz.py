m1=[[0]*4, [0]*4, [0]*4]
linha = 0
coluna =0

for linha in range(0,3,1):
    for coluna in range(0,4,1):
        m1[linha][coluna] = int(input("Informe o número: "))

for linha in range(0,3,1):
    for coluna in range(0,4,1):
        print(f"{m1[linha][coluna]}", end=' ')
    print()