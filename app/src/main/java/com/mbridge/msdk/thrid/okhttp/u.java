package com.mbridge.msdk.thrid.okhttp;

import cz.msebera.android.httpclient.message.TokenParser;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f56784e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f56785f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f56787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f56788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final String f56789d;

    static {
        f56784e = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
        f56785f = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    }

    private u(String r3, String r4, String r5, @Nullable String r6) {
        this.f56786a = r3;
        this.f56787b = r4;
        this.f56788c = r5;
        this.f56789d = r6;
    }

    public static u a(String r11) {
        Matcher r3 = f56784e.matcher(r11);
        if (r3.lookingAt() == false) goto L37;
        String r4 = r3.group(1);
        Locale r5 = Locale.US;
        String r6 = r4.toLowerCase(r5);
        String r7 = r3.group(2).toLowerCase(r5);
        Matcher r8 = f56785f.matcher(r11);
        int r9 = r3.end();
        String r10 = null;
    L6:
        if (r9 >= r11.length()) goto L35;
        r8.region(r9, r11.length());
        if (r8.lookingAt() == false) goto L33;
        String r12 = r8.group(1);
        if (r12 == null) goto L31;
        if (r12.equalsIgnoreCase("charset") == false) goto L31;
        String r13 = r8.group(2);
        if (r13 != null) goto L17;
        r13 = r8.group(3);
    L24:
        if (r10 != null) goto L26;
    L30:
        r10 = r13;
        goto L31
    L26:
        if (r13.equalsIgnoreCase(r10) == true) goto L30;
        throw new IllegalArgumentException("Multiple charsets defined: \"" + r10 + "\" and: \"" + r13 + "\" for: \"" + r11 + TokenParser.DQUOTE);
    L17:
        if (r13.startsWith("'") == false) goto L24;
        if (r13.endsWith("'") == false) goto L24;
        if (r13.length() <= 2) goto L24;
        r13 = r13.substring(1, r13.length() - 1);
    L31:
        r9 = r8.end();
        goto L6
    L33:
        throw new IllegalArgumentException("Parameter is not formatted correctly: \"" + r11.substring(r9) + "\" for: \"" + r11 + TokenParser.DQUOTE);
    L35:
        return new u(r11, r6, r7, r10);
    L37:
        throw new IllegalArgumentException("No subtype found for: \"" + r11 + TokenParser.DQUOTE);
    }

    @Nullable
    public static u b(String r3) {
        return a(r3);
    L4:
        return null;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof u) == true) goto L5;
        return false;
    L5:
        if (((u) r3).f56786a.equals(this.f56786a) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return this.f56786a.hashCode();
    }

    public String toString() {
        return this.f56786a;
    }

    @Nullable
    public Charset a(@Nullable Charset r3) {
        String r4 = this.f56789d;     // Catch: IllegalArgumentException -> L6
        if (r4 == null) goto L9;
        return Charset.forName(r4);
    L9:
        return r3;
    L10:
        return r3;
    }
}
