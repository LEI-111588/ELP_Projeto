# ELP_Projeto

ELP_Projeto é uma template engine desenvolvida em Kotlin utilizando ANTLR.

O projeto permite gerar ficheiros de texto dinamicamente (como HTML) através de templates e dados em JSON.

---

# Funcionalidades

- Substituição de variáveis
- Condicionais
- Variáveis e atribuição
- Expressões aritméticas e booleanas
- Iteração sobre arrays JSON
- Suporte para templates HTML/texto
- Execução pela consola

---

# Tecnologias Utilizadas

- Kotlin
- ANTLR4
- Gradle

---

# Execução do Projeto

## Requisitos

- Java 17 ou superior
- Gradle

---

## Executar pela consola

```bash
.\gradlew run --args="template.html input.json output.html"
```

Argumentos:

| Argumento | Descrição |
|---|---|
| template.html | ficheiro template |
| input.json | ficheiro JSON de input |
| output.html | ficheiro gerado |

---

# Exemplo de Utilização

## Template

```html
<!DOCTYPE html>
<html>

<head>
    <title>{ show page.title }</title>
</head>

<body>

<h1>{ show page.heading }</h1>

<p>
    Welcome, { show user.name }!
</p>

{ when user.vip == true }

<h2>VIP Client</h2>

{ otherwise }

<h2>Regular Client</h2>

{ end }

<ul>

{ foreach product in products }

<li>
    { show product.name }
    - { show product.price } €
</li>

{ end }

</ul>

</body>
</html>
```

---

## Input JSON

```json
{
  "page": {
    "title": "Client Page",
    "heading": "Product List"
  },

  "user": {
    "name": "Marcos",
    "vip": true
  },

  "products": [
    {
      "name": "Laptop",
      "price": 900
    },

    {
      "name": "Mouse",
      "price": 25
    }
  ]
}
```

---

## Output Gerado

```html
<!DOCTYPE html>
<html>

<head>
    <title>Client Page</title>
</head>

<body>

<h1>Product List</h1>

<p>
    Welcome, Marcos!
</p>

<h2>VIP Client</h2>

<ul>

<li>
    Laptop - 900 €
</li>

<li>
    Mouse - 25 €
</li>

</ul>

</body>
</html>
```

---

# Sintaxe da Linguagem

## Mostrar valores

```txt
{ show user.name }
```

---

## Guardar variáveis

```txt
{ save total = price * quantity }
```

---

## Condicionais

```txt
{ when user.vip == true }

VIP User

{ otherwise }

Regular User

{ end }
```

---

## Ciclos foreach

```txt
{ foreach product in products }

{ show product.name }

{ end }
```

---

# Expressões

Operadores suportados:

```txt
+  -  *  /
>  <  >=  <=
== !=
```

Exemplo:

```txt
{ show price * quantity }
```

---

# Estrutura do Projeto

```txt
src/
├── Main.kt
├── Grammar.g4
├── TemplateParser.kt
├── Interpreter.kt
├── JsonParser.kt
├── Instruction.kt
└── Expression.kt
```

