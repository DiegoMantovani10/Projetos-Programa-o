salario = 0.0
imposto = 0.0
salariof = 0.0

salario = float(input("Informe o seu salário base: "))
imposto = (salario * 10/100)
salariof = salario - imposto + 50

print(f"Seu salário Final é de R${salariof}")