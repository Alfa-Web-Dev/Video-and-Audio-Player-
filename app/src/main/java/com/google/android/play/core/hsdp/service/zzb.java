package com.google.android.play.core.hsdp.service;

import android.os.IBinder;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzb extends HsdpPrewarmRequest.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f34420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f34421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f34422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IBinder f34423d;

    zzb() {
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest.Builder
    public final HsdpPrewarmRequest a() {
        String r3 = this.f34420a;
        if (r3 == null) goto L11;
        String r4 = this.f34421b;
        if (r4 == null) goto L11;
        Map r5 = this.f34422c;
        if (r5 == null) goto L11;
        return new zzd(r3, r4, r5, this.f34423d, null);
    L11:
        StringBuilder r6 = new StringBuilder();
        if (this.f34420a != null) goto L15;
        r6.append(" targetAppPackageName");
    L15:
        if (this.f34421b != null) goto L18;
        r6.append(" referrer");
    L18:
        if (this.f34422c != null) goto L21;
        r6.append(" extraQueryParams");
    L21:
        throw new IllegalStateException("Missing required properties:".concat(r6.toString()));
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest.Builder
    public final HsdpPrewarmRequest.Builder b(Map r3) {
        if (r3 == null) goto L6;
        this.f34422c = r3;
        return this;
    L6:
        throw new NullPointerException("Null extraQueryParams");
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest.Builder
    public final HsdpPrewarmRequest.Builder c(String r3) {
        if (r3 == null) goto L6;
        this.f34421b = r3;
        return this;
    L6:
        throw new NullPointerException("Null referrer");
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest.Builder
    public final HsdpPrewarmRequest.Builder d(String r3) {
        if (r3 == null) goto L6;
        this.f34420a = r3;
        return this;
    L6:
        throw new NullPointerException("Null targetAppPackageName");
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpPrewarmRequest.Builder
    public final HsdpPrewarmRequest.Builder e(IBinder r3) {
        this.f34423d = r3;
        return this;
    }
}
