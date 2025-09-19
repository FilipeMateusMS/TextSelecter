import select.SelectText;

import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        // Separando nomes por vírgula
        List<String> nomes = SelectText.from("Maria,João,Ana,Pedro")
                .splitByRegex(",")
                .execute();
        System.out.println("Nomes: " + nomes);
        // [Maria, João, Ana, Pedro]

        // Filtrando quem contém "a"
        List<String> nomesComA = SelectText.from("Maria,João,Ana,Pedro")
                .splitByRegex(",")
                .contains("a")
                .execute();
        System.out.println("Contém 'a': " + nomesComA);
        // [Maria, Ana]

        // Excluindo quem contém "o"
        List<String> semO = SelectText.from("Maria,João,Ana,Pedro")
                .splitByRegex(",")
                .notContains("o")
                .execute();
        System.out.println("Não contém 'o': " + semO);
        // [Maria, Ana]

        // Usando between
        List<String> palavrasEntre = SelectText.from("<<um>> <<dois>> <<três>>")
                .splitByRegex(" ")
                .between("<<", ">>")
                .execute();
        System.out.println("Entre << e >>: " + palavrasEntre);
        // [um, dois, três]

        // Encadeando filtros (andContains, andNotContains)
        List<String> encadeado = SelectText.from("maçã|banana|laranja|uva|abacaxi")
                .splitByRegex("\\|")
                .contains("a")          // contém "a"
                .notContains("u")       // mas não contém "u"
                .execute();
        System.out.println("Encadeado contém 'a' mas não 'u': " + encadeado);
        // [maçã, banana, laranja, abacaxi]

        // Validando regex inválida
        try {
            List<String> erro = SelectText.from("A|B|C")
                    .splitByRegex("[A-") // regex quebrada
                    .execute();
        } catch (Exception e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // Testando sem operações (vai dar erro)
        try {
            List<String> semOp = SelectText.from("Teste").execute();
        } catch (Exception e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // Separando frases e filtrando
        List<String> frases = SelectText.from("Hoje está sol. Amanhã pode chover. Ontem fez frio.")
                .splitByRegex("\\.")
                .contains("hoje")
                .execute();
        System.out.println("Frases contendo 'hoje': " + frases);
        // [Hoje está sol,  Amanhã pode chover]

        // Separando CSV simples
        List<String> csv = SelectText.from("id;nome;idade;cidade")
                .splitByRegex(";")
                .execute();
        System.out.println("CSV header: " + csv);
        // [id, nome, idade, cidade]

        // Texto com várias quebras de linha
        String multiline = "linha1\nlinha2\nlinha3\nlinha4";
        List<String> linhas = SelectText.from(multiline)
                .splitByRegex("\\n")
                .notContains("3")
                .execute();
        System.out.println("Linhas sem '3': " + linhas);
        // [linha1, linha2, linha4]
    }
}