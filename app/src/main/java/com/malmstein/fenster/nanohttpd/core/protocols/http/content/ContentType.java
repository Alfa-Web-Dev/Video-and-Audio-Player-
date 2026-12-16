package com.malmstein.fenster.nanohttpd.core.protocols.http.content;

import androidx.browser.trusted.sharing.ShareTarget;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class ContentType {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f50661e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f50662f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f50663g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f50664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f50666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f50667d;

    static {
        f50661e = Pattern.compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);
        f50662f = Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
        f50663g = Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
    }

    public ContentType(String r6) {
        this.f50664a = r6;
        if (r6 == null) goto L5;
        this.f50665b = b(r6, f50661e, "", 1);
        this.f50666c = b(r6, f50662f, null, 2);
    L7:
        if (ShareTarget.ENCODING_TYPE_MULTIPART.equalsIgnoreCase(this.f50665b) == false) goto L10;
        this.f50667d = b(r6, f50663g, null, 2);
        return;
    L10:
        this.f50667d = null;
        return;
    L5:
        this.f50665b = "";
        this.f50666c = "UTF-8";
        goto L7
    }

    private String b(String r3, Pattern r4, String r5, int r6) {
        Matcher r7 = r4.matcher(r3);
        if (r7.find() == true) goto L5;
        return r5;
    L5:
        return r7.group(r6);
    }

    public String a() {
        return this.f50664a;
    }

    public String c() {
        String r3 = this.f50666c;
        if (r3 != null) goto L6;
        return "US-ASCII";
    L6:
        return r3;
    }

    public ContentType d() {
        if (this.f50666c == null) goto L5;
        return this;
    L5:
        return new ContentType(this.f50664a + "; charset=UTF-8");
    }
}
