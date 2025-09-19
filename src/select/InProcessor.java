package select;

class InProcessor implements TextProcessor {
    private final String[] options;

    public InProcessor(String... options) {
        this.options = options;
    }

    @Override
    public boolean matches(String text) {
        for (String opt : options)
            if (text.contains( opt ) ) return true;
        return false;
    }

    @Override
    public String extract(String text) {
        return text;
    }
}
