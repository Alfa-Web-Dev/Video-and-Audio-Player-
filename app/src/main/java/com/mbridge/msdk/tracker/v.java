package com.mbridge.msdk.tracker;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class v<T> extends com.mbridge.msdk.tracker.network.t<T> {
    private com.mbridge.msdk.tracker.network.e A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Map<String, String> f57194w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.mbridge.msdk.tracker.network.t.a f57195x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.mbridge.msdk.tracker.network.v.b<T> f57196y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private w f57197z;

    public v(String r3, int r4) {
        super(r4, r3);
    }

    public com.mbridge.msdk.tracker.network.v.b<T> C() {
        return this.f57196y;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public boolean a() {
        return false;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public Map<String, String> f() {
        HashMap r3 = new HashMap();
        r3.put("Content-Type", "application/x-www-form-urlencoded");
        r3.put("Charset", "UTF-8");
        return r3;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    protected Map<String, String> i() {
        return this.f57194w;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public com.mbridge.msdk.tracker.network.t.a l() {
        return this.f57195x;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public com.mbridge.msdk.tracker.network.x o() {
        if (y.b(this.A) == false) goto L6;
        this.A = new com.mbridge.msdk.tracker.network.e(30000, 0);
    L6:
        return this.A;
    }

    public v(String r3, int r4, int r5) {
        super(r4, r3, r5);
    }

    public void a(w r3) {
        this.f57197z = r3;
    }

    public void a(com.mbridge.msdk.tracker.network.t.a r3) {
        this.f57195x = r3;
    }

    public void a(Map<String, String> r3) {
        this.f57194w = r3;
    }

    public void a(com.mbridge.msdk.tracker.network.v.b<T> r3) {
        this.f57196y = r3;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    protected com.mbridge.msdk.tracker.network.v<T> a(com.mbridge.msdk.tracker.network.q r3) {
        return this.f57197z.a(r3);
    }

    @Override // com.mbridge.msdk.tracker.network.t
    protected void a(T r3) {
        com.mbridge.msdk.tracker.network.v.b<T> r4 = C();
        this.f57196y = r4;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }
}
