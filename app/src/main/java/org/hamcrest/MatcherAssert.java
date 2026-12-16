package org.hamcrest;

/* JADX INFO: loaded from: classes7.dex */
public class MatcherAssert {
    public static void a(String r3, Object r4, Matcher r5) {
        if (r5.c(r4) == false) goto L5;
        return;
    L5:
        StringDescription r6 = new StringDescription();
        r6.b(r3).b("\nExpected: ").d(r5).b("\n     but: ");
        r5.b(r4, r6);
        throw new AssertionError(r6.toString());
    }
}
