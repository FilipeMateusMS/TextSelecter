Com o SelectText, você pode escrever consultas em estilo declarativo (where, and, or, between, limit) para manipular e extrair partes específicas de String.
O objetivo é facilitar seleções em textos sem precisar usar regex direto ou lógica manual com if e contains, deixando o código mais legível e encadeado.

🚀 Recursos principais
from(text) → inicializa a consulta.
splitByRegex(regex) → separa o texto em partes usando regex.
contains(substring) / notContains(substring) → filtros de presença ou ausência.
between(start, end) → extrai o que está entre delimitadores.
limit(n) → restringe a quantidade de resultados.
Encadeamento com and, or, not.
Validação de regex inválida.
Erro amigável se execute() for chamado sem nenhuma operação aplicada.

1. Split simples por vírgula
```
List<String> nomes = SelectText.from("Maria,João,Ana,Pedro")
        .splitByRegex(",")
        .execute();
// [Maria, João, Ana, Pedro]
```
2. Filtrando quem contém "a"
```
List<String> nomesComA = SelectText.from("Maria,João,Ana,Pedro")
        .splitByRegex(",")
        .contains("a")
        .execute();
// [Maria, Ana]
```
3. Excluindo quem contém "o"
```
List<String> semO = SelectText.from("Maria,João,Ana,Pedro")
        .splitByRegex(",")
        .notContains("o")
        .execute();
// [Maria, Ana]
```
4. Usando between
```
List<String> palavrasEntre = SelectText.from("<<um>> <<dois>> <<três>>")
        .splitByRegex(" ")
        .between("<<", ">>")
        .execute();
// [um, dois, três]
```
5. Encadeando filtros
```
List<String> encadeado = SelectText.from("maçã|banana|laranja|uva|abacaxi")
        .splitByRegex("\\|")
        .contains("a")
        .notContains("u")
        .execute();
// [maçã, banana, laranja, abacaxi]
```
6. Separando frases e filtrando
```
List<String> frases = SelectText.from("Hoje está sol. Amanhã pode chover. Ontem fez frio.")
        .splitByRegex("\\.")
        .contains("hoje")
        .execute();
// [Hoje está sol,  Amanhã pode chover]
```
