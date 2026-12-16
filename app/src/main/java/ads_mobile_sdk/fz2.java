package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.util.Hex;
import com.google.common.base.Preconditions;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class fz2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f5214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f5215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f5216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wv1 f5217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b34 f5218e;

    public fz2(Context r3, SharedPreferences r4, wv1 r5, b34 r6) {
        this.f5216c = r4;
        this.f5214a = nz2.b(r3.getDir("pccache2", 0), false);
        this.f5215b = nz2.b(r3.getDir("tmppccache2", 0), true);
        this.f5217d = r5;
        this.f5218e = r6;
    }

    public final sz2 a(int r4) {
        if (r4 != 1) goto L6;
        String r5 = this.f5216c.getString("LATMTD" + ((to) this.f5217d.get()).f15558a, null);
    L10:
        if (TextUtils.isEmpty(r5) == false) goto L17;
        return null;
    L17:
        sz2 r6 = sz2.a(ev.a(Hex.stringToBytes(r5)));     // Catch: ps1 -> L15
        if (a(r6.y().y()) == false) goto L16;
        return r6;
    L16:
        return null;
    L15:
        this.f5218e.b(is0.S2);
        goto L16
    L6:
        if (r4 != 2) goto L8;
        r5 = this.f5216c.getString("FBAMTD" + ((to) this.f5217d.get()).f15558a, null);
        goto L10
    L8:
        r5 = null;
        goto L10
    }

    public final boolean a(String r4) {
        File r3 = (File) Preconditions.t(nz2.a(a(), r4, "pcam.jar"));
        if (r3.exists() == true) goto L5;
        r3 = (File) Preconditions.t(nz2.a(a(), r4, "pcam"));
    L5:
        File r5 = (File) Preconditions.t(nz2.a(a(), r4, "pcbc"));
        if (r3.exists() == true) goto L8;
        return false;
    L8:
        if (r5.exists() == false) goto L13;
        return true;
    L13:
        return false;
    }

    public final void a(sz2 r8, byte[] r9, byte[] r10) {
        String r3 = r8.y().y();
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L62:
        this.f5218e.b(is0.R2);
        return;
    L5:
        if (r10.length == 0) goto L62;
        nz2.c(this.f5215b);
        this.f5215b.mkdirs();
        File r4 = this.f5215b;
        if (TextUtils.isEmpty(r3) == false) goto L10;
        File r5 = null;
    L11:
        ((File) Preconditions.t(r5)).mkdirs();
        File r6 = (File) Preconditions.t(nz2.a(this.f5215b, r3, "pcam.jar"));
        if (r9 == null) goto L19;
        if (r9.length <= 0) goto L19;
        if (nz2.d(r6, r9) == false) goto L62;
    L19:
        if (nz2.d((File) Preconditions.t(nz2.a(this.f5215b, r3, "pcbc")), r10) == false) goto L62;
        String r11 = r8.y().y();
        if (TextUtils.isEmpty(r11) == true) goto L42;
        File r12 = (File) Preconditions.t(nz2.a(this.f5215b, r11, "pcam.jar"));
        File r7 = (File) Preconditions.t(nz2.a(this.f5215b, r11, "pcbc"));
        File r13 = (File) Preconditions.t(nz2.a(a(), r11, "pcam.jar"));
        File r14 = (File) Preconditions.t(nz2.a(a(), r11, "pcbc"));
        if (r12.exists() == false) goto L30;
        if (r12.renameTo(r13) == true) goto L30;
        this.f5218e.b(is0.T2);
    L30:
        if (r7.exists() == true) goto L32;
    L41:
        this.f5218e.b(is0.U2);
        goto L42
    L32:
        if (r7.renameTo(r14) == false) goto L41;
        sz2 r15 = a(1);
        SharedPreferences.Editor r16 = this.f5216c.edit();
        if (r15 != null) goto L36;
    L38:
        r16.putString("LATMTD" + ((to) this.f5217d.get()).f15558a, Hex.bytesToStringLowercase(r8.c()));
        if (r16.commit() == true) goto L42;
        this.f5218e.b(is0.V2);
        goto L42
    L36:
        if (r8.y().y().equals(r15.y().y()) == true) goto L38;
        r16.putString("FBAMTD" + ((to) this.f5217d.get()).f15558a, Hex.bytesToStringLowercase(r15.c()));
    L42:
        HashSet r17 = new HashSet();
        sz2 r18 = a(1);
        if (r18 == null) goto L45;
        r17.add(r18.y().y());
    L45:
        sz2 r19 = a(2);
        if (r19 == null) goto L48;
        r17.add(r19.y().y());
    L48:
        File[] r20 = a().listFiles();
        if (r20 == null) goto L61;
        int r110 = r20.length;
        int r21 = 0;
    L52:
        if (r21 >= r110) goto L67;
        String r22 = r20[r21].getName();
        if (r17.contains(r22) == true) goto L60;
        File r23 = a();
        if (TextUtils.isEmpty(r22) == false) goto L58;
        File r24 = null;
    L59:
        nz2.c((File) Preconditions.t(r24));
        goto L60
    L58:
        r24 = nz2.b(new File(r23, r22), false);
    L60:
        r21 = r21 + 1;
        goto L52
    L67:
        return;
    L61:
        return;
    L10:
        r5 = nz2.b(new File(r4, r3), false);
        goto L11
    }

    public final File a() {
        File r3 = new File(this.f5214a, Integer.toString(((to) this.f5217d.get()).f15558a));
        if (r3.exists() == true) goto L5;
        r3.mkdir();
    L5:
        return r3;
    }
}
