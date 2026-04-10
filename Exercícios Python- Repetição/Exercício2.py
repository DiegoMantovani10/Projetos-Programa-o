lado1 = 0.0
lado2 = 0.0
lado3 = 0.0
tipo = ""

lado1 = int(input("Digite o lado 1 do triângulo: "))
lado2 = int(input("Digite o lado 2 do triângulo: "))
lado3 = int(input("Digite o lado 3 do triângulo: "))

if(lado1 + lado2 > lado3 and lado2 + lado3 > lado1 and lado3 + lado1 > lado2):
    print("Os lados formam um triângulo")
    
    if(lado1 == lado2 and lado1 == lado3 and lado2 == lado3):
        tipo = "Equilátero"
        print(f"Esse triângulo é {tipo}")
    else:
        if(lado1 == lado2 or lado1 == lado3 or lado2 == lado3):
            tipo = "Isóceles"
            print(f"Esse triângulo é {tipo}")
        else:
            tipo = "Escaleno"
            print(f"Esse triângulo é {tipo}")
else:
    print("Os lados não formam um tiângulo")