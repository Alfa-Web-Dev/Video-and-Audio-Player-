package ads_mobile_sdk;

import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class sk implements rk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileChannel f14561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f14562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f14563c;

    public sk(FileChannel r3, long r4, long r5) {
        this.f14561a = r3;
        this.f14562b = r4;
        this.f14563c = r5;
    }

    @Override // ads_mobile_sdk.rk
    public final void a(MessageDigest[] r9, long r10, int r12) {
        MappedByteBuffer r11 = this.f14561a.map(FileChannel.MapMode.READ_ONLY, this.f14562b + r10, r12);
        r11.load();
        int r13 = r9.length;
        int r3 = 0;
    L3:
        if (r3 >= r13) goto L5;
        MessageDigest r4 = r9[r3];
        r11.position(0);
        r4.update(r11);
        r3 = r3 + 1;
        goto L3
    }

    @Override // ads_mobile_sdk.rk
    public final long size() {
        return this.f14563c;
    }
}
