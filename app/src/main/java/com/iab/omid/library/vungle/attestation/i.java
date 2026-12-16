package com.iab.omid.library.vungle.attestation;

import android.content.Context;
import com.amazon.privacypass.PrivacyPass;
import com.amazon.privacypass.VerificationContext;
import com.tiktok.util.UrlConst;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f46039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f46040b;

    public i(Context r3) {
        if (r3 == null) goto L7;
        this.f46039a = r3;
        this.f46040b = j.a(r3);
        return;
    L7:
        throw new IllegalArgumentException("Application context cannot be null");
    }

    @Override // com.iab.omid.library.vungle.attestation.b
    public h a() {
        return h.f46035b;
    }

    @Override // com.iab.omid.library.vungle.attestation.b
    public String b() {
        return "FireTVFOSDAT";
    }

    @Override // com.iab.omid.library.vungle.attestation.b
    public List<String> c() {
        return Collections.singletonList("1.0");
    }

    private String a(String r3) {
        if (r3 != null) goto L4;
        return "1.0";
    L4:
        if (r3.trim().isEmpty() == true) goto L9;
        return r3;
    L9:
        return "1.0";
    }

    private boolean b(String r3) {
        new URL(r3);     // Catch: MalformedURLException -> L11
        if (r3.startsWith(UrlConst.HTTPS) == true) goto L9;
        if (r3.startsWith("http://") == true) goto L14;
        return false;
    L14:
        return true;
    L9:
        return true;
    L11:
        return false;
    }

    @Override // com.iab.omid.library.vungle.attestation.b
    public void a(a r4) {
        if (this.f46040b.b() == true) goto L7;
        String r5 = "Attestation failed: Full attestation capability not available";
    L5:
        com.iab.omid.library.vungle.utils.d.b(r5);
        return;
    L7:
        if (r4 != null) goto L10;
        r5 = "Attestation failed: AttestationArgs is null";
        goto L5
    L10:
        if (r4.a() != null) goto L12;
        r5 = "Attestation failed: attestationData is null";
        goto L5
    L12:
        String r3 = r4.a().get("verifierurl");
        String r6 = a(r4.a().get("version"));
        if (r3 != null) goto L15;
    L35:
        r5 = "Attestation failed: verifier URL is null or empty";
        goto L5
    L15:
        if (r3.trim().isEmpty() == true) goto L35;
        if (b(r3) == true) goto L20;
        r5 = "Attestation failed: invalid verifier URL format: " + r3;
        goto L5
    L20:
        com.iab.omid.library.vungle.utils.d.a("Starting FireTV's FOS device attestation with verifier URL: " + r3);
    L27:
        e = e;
        String r7 = "Attestation failed: Invalid input parameters";
    L32:
        com.iab.omid.library.vungle.utils.d.a(r7, e);
        return;
    L25:
        e = e;
        r7 = "Attestation failed: unexpected error";
        goto L32
    L22:
        if (this.f46039a != null) goto L29;
        com.iab.omid.library.vungle.utils.d.b("Attestation failed: application context is null");     // Catch: Exception -> L25 IllegalArgumentException -> L27
        return;
    L29:
        PrivacyPass.getInstance(this.f46039a).attest(new VerificationContext(Collections.singletonList(r3)), null, r6);     // Catch: Exception -> L25 IllegalArgumentException -> L27
    }
}
