package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.base.StandardSystemProperty;
import com.google.common.io.PatternFilenameFilter;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class uo {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f16210c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka f16212b;

    static {
        f16210c = Pattern.compile(".*\\.so$", 2);
    }

    public uo(Context r3, ka r4) {
        this.f16211a = r3;
        this.f16212b = r4;
    }

    public final void a(String r8, byte[] r9) {
        if (this.f16212b != null) goto L5;
        return;
    L5:
        StringBuilder r3 = new StringBuilder("os.arch:");
        r3.append(StandardSystemProperty.f35808v.i());
        r3.append(";");
        String[] r4 = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);     // Catch: Throwable -> L16
        if (r4 == null) goto L9;
        r3.append("supported_abis:");     // Catch: Throwable -> L16
        r3.append(Arrays.toString(r4));     // Catch: Throwable -> L16
        r3.append(";");     // Catch: Throwable -> L16
    L9:
        r3.append("CPU_ABI:");
        r3.append(Build.CPU_ABI);
        r3.append(";CPU_ABI2:");
        r3.append(Build.CPU_ABI2);
        r3.append(";");
        if (r9 == null) goto L12;
        r3.append("ELF:");
        r3.append(Arrays.toString(r9));
        r3.append(";");
    L12:
        if (r8 == null) goto L14;
        r3.append("dbg:");
        r3.append(r8);
        r3.append(";");
    L14:
        ka r10 = this.f16212b;
        String r6 = r3.toString();
        ((ex1) ((la) r10).f9243a).a(4007, -1, null, r6);
        TaskCompletionSource r11 = new TaskCompletionSource();
        r11.setResult(Boolean.TRUE);
        r11.getTask();
    }

    public final to a() {
        File r3 = new File(new File(this.f16211a.getApplicationInfo().dataDir), "lib");
        if (r3.exists() == true) goto L8;
        ka r4 = this.f16212b;
        if (r4 == null) goto L7;
        ((ex1) ((la) r4).f9243a).a(5017, -1, null, "No lib/");
        TaskCompletionSource r5 = new TaskCompletionSource();
        r5.setResult(Boolean.TRUE);
        r5.getTask();
    L7:
        to r6 = to.f15556h;
    L55:
        if (r6 != to.f15556h) goto L107;
        HashSet r7 = new HashSet(Arrays.asList(new String[]{"i686", "armv71"}));
        String r8 = StandardSystemProperty.f35808v.i();
        if (TextUtils.isEmpty(r8) == true) goto L115;
        if (r7.contains(r8) == false) goto L115;
    L83:
        if (TextUtils.isEmpty(r8) == false) goto L86;
        a("Empty dev arch", null);
        r6 = to.f15550b;
        goto L107
    L86:
        if (r8.equalsIgnoreCase("i686") == false) goto L88;
    L106:
        r6 = to.f15552d;
        goto L107
    L88:
        if (r8.equalsIgnoreCase("x86") == true) goto L106;
        if (r8.equalsIgnoreCase("x86_64") == false) goto L94;
        r6 = to.f15554f;
        goto L107
    L94:
        if (r8.equalsIgnoreCase("arm64-v8a") == false) goto L97;
        r6 = to.f15553e;
        goto L107
    L97:
        if (r8.equalsIgnoreCase("armeabi-v7a") == false) goto L99;
    L105:
        r6 = to.f15551c;
        goto L107
    L99:
        if (r8.equalsIgnoreCase("armv71") == true) goto L105;
        if (r8.equalsIgnoreCase("riscv64") == false) goto L104;
        r6 = to.f15555g;
        goto L107
    L104:
        a(r8, null);
        r6 = to.f15550b;
    L115:
        String[] r9 = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);     // Catch: IllegalAccessException -> L68 NoSuchFieldException -> L70
        if (r9 != null) goto L65;
    L78:
        r8 = Build.CPU_ABI;
        if (r8 != null) goto L83;
        r8 = Build.CPU_ABI2;
        goto L83
    L65:
        if (r9.length <= 0) goto L78;
        r8 = r9[0];     // Catch: IllegalAccessException -> L68 NoSuchFieldException -> L70
    L68:
        e = move-exception;
        ka r10 = this.f16212b;
        if (r10 == null) goto L78;
        r10.a(2024, 0, e);
    L70:
        e = move-exception;
        ka r11 = this.f16212b;
        if (r11 == null) goto L78;
        r11.a(2024, 0, e);
    L107:
        ka r12 = this.f16212b;
        if (r12 == null) goto L110;
        ((ex1) ((la) r12).f9243a).a(5018, -1, null, r6.name());
        TaskCompletionSource r13 = new TaskCompletionSource();
        r13.setResult(Boolean.TRUE);
        r13.getTask();
    L110:
        return r6;
    L8:
        File[] r14 = r3.listFiles(new PatternFilenameFilter(f16210c));
        if (r14 != null) goto L11;
    L50:
        ka r15 = this.f16212b;
        if (r15 == null) goto L53;
        ((ex1) ((la) r15).f9243a).a(5017, -1, null, "No .so");
        TaskCompletionSource r16 = new TaskCompletionSource();
        r16.setResult(Boolean.TRUE);
        r16.getTask();
    L53:
        r6 = to.f15556h;
        goto L55
    L11:
        if (r14.length == 0) goto L50;
        FileInputStream r17 = new FileInputStream(r14[0]);     // Catch: IOException -> L39
        byte[] r18 = new byte[20];     // Catch: Throwable -> L20
        if (r17.read(r18) != 20) goto L41;
        byte[] r19 = {0, 0};     // Catch: Throwable -> L20
        if (r18[5] != 2) goto L22;
        a(null, r18);     // Catch: Throwable -> L20
        r6 = to.f15550b;     // Catch: Throwable -> L20
    L38:
        r17.close();     // Catch: IOException -> L39
        goto L55
    L22:
        r19[0] = r18[19];     // Catch: Throwable -> L20
        r19[1] = r18[18];     // Catch: Throwable -> L20
        short r20 = ByteBuffer.wrap(r19).getShort();     // Catch: Throwable -> L20
        if (r20 != 3) goto L25;
        r6 = to.f15552d;     // Catch: Throwable -> L20
        goto L38
    L25:
        if (r20 != 40) goto L27;
        r6 = to.f15551c;     // Catch: Throwable -> L20
        goto L38
    L27:
        if (r20 != 62) goto L29;
        r6 = to.f15554f;     // Catch: Throwable -> L20
        goto L38
    L29:
        if (r20 != 183) goto L31;
        r6 = to.f15553e;     // Catch: Throwable -> L20
        goto L38
    L31:
        if (r20 == 243) goto L33;
        a(null, r18);     // Catch: Throwable -> L20
        r6 = to.f15550b;     // Catch: Throwable -> L20
        goto L38
    L33:
        r6 = to.f15555g;     // Catch: Throwable -> L20
        goto L38
    L41:
        r17.close();     // Catch: IOException -> L39
    L49:
        r6 = to.f15550b;
    L20:
        th = move-exception;
        r17.close();     // Catch: Throwable -> L45
    L117:
        throw th;     // Catch: IOException -> L39
    L45:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L39
        throw th;     // Catch: IOException -> L39
    L39:
        e = move-exception;
        a(e.toString(), null);
        goto L49
    }
}
