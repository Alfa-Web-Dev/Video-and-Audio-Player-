package org.jsoup.parser;

import org.jsoup.internal.Normalizer;

/* JADX INFO: loaded from: classes6.dex */
public class ParseSettings {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ParseSettings f99124c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ParseSettings f99125d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f99126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f99127b;

    static {
        f99124c = new ParseSettings(false, false);
        f99125d = new ParseSettings(true, true);
    }

    public ParseSettings(boolean r3, boolean r4) {
        this.f99126a = r3;
        this.f99127b = r4;
    }

    String a(String r3) {
        String r4 = r3.trim();
        if (this.f99126a == false) goto L5;
        return r4;
    L5:
        return Normalizer.a(r4);
    }
}
