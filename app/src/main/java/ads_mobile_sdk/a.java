package ads_mobile_sdk;

import android.util.Base64;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MessageDigest f54a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b34 f55b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f56c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f57d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SecureRandom f58e;

    public a(b34 r3) {
        this.f56c = new Object();
        this.f57d = false;
        this.f55b = r3;
    }

    public final byte[] a(byte[] r3) {
        Object r4 = this.f56c;
        monitor-enter(r4);
        this.f54a.reset();     // Catch: Throwable -> L7
        this.f54a.update(r3);     // Catch: Throwable -> L7
        byte[] r5 = this.f54a.digest();     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public final byte[] a(byte[] r10, String r11, boolean r12) {
        if (r12 == false) goto L5;
        int r3 = 239;
    L6:
        int r4 = 0;
        if (r10.length > r3) goto L9;
        boolean r5 = true;
    L10:
        Preconditions.d(r5);
        ByteBuffer r6 = ByteBuffer.allocate(r3 + 1).put((byte) r10.length);
        if (r10.length >= r3) goto L14;
        int r7 = r3 - r10.length;
        byte[] r8 = new byte[r7];
        this.f58e.nextBytes(r8);
        byte[] r9 = Arrays.copyOf(r10, r10.length + r7);
        System.arraycopy(r8, 0, r9, r10.length, r7);
        r10 = r9;
    L14:
        byte[] r13 = r6.put(r10).array();
        if (r12 == false) goto L17;
        r13 = ByteBuffer.allocate(256).put(a(r13)).put(r13).array();
    L17:
        byte[] r14 = new byte[256];
        uq0[] r15 = new hr0().K2;
        int r16 = r15.length;
        int r17 = 0;
    L18:
        if (r17 >= r16) goto L21;
        r15[r17].a(r13, r14);
        r17 = r17 + 1;
        goto L18
    L21:
        if (Strings.b(r11) == false) goto L23;
    L29:
        return r14;
    L23:
        if (r11.length() <= 32) goto L25;
        byte[] r18 = r11.substring(0, 32).getBytes(StandardCharsets.UTF_8);
    L26:
        c r19 = new c(r18);
        int r110 = 0;
        int r20 = 0;
    L27:
        if (r4 >= 256) goto L29;
        r110 = (r110 + 1) & 255;
        byte[] r21 = r19.f1601a;
        byte r22 = r21[r110];
        r20 = (r20 + r22) & 255;
        r21[r110] = r21[r20];
        r21[r20] = r22;
        r14[r4] = (byte) (r21[(r21[r110] + r22) & 255] ^ r14[r4]);
        r4 = r4 + 1;
        goto L27
    L25:
        r18 = r11.getBytes(StandardCharsets.UTF_8);
        goto L26
    L9:
        r5 = false;
        goto L10
    L5:
        r3 = 255;
        goto L6
    }

    public final String a(ci r3, String r4) {
        return Base64.encodeToString(((yi) a(r4, r3.c()).b()).c(), 11);
    L5:
        return a(rh.f13691b, r4);
    }

    public final xi a(String r9, byte[] r10) {
        xi r3 = yi.v();
        r3.j(ev.a(a(r10)));
        int r4 = ((r10.length - 1) / 255) + 1;
        ArrayList r5 = new ArrayList();
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        int r7 = r6 * 255;
        int r8 = r7 + 255;
        if (r10.length > r8) goto L8;
        r8 = r10.length;
    L8:
        r5.add(Arrays.copyOfRange(r10, r7, r8));
        r6 = r6 + 1;
        goto L3
    L9:
        Iterator r11 = r5.iterator();
    L11:
        if (r11.hasNext() == false) goto L13;
        r3.h(ev.a(a((byte[]) r11.next(), r9, false)));
        goto L11
    L13:
        return r3;
    }

    public final String a(rh r4, String r5) {
        return Base64.encodeToString(a(((ci) ci.D().l0(r4.f13694a).b()).c(), r5, true), 11);
    }

    public final void a() {
        monitor-enter(this);
        boolean r3 = this.f57d;     // Catch: Throwable -> L8
        monitor-exit(this);
        if (r3 == true) goto L13;
        a(new SecureRandom());
        return;
    L13:
        return;
    L8:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0033: INVOKE (r2 I:ads_mobile_sdk.y14) VIRTUAL call: ads_mobile_sdk.y14.a():void A[Catch: all -> 0x0031, MD:():void (m), TRY_ENTER] (LINE:69), block:B:20:0x0033 */
    public final synchronized void a(SecureRandom r5) {
        monitor-enter(this);
        b34 r3 = this.f55b;     // Catch: Throwable -> L18
        y14 r4 = new y14(is0.J, r3.f880b, r3.f879a);     // Catch: Throwable -> L18
        r4.b();     // Catch: Throwable -> L6 NoSuchAlgorithmException -> L8
        this.f58e = r5;     // Catch: Throwable -> L6 NoSuchAlgorithmException -> L8
        this.f54a = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Throwable -> L6 NoSuchAlgorithmException -> L8
        this.f57d = true;     // Catch: Throwable -> L6 NoSuchAlgorithmException -> L8
    L15:
        r4.a();     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L8:
        e = move-exception;
        r4.a(e);     // Catch: Throwable -> L12
    L6:
        th = move-exception;
        r4.a(th);     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    L18:
        th = move-exception;
        throw th;
    L12:
        th = move-exception;
        r2.a();     // Catch: Throwable -> L18
        throw th;     // Catch: Throwable -> L18
    }
}
