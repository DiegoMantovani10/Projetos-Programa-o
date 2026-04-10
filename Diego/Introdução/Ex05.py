salario = 0.0
valort = 0.0
comissao = 0.0
salariof = 0.0
salario = float(input("Insira o seu salário: "))
valort = float(input("Insira o valor total de suas vendas: "))
comissao = (valort * (4/100))
salariof = salario + comissao
print(f"A comissão recebida das vendas é de R${comissao}")
print(f"Seu salário final é de R${salariof}")