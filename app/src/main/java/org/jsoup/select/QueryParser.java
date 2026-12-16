package org.jsoup.select;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class QueryParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f99252a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f99253b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f99254c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f99255d = null;

    static {
        f99252a = new String[]{",", ">", "+", "~", " "};
        f99253b = new String[]{"=", "!=", "^=", "$=", "*=", "~="};
        f99254c = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
        f99255d = Pattern.compile("([+-])?(\\d+)");
    }
}
