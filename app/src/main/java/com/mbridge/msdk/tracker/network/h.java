package com.mbridge.msdk.tracker.network;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h<T> extends t<T> {
    protected static final String B = "h";
    private boolean A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f57036w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Map<String, String> f57037x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Map<String, String> f57038y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private x f57039z;

    static {
    }

    public h(int r3, String r4, int r5, String r6, long r7) {
        super(r3, r4, r5, r6);
        this.A = false;
        if (r7 <= 0) goto L6;
        this.f57036w = r7;
        return;
    L6:
        this.f57036w = 60000;
    }

    public void a(Map<String, String> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == false) goto L7;
        return;
    L7:
        if (this.f57037x != null) goto L14;
        this.f57037x = new HashMap();
    L14:
        this.f57037x.putAll(r4);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        q0.b(B, "addParams error: " + e.getMessage());
    }

    public void b(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (this.f57038y != null) goto L13;
        this.f57038y = new HashMap();
    L13:
        this.f57038y.put(r3, r4);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        q0.b(B, "addHeader error: " + e.getMessage());
    }

    public void d(boolean r3) {
        this.A = r3;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public Map<String, String> f() {
        if (this.f57038y != null) goto L5;
        this.f57038y = new HashMap();
    L5:
        this.f57038y.put("Charset", "UTF-8");
        return this.f57038y;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    protected Map<String, String> i() {
        if (this.f57037x != null) goto L6;
        this.f57037x = new HashMap();
    L6:
        return this.f57037x;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public x o() {
        if (this.f57039z != null) goto L6;
        this.f57039z = new e(30000, this.f57036w, 3);
    L6:
        return this.f57039z;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public boolean a() {
        if (this.A == true) goto L5;
        return false;
    L5:
        if (com.mbridge.msdk.foundation.same.d.a(p(), t()) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
