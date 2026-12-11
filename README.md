# PrimerLote-Medium-
# Nombre: Jasso Jiménez Sergio Itan
# Numero de cuenta: 324316348

Primer Lote de Problemas (Medium)


2.Add Two Numbers

El programa crea un nodo auxiliar inicio con valor 0 y una referencia actual que apunta a él, más un acarreo que empieza en 0. El while continúa mientras queden nodos en l1 o en l2, o mientras haya acarreo pendiente. En cada iteración suma empieza valiendo el acarreo, le suma l1.val si l1 no es null (avanzando l1 = l1.next) y l2.val si l2 no es null (avanzando l2 = l2.next). Después calcula el acarreo para la siguiente posición, si suma >= 10, le resta 10 al dígito y pone acarreo = 1 si no, deja acarreo = 0. Crea un nodo nuevo con el dígito resultante, lo enlaza con actual.next = new ListNode(suma) y avanza actual = actual.next. Al final devuelve inicio.next, que es la cabeza de la lista resultado.
   
3.Longest Substring Without Repeating Characters

Usa un HashMap llamado letras que guarda la última posición donde apareció cada carácter, un índice izq que marca el inicio de la ventana actual y un maximo que empieza en 0.
Recorre s con der como el extremo derecho de la ventana. Para cada carácter c, si ya está en el mapa y su última posición (letras.get(c)) es mayor o igual a izq, significa que el carácter está dentro de la ventana actual y se repite, así que mueve izq a letras.get(c) + 1 para sacar la repetición. Luego actualiza la posición del carácter con letras.put(c, der). Después calcula el tamaño de la ventana actual como der - izq + 1 y actualiza maximo si es mayor. Al final devuelve maximo.

   
5.Longest Palindromic Substring

Usa inicio y fin para guardar los límites del palíndromo más largo encontrado hasta ahora, ambos empezando en 0. Recorre s con i, y en cada posición busca dos tipos de palíndromo: uno impar centrado en i con expandir(s, i, i), y uno par centrado entre i e i + 1 con expandir(s, i, i + 1). Toma el mayor de los dos con Math.max y, si ese largo supera al del palíndromo guardado, actualiza inicio y fin a partir de i y el largo: inicio = i - (largo - 1) / 2 y fin = i + largo / 2. Al final devuelve s.substring(inicio, fin + 1).
El método auxiliar expandir recibe dos índices izq y der y expande hacia afuera mientras no se salga de la cadena y los caracteres en ambos extremos coincidan. Cuando ya no puede expandir, devuelve der - izq - 1, que es el largo del palíndromo (los índices quedaron uno más allá de los extremos válidos).

   
6.Zigzag Conversion

Primero el codigo pone un if por si, numRows == 1, devuelve s tal cual, porque no hay zigzag, luego Crea un arreglo de StringBuilder, uno por fila, y los inicializa. Luego recorre s con i, y va agregando cada carácter a la fila actual con filas[fila].append(s.charAt(i)). Después ajusta la dirección: si está en la fila 0, va hacia abajo (direccion = 1); si está en la última fila (fila == numRows - 1), va hacia arriba (direccion = -1). Luego mueve fila += direccion para pasar a la siguiente fila del zigzag. Al terminar de recorrer s, concatena todas las filas en orden en un StringBuilder resultado y lo devuelve como string.

   
7.Reverse Integer

El codigo pasa x a long en n para evitar problemas con Integer.MIN_VALUE, detecta si es negativo con negativo = n < 0 y, si lo es, lo hace positivo con n = -n. Luego, mientras n > 0, agrega el último dígito al StringBuilder con texto.append(n % 10) y divide n = n / 10, construyendo así el número invertido como texto. Si x era 0, el StringBuilder queda vacío y devuelve 0. Después convierte el texto a long con Long.parseLong, le vuelve a aplicar el signo si era negativo, y verifica si el resultado cabe en int; si se sale del rango, devuelve 0, y si no, lo devuelve como (int) resultado.
    
8.String to Integer (atoi)

Primero salta los espacios con un while que avanza i mientras s.charAt(i) == ' '. Luego lee el signo: si el carácter actual es '-' o '+', ajusta signo a -1 si es negativo y avanza i. Después lee los dígitos con un while que continúa mientras Character.isDigit(s.charAt(i)): convierte el carácter a dígito con - '0' y, antes de acumular, verifica si multiplicar por 10 y sumar el dígito desbordaría. Si resultado > Integer.MAX_VALUE / 10, o si resultado == Integer.MAX_VALUE / 10 y digito > 7 (porque el máximo termina en 7), devuelve directamente Integer.MAX_VALUE o Integer.MIN_VALUE según el signo. Si no hay desbordamiento, acumula con resultado = resultado * 10 + digito y avanza i. Al final devuelve resultado * signo.
    
11.Container With Most Water

Usa dos índices, izq que empieza en 0 y der que empieza en height.length - 1, y una variable maximo que empieza en 0. Mientras izq < der, calcula el área con (der - izq) * Math.min(height[izq], height[der]), que es el ancho por la altura de la línea más baja, y actualiza maximo si esa área es mayor. Luego mueve el índice que apunta a la línea más baja: si height[izq] < height[der] avanza izq++, y si no, retrocede der--. La idea es que mover la línea más alta nunca aumentaría el área, porque el ancho disminuye y la altura la sigue limitando la línea baja. Al final devuelve maximo.
    
12.Integer to Roman

Usa dos arreglos paralelos, valores con los valores en orden descendente (1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1) y simbolos con sus correspondientes romanos (M, CM, D, CD, C, XC, L, XL, X, IX, V, IV, I). Recorre ambos arreglos con i y, mientras num >= valores[i], agrega el símbolo correspondiente al StringBuilder y resta ese valor a num. Así va tomando primero los valores más grandes y descomponiendo el número. Al final devuelve el StringBuilder como string.


15.3Sum

Ordena nums con Arrays.sort, lo que permite usar dos índices y saltar duplicados fácilmente. Recorre con i hasta nums.length - 2, y si i > 0 y nums[i] es igual al anterior, lo salta con continue para no repetir tripletes que empiecen con el mismo valor. Para cada i, pone izq = i + 1 y der = nums.length - 1, y mientras izq < der calcula suma = nums[i] + nums[izq] + nums[der]. Si la suma es 0, agrega el triplete con Arrays.asList, avanza izq++ y retrocede der--, y luego salta duplicados de izq con un while que compara nums[izq] == nums[izq - 1]. Si la suma es menor que 0, avanza izq++ para aumentar la suma; si es mayor, retrocede der-- para disminuirla. Al final devuelve resultado.
    

   
16.3Sum Closest

Ordena nums con Arrays.sort e inicializa cercana con la suma de los tres primeros elementos, que sirve como referencia inicial. Recorre con i hasta nums.length - 2, y para cada i pone izq = i + 1 y der = nums.length - 1. Mientras izq < der calcula suma = nums[i] + nums[izq] + nums[der] y, si la distancia Math.abs(suma - target) es menor que la distancia de cercana al objetivo, actualiza cercana = suma. Si suma == target, devuelve inmediatamente porque es imposible mejorar. Si suma < target avanza izq++ para aumentar la suma, y si suma > target retrocede der-- para disminuirla.
