package ads_mobile_sdk;

import android.content.Context;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class kl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j71 f8739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i71 f8740g;

    static {
        new UUID(0, 0).toString();
    }

    public kl2(Context r3, String r4, String r5, String r6) {
        this.f8739f = j71.a(r3);
        this.f8740g = i71.a(r3);
        this.f8734a = r4;
        this.f8735b = r4.concat("_3p");
        this.f8736c = r5;
        this.f8737d = r5.concat("_3p");
        this.f8738e = r6;
    }

    public final g71 a(String r6, boolean r7) {
        long r3 = System.currentTimeMillis();
        if (r3 < 0) goto L15;
        j71 r4 = this.f8739f;
        if (r7 == false) goto L7;
        String r5 = this.f8737d;
    L8:
        r4.a(Long.valueOf(r3), r5);
        j71 r8 = this.f8739f;
        if (r7 == false) goto L11;
        String r9 = this.f8735b;
    L12:
        r8.a(r6, r9);
        return new g71(r3, r6);
    L11:
        r9 = this.f8734a;
        goto L12
    L7:
        r5 = this.f8736c;
        goto L8
    L15:
        throw new IllegalStateException(this.f8738e + ": Invalid negative current timestamp. Updating PAID failed");
    }

    public final g71 a(long r9) {
        long r3 = System.currentTimeMillis();
        if (r3 < 0) goto L21;
        j71 r4 = this.f8739f;
        long r5 = r4.f7592b.getLong(this.f8736c, -1);
        if (r5 != (-1)) goto L8;
    L14:
        j71 r10 = this.f8739f;
        String r11 = r10.f7592b.getString(this.f8734a, null);
        if (r11 == null) goto L17;
        j71 r6 = this.f8739f;
        return new g71(r6.f7592b.getLong(this.f8736c, -1), r11);
    L17:
        return a(UUID.randomUUID().toString(), false);
    L8:
        if (r3 >= r5) goto L11;
        this.f8739f.a(Long.valueOf(r3), this.f8736c);
        goto L14
    L11:
        if (r3 < (r5 + r9)) goto L14;
        return a(UUID.randomUUID().toString(), false);
    L21:
        throw new IllegalStateException(this.f8738e + ": Invalid negative current timestamp. Updating PAID failed");
    }
}
