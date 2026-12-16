package org.junit.experimental.theories.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class ParameterizedAssertionError extends AssertionError {
    private static final long serialVersionUID = 1;

    public ParameterizedAssertionError(Throwable r3, String r4, Object... r5) {
        super(String.format("%s(%s)", new Object[]{r4, b(", ", r5)}));
        initCause(r3);
    }

    public static String a(String r3, Collection r4) {
        StringBuilder r5 = new StringBuilder();
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        r5.append(c(r6.next()));
        if (r6.hasNext() == false) goto L4;
        r5.append(r3);
        goto L4
    L9:
        return r5.toString();
    }

    public static String b(String r3, Object... r4) {
        return a(r3, Arrays.asList(r4));
    }

    private static String c(Object r3) {
        return String.valueOf(r3);
    L4:
        return "[toString failed]";
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof ParameterizedAssertionError) == true) goto L5;
        return false;
    L5:
        if (toString().equals(r3.toString()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return toString().hashCode();
    }
}
