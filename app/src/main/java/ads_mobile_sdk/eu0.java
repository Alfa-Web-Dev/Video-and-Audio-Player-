package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.amazon.privacypass.PrivacyPass;
import com.amazon.privacypass.VerificationContext;
import com.tiktok.util.UrlConst;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class eu0 implements xo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fu0 f4096b;

    public eu0(Context r3) {
        if (r3 == null) goto L7;
        this.f4095a = r3;
        this.f4096b = fu0.a(r3);
        return;
    L7:
        throw new IllegalArgumentException("Application context cannot be null");
    }

    public final void a(wo r4) {
        fu0 r3 = this.f4096b;
        if (r3.f5141b == null) goto L5;
        boolean r5 = r3.f5141b.booleanValue();
    L30:
        if (r5 == false) goto L80;
        Map r6 = r4.f17800a;
        if (r6 == null) goto L81;
        String r7 = (String) r6.get("verifierurl");
        String r8 = (String) r4.f17800a.get("version");
        if (r8 != null) goto L38;
    L39:
        r8 = "1.0";
    L40:
        if (r7 != null) goto L42;
        return;
    L42:
        if (r7.trim().isEmpty() == true) goto L82;
        new URL(r7);     // Catch: MalformedURLException -> L67
        if (r7.startsWith(UrlConst.HTTPS) == true) goto L71;
        if (r7.startsWith("http://") == true) goto L71;
        return;
    L71:
    L55:
        e = move-exception;
        Log.e("OMIDLIB", "Attestation failed: Invalid input parameters", e);
        return;
    L53:
        e = move-exception;
        Log.e("OMIDLIB", "Attestation failed: unexpected error", e);
        return;
    L49:
        if (this.f4095a == null) goto L76;
        VerificationContext r9 = new VerificationContext(Collections.singletonList(r7));     // Catch: Exception -> L53 IllegalArgumentException -> L55
        PrivacyPass.getInstance(this.f4095a).attest(r9, null, r8);     // Catch: Exception -> L53 IllegalArgumentException -> L55
        return;
    L76:
        return;
    L83:
        return;
    L82:
        return;
    L38:
        if (r8.trim().isEmpty() == false) goto L40;
    L81:
        return;
    L80:
        return;
    L5:
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (r3.f5141b == null) goto L14;
        boolean r10 = r3.f5141b.booleanValue();     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
    L10:
        r5 = r10;
        goto L30
    L14:
        if (r3.a() == true) goto L73;
        r3.f5141b = Boolean.FALSE;     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L73:
        PackageManager r11 = r3.f5142c.getPackageManager();     // Catch: Throwable -> L11 Exception -> L23 SecurityException -> L25
        if (r11 != null) goto L27;
        r3.f5141b = Boolean.FALSE;     // Catch: Throwable -> L11 Exception -> L23 SecurityException -> L25
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L27:
        r10 = r11.hasSystemFeature("com.amazon.privacypass");     // Catch: Throwable -> L11 Exception -> L23 SecurityException -> L25
        r3.f5141b = Boolean.valueOf(r10);     // Catch: Throwable -> L11 Exception -> L23 SecurityException -> L25
        monitor-exit(r3);     // Catch: Throwable -> L11
    L25:
        e = move-exception;
        Log.e("OMIDLIB", "Security exception when checking attestation capability", e);     // Catch: Throwable -> L11
        r3.f5141b = Boolean.FALSE;     // Catch: Throwable -> L11
        return;
    L23:
        e = move-exception;
        Log.e("OMIDLIB", "Unexpected error when checking attestation capability", e);     // Catch: Throwable -> L11
        r3.f5141b = Boolean.FALSE;     // Catch: Throwable -> L11
    }
}
