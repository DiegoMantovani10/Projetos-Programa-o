n1=0.0
n2=0.0
n3=0.0
ma=0.0
mp=0.0
tipo=""

def media_aritmetica(nota1, nota2, nota3, Tipo):
    
    if(Tipo == "A"):
        ma = (nota1 + nota2 + nota3)/3
        return ma
    
    elif(Tipo == "P"):
        mp = (nota1*5 + nota2*3 + nota3*2)/10
        return mp

    else:
        print("Tipo inválido")

n1 = float(input("Informe a primeira nota: "))
n2 = float(input("Informe a segunda nota: "))
n3 = float(input("Informe a terceira nota: "))
tipo = input("Informe o tipo de média(A - para aritmética ou P - para ponderada): ").upper()
print(f"A média das notas é: {media_aritmetica(n1,n2,n3,tipo)}")