package select;

class LikeProcessor implements TextProcessor
{
    private final String pattern;

    public LikeProcessor(String pattern) {
        this.pattern = pattern;
    }

    @Override
    public boolean matches(String text) {
        boolean sw = pattern.startsWith("%");
        boolean ew = pattern.endsWith("%");
        String clean = pattern.replace("%", "");
        if (sw && ew) return text.contains(clean);
        if (sw) return text.endsWith(clean);
        if (ew) return text.startsWith(clean);
        return text.equals(clean);
    }

    @Override
    public String extract(String text) {
        return text;
    }
}
