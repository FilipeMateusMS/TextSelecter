package select;

class NotContainsProcessor implements TextProcessor {
    private final String word;

    public NotContainsProcessor(String word) {
        this.word = word;
    }

    @Override
    public boolean matches(String text) {
        return !text.contains( word );
    }

    @Override
    public String extract(String text) {
        return text;
    }
}
