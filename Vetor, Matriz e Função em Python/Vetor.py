nome_alunos=[""]*30
contador=0

for contador in range (0,30,1):
    nome_alunos[contador] = input("Informe o nome: ")

for contador in range(0,30,1):
    print(f"Nome: {nome_alunos[contador]}")