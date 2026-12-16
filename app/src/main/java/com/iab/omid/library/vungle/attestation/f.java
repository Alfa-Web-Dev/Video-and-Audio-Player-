package com.iab.omid.library.vungle.attestation;

import android.webkit.WebView;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f implements com.iab.omid.library.vungle.messagelistener.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.vungle.messagelistener.a f46034a;

    private f(WebView r3) {
        com.iab.omid.library.vungle.messagelistener.a r4 = new com.iab.omid.library.vungle.messagelistener.a(r3, this);
        this.f46034a = r4;
        r4.a();
    }

    public static f a(WebView r3) {
        return new f(r3);
    }

    @Override // com.iab.omid.library.vungle.messagelistener.b
    public String getListenerName() {
        return "omidJsAttestationListener";
    }

    @Override // com.iab.omid.library.vungle.messagelistener.b
    public void onMessageReceived(String r3, JSONObject r4) {
        if ("attest".equals(r3) == false) goto L6;
        a(r4);
        return;
    L6:
        com.iab.omid.library.vungle.utils.d.b("Unexpected method in AttestationMessageListener: " + r3);
    }

    @Override // com.iab.omid.library.vungle.messagelistener.b
    public void onWebMessageListenerUnsupported() {
        com.iab.omid.library.vungle.utils.d.b("The Attestation Webview Listener cannot be supported in this WebView version.");
    }

    private void a(JSONObject r5) {
        String r3 = r5.getString("mechanism");     // Catch: Exception -> L5
        String r4 = r5.getString("version");     // Catch: Exception -> L5
        Map<String, String> r6 = com.iab.omid.library.vungle.utils.c.b(r5.getJSONObject("attestationArgs"));     // Catch: Exception -> L5
        r6.put("version", r4);     // Catch: Exception -> L5
        e.a(com.iab.omid.library.vungle.internal.g.b().a().getApplicationContext(), r3, new a(r6));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error processing attestation request", e);
    }
}
