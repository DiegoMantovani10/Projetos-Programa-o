nome = ""
idade = 0.0
categoria = ""

nome = input("Digite o nome do nadador: ")
idade = int(input("Informe sua idade: "))

if(idade >=5 and idade <= 7):
    categoria = "Infantil A"
else:
    if(idade >=8 and idade <= 11):
        categoria = "Infantil B"
    else:
        if(idade >=12 and idade <= 13):
            categoria = "Juvenil A"
        else:
            if(idade >=14 and idade <= 17):
                categoria = "Juvenil B"
            else:
                if(idade >= 18):
                    categoria = "Adulto"
                else:
                    categoria = "Inválida"
print(f"{nome}, você tem {idade} anos e está na categoria {categoria}")