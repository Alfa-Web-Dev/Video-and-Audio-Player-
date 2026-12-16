package com.mbridge.msdk.mbsignalcommon.mapping;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Throwable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f54933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54934b;

    public a(String r3) {
        super(r3);
    }

    public void a(Class<?> r3) {
        this.f54933a = r3;
    }

    @Override // java.lang.Throwable
    public String toString() {
        if (getCause() == null) goto L7;
        return getClass().getName() + ": " + getCause();
    L7:
        return super.toString();
    }

    public a(Exception r3) {
        super(r3);
    }

    public void a(String r3) {
        this.f54934b = r3;
    }
}
