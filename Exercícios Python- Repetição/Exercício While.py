numero = 1
maior = 0

while numero != 0:
    numero = int(input("Digite um número inteiro ou 0 se quiser parar: "))
    if(numero > maior):
        maior = numero

print(f"O maior número digitado foi {maior}")