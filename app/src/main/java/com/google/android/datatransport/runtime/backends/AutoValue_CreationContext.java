package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Clock;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_CreationContext extends CreationContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f33134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Clock f33135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Clock f33136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f33137d;

    AutoValue_CreationContext(Context r3, Clock r4, Clock r5, String r6) {
        if (r3 == null) goto L19;
        this.f33134a = r3;
        if (r4 == null) goto L17;
        this.f33135b = r4;
        if (r5 == null) goto L15;
        this.f33136c = r5;
        if (r6 == null) goto L13;
        this.f33137d = r6;
        return;
    L13:
        throw new NullPointerException("Null backendName");
    L15:
        throw new NullPointerException("Null monotonicClock");
    L17:
        throw new NullPointerException("Null wallClock");
    L19:
        throw new NullPointerException("Null applicationContext");
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    public Context b() {
        return this.f33134a;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    public String c() {
        return this.f33137d;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    public Clock d() {
        return this.f33136c;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    public Clock e() {
        return this.f33135b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreationContext) == false) goto L16;
        CreationContext r6 = (CreationContext) r5;
        if (this.f33134a.equals(r6.b()) == false) goto L16;
        if (this.f33135b.equals(r6.e()) == false) goto L16;
        if (this.f33136c.equals(r6.d()) == false) goto L16;
        if (this.f33137d.equals(r6.c()) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public int hashCode() {
        return ((((((this.f33134a.hashCode() ^ 1000003) * 1000003) ^ this.f33135b.hashCode()) * 1000003) ^ this.f33136c.hashCode()) * 1000003) ^ this.f33137d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f33134a + ", wallClock=" + this.f33135b + ", monotonicClock=" + this.f33136c + ", backendName=" + this.f33137d + "}";
    }
}
