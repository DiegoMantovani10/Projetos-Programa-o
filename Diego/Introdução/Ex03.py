preco = 0.0
lucro = 0.0
imposto = 0.0
precof = 0.0
preco = float(input("Qual é o preço de fábrica do veículo: "))
lucro = float(input("Qual é o percentual de lucro do distribuidor: "))
imposto = float(input("Qual é o percentual de impostos: "))
lucro = (preco*(lucro/100))
imposto = (preco*(imposto/100))
precof = preco + lucro + imposto
print(f"Lucro do Distribuirdor: R${lucro}")
print(f"Imposto: R${imposto}")
print(f"Preço Final: R${precof}")