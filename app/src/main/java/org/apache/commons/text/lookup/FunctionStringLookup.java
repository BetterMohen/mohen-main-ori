package org.apache.commons.text.lookup;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
final class FunctionStringLookup<V> extends AbstractStringLookup {
    private final Function<String, V> function;

    /* JADX INFO: renamed from: on */
    static <R> FunctionStringLookup<R> m178on(Function<String, R> function) {
        return new FunctionStringLookup<>(function);
    }

    /* JADX INFO: renamed from: on */
    static <V> FunctionStringLookup<V> m177on(final Map<String, V> map) {
        map.getClass();
        return m178on(new Function() { // from class: org.apache.commons.text.lookup.FunctionStringLookup$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return map.get((String) obj);
            }
        });
    }

    private FunctionStringLookup(Function<String, V> function) {
        this.function = function;
    }

    @Override // org.apache.commons.text.lookup.StringLookup
    public String lookup(String str) {
        Function<String, V> function = this.function;
        if (function == null) {
            return null;
        }
        try {
            return Objects.toString(function.apply(str), null);
        } catch (IllegalArgumentException | NullPointerException | SecurityException unused) {
            return null;
        }
    }

    public String toString() {
        return super.toString() + " [function=" + this.function + LatexConstant.Bracket_Right;
    }
}
