package ads_mobile_sdk;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final km2 f231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ba f238h;

    public aa(km2 r3, WebView r4, String r5, String r6, ba r7) {
        this.f233c = new ArrayList();
        this.f234d = new HashMap();
        this.f231a = r3;
        this.f232b = r4;
        this.f235e = null;
        this.f238h = r7;
        this.f237g = r5;
        this.f236f = r6;
    }

    public static aa a(km2 r6, WebView r7, String r8, String r9) {
        if (r6 == null) goto L15;
        if (r7 == null) goto L13;
        if (r9 == null) goto L11;
        if (r9.length() <= 256) goto L11;
        throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
    L11:
        return new aa(r6, r7, r8, r9, ba.f1029b);
    L13:
        throw new IllegalArgumentException("WebView is null");
    L15:
        throw new IllegalArgumentException("Partner is null");
    }

    public static aa b(km2 r6, WebView r7, String r8, String r9) {
        if (r6 == null) goto L15;
        if (r7 == null) goto L13;
        if (r9 == null) goto L11;
        if (r9.length() <= 256) goto L11;
        throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
    L11:
        return new aa(r6, r7, r8, r9, ba.f1030c);
    L13:
        throw new IllegalArgumentException("WebView is null");
    L15:
        throw new IllegalArgumentException("Partner is null");
    }

    public final String c() {
        return this.f235e;
    }

    public final WebView d() {
        return this.f232b;
    }

    public final ba a() {
        return this.f238h;
    }

    public final Map b() {
        return Collections.unmodifiableMap(this.f234d);
    }
}
