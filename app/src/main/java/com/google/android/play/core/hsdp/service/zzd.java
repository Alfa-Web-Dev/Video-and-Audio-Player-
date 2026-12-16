package com.google.android.play.core.hsdp.service;

import android.os.IBinder;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzd extends HsdpPrewarmRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f34510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final IBinder f34511d;

    /* synthetic */ zzd(String r3, String r4, Map r5, IBinder r6, zzc r7) {
        this.f34508a = r3;
        this.f34509b = r4;
        this.f34510c = r5;
        this.f34511d = r6;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest
    public final Map b() {
        return this.f34510c;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest
    public final String c() {
        return this.f34509b;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest
    public final String d() {
        return this.f34508a;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest
    public final IBinder e() {
        return this.f34511d;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HsdpPrewarmRequest) == false) goto L22;
        HsdpPrewarmRequest r6 = (HsdpPrewarmRequest) r5;
        if (this.f34508a.equals(r6.d()) == false) goto L22;
        if (this.f34509b.equals(r6.c()) == false) goto L22;
        if (this.f34510c.equals(r6.b()) == false) goto L22;
        IBinder r3 = this.f34511d;
        if (r3 != null) goto L19;
        if (r6.e() != null) goto L22;
    L21:
        return true;
    L19:
        if (r3.equals(r6.e()) == true) goto L21;
    L22:
        return false;
    }

    public final int hashCode() {
        int r3 = this.f34508a.hashCode() ^ 1000003;
        int r4 = (r3 * 1000003) ^ this.f34509b.hashCode();
        int r5 = (r4 * 1000003) ^ this.f34510c.hashCode();
        IBinder r6 = this.f34511d;
        if (r6 != null) goto L5;
        int r7 = 0;
    L7:
        return (r5 * 1000003) ^ r7;
    L5:
        r7 = r6.hashCode();
        goto L7
    }

    public final String toString() {
        IBinder r3 = this.f34511d;
        return "HsdpPrewarmRequest{targetAppPackageName=" + this.f34508a + ", referrer=" + this.f34509b + ", extraQueryParams=" + this.f34510c.toString() + ", windowToken=" + String.valueOf(r3) + '}';
    }
}
