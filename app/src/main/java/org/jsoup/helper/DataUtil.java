package org.jsoup.helper;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class DataUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f98977a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f98978b = null;

    private static class BomCharset {
    }

    static {
        f98977a = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");
        f98978b = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    }
}
