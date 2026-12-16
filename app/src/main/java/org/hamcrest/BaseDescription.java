package org.hamcrest;

import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Iterator;
import org.hamcrest.internal.ArrayIterator;
import org.hamcrest.internal.SelfDescribingValueIterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseDescription implements Description {
    public BaseDescription() {
    }

    private Description g(String r3, String r4, String r5, Iterator r6) {
        f(r3);
        boolean r7 = false;
    L4:
        if (r6.hasNext() == false) goto L8;
        if (r7 == false) goto L7;
        f(r4);
    L7:
        d((SelfDescribing) r6.next());
        r7 = true;
        goto L4
    L8:
        f(r5);
        return this;
    }

    private Description h(String r3, String r4, String r5, Iterator r6) {
        return g(r3, r4, r5, new SelfDescribingValueIterator(r6));
    }

    private String i(Object r3) {
        return String.valueOf(r3);
    L5:
        return r3.getClass().getName() + "@" + Integer.toHexString(r3.hashCode());
    }

    private void j(char r3) {
        if (r3 != '\t') goto L5;
        f("\\t");
        return;
    L5:
        if (r3 != '\n') goto L7;
        f("\\n");
        return;
    L7:
        if (r3 != '\r') goto L9;
        f("\\r");
        return;
    L9:
        if (r3 == '\"') goto L12;
        e(r3);
        return;
    L12:
        f("\\\"");
    }

    private void k(String r4) {
        e(TokenParser.DQUOTE);
        int r3 = 0;
    L4:
        if (r3 >= r4.length()) goto L6;
        j(r4.charAt(r3));
        r3 = r3 + 1;
        goto L4
    L6:
        e(TokenParser.DQUOTE);
    }

    @Override // org.hamcrest.Description
    public Description a(String r3, String r4, String r5, Iterable r6) {
        return g(r3, r4, r5, r6.iterator());
    }

    @Override // org.hamcrest.Description
    public Description b(String r3) {
        f(r3);
        return this;
    }

    @Override // org.hamcrest.Description
    public Description c(Object r4) {
        if (r4 != null) goto L6;
        f("null");
        return this;
    L6:
        if ((r4 instanceof String) == false) goto L10;
        k((String) r4);
        return this;
    L10:
        if ((r4 instanceof Character) == false) goto L14;
        e(TokenParser.DQUOTE);
        j(((Character) r4).charValue());
        e(TokenParser.DQUOTE);
        return this;
    L14:
        if ((r4 instanceof Short) == false) goto L18;
        e('<');
        f(i(r4));
        f("s>");
        return this;
    L18:
        if ((r4 instanceof Long) == false) goto L22;
        e('<');
        f(i(r4));
        f("L>");
        return this;
    L22:
        if ((r4 instanceof Float) == false) goto L26;
        e('<');
        f(i(r4));
        f("F>");
        return this;
    L26:
        if (r4.getClass().isArray() == false) goto L29;
        h("[", ", ", "]", new ArrayIterator(r4));
        return this;
    L29:
        e('<');
        f(i(r4));
        e('>');
        return this;
    }

    @Override // org.hamcrest.Description
    public Description d(SelfDescribing r3) {
        r3.a(this);
        return this;
    }

    protected abstract void e(char r3);

    protected void f(String r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.length()) goto L6;
        e(r3.charAt(r4));
        r4 = r4 + 1;
        goto L4
    }
}
