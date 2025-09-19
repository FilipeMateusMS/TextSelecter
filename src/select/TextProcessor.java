package select;

public interface TextProcessor {
    boolean matches(String text);
    String extract(String text); // para filtros que extraem substring
}
