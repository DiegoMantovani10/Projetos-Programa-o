idade = 0
sexo = ""
contador = 0
media = 0
mulheres = 0
maior = 0

for contador in range (1,21,1):
    print(f"Aluno {contador}: ")
    idade = int(input("Informe a sua idade: "))
    media = (idade + media)
    sexo = input("Informe o seu sexo (M - Masculino / F - Feminino): ")
    if(sexo.upper() == 'F'):
        mulheres = mulheres + 1
    if(idade >= 18):
        maior = maior + 1

media = media / contador
print("A turma está lotada !")
print(f"A idade média dos candidatos é {media:,.0f}")
print(f"Existem {mulheres} mulheres inscritas")
print(f"{maior} candidatos são maiores de idade")