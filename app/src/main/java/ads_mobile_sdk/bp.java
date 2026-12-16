package ads_mobile_sdk;

import android.util.Log;
import android.webkit.WebView;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class bp implements jb4 {
    public bp(WebView r3) {
        new ib4(r3, this).a();
    }

    @Override // ads_mobile_sdk.jb4
    public final void a(String r4, JSONObject r5) {
        if ("attest".equals(r4) == false) goto L11;
        String r6 = r5.getString("mechanism");     // Catch: Exception -> L6
        String r3 = r5.getString("version");     // Catch: Exception -> L6
        HashMap r7 = yh2.a(r5.getJSONObject("attestationArgs"));     // Catch: Exception -> L6
        r7.put("version", r3);     // Catch: Exception -> L6
        ap.a(pk1.f12427b.f12428a.getApplicationContext(), r6, new wo(r7));     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        Log.e("OMIDLIB", "Error processing attestation request", e);
        return;
    }

    @Override // ads_mobile_sdk.jb4
    public final void b() {
    }

    @Override // ads_mobile_sdk.jb4
    public final String a() {
        return "omidJsAttestationListener";
    }
}
