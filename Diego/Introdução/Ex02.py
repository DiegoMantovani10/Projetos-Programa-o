medida = 0
polegadas = 0.0
jardas = 0.0
milhas = 0.0

medida = int(input("Insira a distância em pés: "))
polegadas = (medida * 12)
jardas = (medida / 3)
milhas = (jardas / 1760)

print(f"Polegadas: {polegadas}")
print(f"Jardas: {jardas:,.2f}")
print(f"Milhas: {milhas:,.2f}")