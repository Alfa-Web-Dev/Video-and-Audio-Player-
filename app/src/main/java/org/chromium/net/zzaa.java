package org.chromium.net;

import android.net.ProxyInfo;
import android.net.Uri;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
final class zzaa {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final zzaa f98641e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f98642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f98643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f98644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f98645d;

    static {
        f98641e = new zzaa("", 0, "", new String[0]);
    }

    public zzaa(String r3, int r4, String r5, String[] r6) {
        this.f98642a = r3;
        this.f98643b = r4;
        this.f98644c = r5;
        this.f98645d = r6;
    }

    static /* bridge */ /* synthetic */ zzaa a(ProxyInfo r6) {
        String r3 = null;
        if (r6 != null) goto L5;
        return null;
    L5:
        String r4 = r6.getHost();
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        Uri r5 = r6.getPacFileUrl();
        int r7 = r6.getPort();
        if (Uri.EMPTY.equals(r5) == true) goto L13;
        r3 = r5.toString();
    L13:
        return new zzaa(r4, r7, r3, r6.getExclusionList());
    }

    public final String toString() {
        String r3 = this.f98642a;
        if (r3.equals("localhost") == false) goto L5;
    L7:
        Locale r4 = Locale.US;
        Integer r5 = Integer.valueOf(this.f98643b);
        if (this.f98644c != null) goto L10;
        String r6 = "null";
    L12:
        return String.format(r4, "ProxyConfig [mHost=\"%s\", mPort=%d, mPacUrl=%s]", new Object[]{r3, r5, r6});
    L10:
        r6 = "\"<redacted>\"";
        goto L12
    L5:
        if (r3.isEmpty() == true) goto L7;
        r3 = "<redacted>";
        goto L7
    }
}
