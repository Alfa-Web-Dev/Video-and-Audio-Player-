package ads_mobile_sdk;

import com.google.android.gms.common.util.IOUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ez2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final tz2 f4188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f4189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f4190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f4191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f4192e;

    public ez2(tz2 r3, File r4, File r5, File r6) {
        this.f4188a = r3;
        this.f4189b = r4;
        this.f4190c = r6;
        this.f4191d = r5;
    }

    public final byte[] a() {
        FileInputStream r3 = null;
        if (this.f4192e == null) goto L24;
    L16:
        byte[] r4 = this.f4192e;
        if (r4 != null) goto L20;
        return null;
    L20:
        return Arrays.copyOf(r4, r4.length);
    L24:
        FileInputStream r5 = new FileInputStream(this.f4191d);     // Catch: Throwable -> L10 IOException -> L13
        byte[] r6 = ev.a(r5).i();     // Catch: Throwable -> L8 IOException -> L21
        IOUtils.closeQuietly(r5);
    L15:
        this.f4192e = r6;
        goto L16
    L8:
        th = th;
        r3 = r5;
    L11:
        IOUtils.closeQuietly(r3);
        throw th;
    L14:
        IOUtils.closeQuietly(r5);
        r6 = null;
        goto L15
    L13:
        r5 = null;
    L10:
        th = th;
        goto L11
    }
}
