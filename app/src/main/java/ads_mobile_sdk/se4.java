package ads_mobile_sdk;

import com.vungle.ads.internal.protos.Sdk;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class se4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final se4 f14436b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final re4 f14437c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f14438a;

    static {
        f14436b = new se4(new byte[0]);
        f14437c = new re4();
    }

    public se4(byte[] r3) {
        this.f14438a = r3;
    }

    public final byte[] a() {
        byte[] r3 = this.f14438a;
        int r4 = r3.length;
        if (r4 != 0) goto L7;
        return new byte[0];
    L7:
        return a(r3, 0, r4);
    }

    public final boolean equals(Object r3) {
        if ((r3 instanceof se4) == true) goto L5;
        return false;
    L5:
        return Arrays.equals(this.f14438a, ((se4) r3).f14438a);
    }

    public final int hashCode() {
        return Integer.hashCode(Arrays.hashCode(this.f14438a));
    }

    public final String toString() {
        int r3 = g50.a(((~406011017) & 1269108777) | 73167649, (406011017 & 2074166284) | 872470295, -1892503958, 524305153) ^ (1615935710 % 639806732);
        String r4 = Arrays.toString(this.f14438a);
        StringBuilder r5 = new StringBuilder(String.valueOf(r4).length() + r3);
        r5.append(pe4.a("CVC1qiQNJHikW0iU1TIPZA=="));
        r5.append(r4);
        r5.append((char) Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        return r5.toString();
    }

    public final byte a(int r6) {
        int r3 = g50.a(((~379366797) & 35537450) | 1403037983, (379366797 & (-2078358875)) | (-1757307747), -386763960, 522971726) ^ (1554725062 % 997276125);
        byte[] r4 = this.f14438a;
        int r5 = r4.length;
        if (((r5 - (r6 + 1)) | r6) >= 0) goto L10;
        if (r6 >= 0) goto L7;
        StringBuilder r7 = new StringBuilder(String.valueOf(r6).length() + r3);
        r7.append(pe4.a("Akelqh1fajntGgo="));
        r7.append(r6);
        throw new ArrayIndexOutOfBoundsException(r7.toString());
    L7:
        StringBuilder r8 = new StringBuilder((String.valueOf(r6).length() + 18) + String.valueOf(r5).length());
        r8.append(pe4.a("Akelqh1faDmxRUSK1T9GeQ=="));
        r8.append(r6);
        r8.append(pe4.a("Zwk="));
        r8.append(r5);
        throw new ArrayIndexOutOfBoundsException(r8.toString());
    L10:
        return r4[r6];
    }

    public final se4 a(se4 r6) {
        byte[] r3 = this.f14438a;
        int r4 = r3.length + r6.f14438a.length;
        byte[] r5 = new byte[r4];
        System.arraycopy(r3, 0, r5, 0, r3.length);
        byte[] r7 = r6.f14438a;
        System.arraycopy(r7, 0, r5, this.f14438a.length, r7.length);
        return new se4(a(r5, 0, r4));
    }

    public static se4 a(String r3) {
        byte[] r4 = r3.getBytes(StandardCharsets.UTF_8);
        return new se4(a(r4, 0, r4.length));
    }

    public static byte[] a(byte[] r3, int r4, int r5) {
        if (r5 == 0) goto L5;
        byte[] r6 = new byte[r5];
        System.arraycopy(r3, r4, r6, 0, r5);
        return r6;
    L5:
        return new byte[0];
    }
}
