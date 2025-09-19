package select;

class BetweenProcessor implements TextProcessor
{
    private final String start, end;

    public BetweenProcessor(String start, String end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public boolean matches(String text) {
        int s = text.indexOf(start);
        if (s == -1) return false;
        int e = text.indexOf(end, s + start.length());
        return e != -1;
    }

    @Override
    public String extract(String text) {
        int s = text.indexOf(start);
        int e = text.indexOf(end, s + start.length());
        if (s == -1 || e == -1) return null;
        return text.substring(s + start.length(), e);
    }
}
