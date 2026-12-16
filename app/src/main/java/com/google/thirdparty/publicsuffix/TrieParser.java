package com.google.thirdparty.publicsuffix;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Queues;
import java.util.Deque;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
final class TrieParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Joiner f45471a = null;

    static {
        f45471a = Joiner.g("");
    }

    private static int a(Deque r8, CharSequence r9, int r10, ImmutableMap.Builder r11) {
        int r3 = r9.length();
        char r4 = 0;
        int r5 = r10;
    L4:
        if (r5 >= r3) goto L13;
        r4 = r9.charAt(r5);
        if (r4 == '&') goto L13;
        if (r4 == '?') goto L13;
        if (r4 == '!') goto L13;
        if (r4 == ':') goto L13;
        if (r4 == ',') goto L13;
        r5 = r5 + 1;
    L13:
        r8.push(d(r9.subSequence(r10, r5)));
        if (r4 == '!') goto L18;
        if (r4 == '?') goto L18;
        if (r4 == ':') goto L18;
        if (r4 == ',') goto L18;
    L21:
        int r6 = r5 + 1;
        if (r4 == '?') goto L30;
        if (r4 == ',') goto L30;
    L24:
        if (r6 >= r3) goto L30;
        r6 = r6 + a(r8, r9, r6, r11);
        if (r9.charAt(r6) == '?') goto L29;
        if (r9.charAt(r6) != ',') goto L24;
    L29:
        r6 = r6 + 1;
    L30:
        r8.pop();
        return r6 - r10;
    L18:
        String r7 = f45471a.join(r8);
        if (r7.length() <= 0) goto L21;
        r11.g(r7, PublicSuffixType.f(r4));
        goto L21
    }

    static ImmutableMap b(String r4) {
        ImmutableMap.Builder r3 = ImmutableMap.d();
        int r5 = r4.length();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L6;
        r6 = r6 + a(Queues.a(), r4, r6, r3);
        goto L3
    L6:
        return r3.d();
    }

    static ImmutableMap c(CharSequence... r3) {
        return b(f45471a.join(r3));
    }

    private static CharSequence d(CharSequence r3) {
        return new StringBuilder(r3).reverse();
    }
}
