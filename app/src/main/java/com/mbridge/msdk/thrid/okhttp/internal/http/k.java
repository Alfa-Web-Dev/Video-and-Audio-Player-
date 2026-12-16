package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.mbridge.msdk.thrid.okhttp.w;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f56469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56471c;

    public k(w r3, int r4, String r5) {
        this.f56469a = r3;
        this.f56470b = r4;
        this.f56471c = r5;
    }

    public static k a(String r8) throws IOException {
        if (r8.startsWith("HTTP/1.") == false) goto L19;
        int r4 = 9;
        if (r8.length() < 9) goto L17;
        if (r8.charAt(8) != ' ') goto L17;
        int r3 = r8.charAt(7) - '0';
        if (r3 != 0) goto L12;
        w r5 = w.f56842b;
    L21:
        int r6 = r4 + 3;
        if (r8.length() < r6) goto L37;
        int r7 = Integer.parseInt(r8.substring(r4, r6));     // Catch: NumberFormatException -> L34
        if (r8.length() > r6) goto L27;
        String r9 = "";
    L33:
        return new k(r5, r7, r9);
    L27:
        if (r8.charAt(r6) != ' ') goto L30;
        r9 = r8.substring(r4 + 4);
        goto L33
    L30:
        throw new ProtocolException("Unexpected status line: " + r8);
    L35:
        throw new ProtocolException("Unexpected status line: " + r8);
    L37:
        throw new ProtocolException("Unexpected status line: " + r8);
    L12:
        if (r3 != 1) goto L15;
        r5 = w.f56843c;
        goto L21
    L15:
        throw new ProtocolException("Unexpected status line: " + r8);
    L17:
        throw new ProtocolException("Unexpected status line: " + r8);
    L19:
        if (r8.startsWith("ICY ") == false) goto L39;
        r5 = w.f56842b;
        r4 = 4;
        goto L21
    L39:
        throw new ProtocolException("Unexpected status line: " + r8);
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        if (this.f56469a != w.f56842b) goto L5;
        String r4 = "HTTP/1.0";
    L6:
        r3.append(r4);
        r3.append(TokenParser.SP);
        r3.append(this.f56470b);
        if (this.f56471c == null) goto L10;
        r3.append(TokenParser.SP);
        r3.append(this.f56471c);
    L10:
        return r3.toString();
    L5:
        r4 = "HTTP/1.1";
        goto L6
    }
}
