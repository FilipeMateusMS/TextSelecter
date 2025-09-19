package select;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class SelectText
{
    private List<String> candidates = null;
    private List<FilterWrapper> filters = null;
    private int limit = -1;
    private boolean isCalledSplit = false;

    private void validateCallFrom() throws IllegalStateException
    {
        if( candidates == null || filters == null )
            throw new IllegalStateException( "Deve chamar o método from antes de contruir a query" );
    }

    // Factory
    public static SelectText from(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Texto não pode ser null");
        }
        if (text.isEmpty()) {
            throw new IllegalArgumentException("Texto não pode ser vazio");
        }
        SelectText st = new SelectText();
        st.candidates = new ArrayList<>();
        st.candidates.add(text);
        st.filters = new ArrayList<>();
        return st;
    }

    public SelectText splitByRegex(String regex) {
        validateCallFrom();

        if (regex == null || regex.isEmpty()) {
            throw new IllegalArgumentException("Regex inválida para splitByRegex");
        }
        try {
            Pattern.compile(regex);
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException("Regex inválida: " + e.getDescription(), e);
        }

        List<String> split = new ArrayList<>();
        for (String s : candidates) {
            String[] parts = s.split(regex);
            for (String part : parts) {
                if (!part.isEmpty()) {
                    split.add(part);
                }
            }
        }
        candidates = split;
        isCalledSplit = true;
        return this;
    }

    public SelectText contains(String word) {
        validateCallFrom();
        filters.add(new FilterWrapper(new ContainsProcessor(word), LogicOp.NONE));
        return this;
    }
    public SelectText notContains(String word) {
        validateCallFrom();
        filters.add(new FilterWrapper(new NotContainsProcessor(word), LogicOp.NONE));
        return this;
    }
    public SelectText andContains(String word) {
        validateCallFrom();
        filters.add(new FilterWrapper(new ContainsProcessor(word), LogicOp.AND));
        return this;
    }
    public SelectText orContains(String word) {
        validateCallFrom();
        filters.add(new FilterWrapper(new ContainsProcessor(word), LogicOp.OR));
        return this;
    }
    public SelectText andNotContains(String word) {
        validateCallFrom();
        filters.add(new FilterWrapper(new NotContainsProcessor(word), LogicOp.AND));
        return this;
    }
    public SelectText orNotContains(String word) {
        validateCallFrom();
        filters.add(new FilterWrapper(new NotContainsProcessor(word), LogicOp.OR));
        return this;
    }

    public SelectText between(String start, String end) {
        validateCallFrom();
        filters.add(new FilterWrapper(new BetweenProcessor(start, end), LogicOp.NONE));
        return this;
    }
    public SelectText andBetween(String start, String end) {
        validateCallFrom();
        filters.add(new FilterWrapper(new BetweenProcessor(start, end), LogicOp.AND));
        return this;
    }
    public SelectText orBetween(String start, String end) {
        validateCallFrom();
        filters.add(new FilterWrapper(new BetweenProcessor(start, end), LogicOp.OR));
        return this;
    }

    public SelectText like(String pattern) {
        validateCallFrom();
        filters.add(new FilterWrapper(new LikeProcessor(pattern), LogicOp.NONE));
        return this;
    }
    public SelectText andLike(String pattern) {
        validateCallFrom();
        filters.add(new FilterWrapper(new LikeProcessor(pattern), LogicOp.AND));
        return this;
    }
    public SelectText orLike(String pattern) {
        validateCallFrom();
        filters.add(new FilterWrapper(new LikeProcessor(pattern), LogicOp.OR));
        return this;
    }

    public SelectText in(String... options) {
        validateCallFrom();
        filters.add(new FilterWrapper(new InProcessor(options), LogicOp.NONE));
        return this;
    }
    public SelectText andIn(String... options) {
        validateCallFrom();
        filters.add(new FilterWrapper(new InProcessor(options), LogicOp.AND));
        return this;
    }
    public SelectText orIn(String... options) {
        validateCallFrom();
        filters.add(new FilterWrapper(new InProcessor(options), LogicOp.OR));
        return this;
    }

    public SelectText limit(int n) {
        validateCallFrom();
        this.limit = n;
        return this;
    }
    public List<String> execute() {
        validateCallFrom();
        if( !isCalledSplit && filters.isEmpty() )
            throw new IllegalStateException( "Nenhuma operação foi aplicada antes de execute()." );

        List<String> results = new ArrayList<>(candidates);
        for (FilterWrapper f : filters)
        {
            List<String> next = new ArrayList<>();
            for (String s : results)
            {
                boolean match = f.processor.matches(s);
                if (f.logic == LogicOp.NOT) match = !match;

                if (f.logic == LogicOp.OR )
                {
                    if (match || next.contains(s)) next.add(s);
                }
                else // NONE ou AND
                {
                    if (match) next.add(f.processor.extract(s));
                }
            }
            results = next;
        }
        if (limit > 0 && results.size() > limit)
            return results.subList(0, limit);

        return results;
    }
}
