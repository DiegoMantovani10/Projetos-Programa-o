m1=[[0]*5, [0]*5, [0]*5,[0]*5,[0]*5]
linha = 0
coluna =0

for linha in range(0,5,1):
    for coluna in range(0,5,1):
        m1[linha][coluna] = int(input("Informe o número: "))

for linha in range(0,5,1):
    for coluna in range(0,5,1):
        if(m1[linha] == m1[coluna]):
            print(f"{m1[linha][coluna]}", end=' ')
        else:
            print("  ", end=' ')
    
    print()
    
