package ads_mobile_sdk;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class gj2 {
    public static void a(Uri r5) {
        String r3 = r5.getQueryParameter("method");     // Catch: Exception -> L7
        if (TextUtils.isEmpty(r3) == false) goto L10;
        r5.toString();     // Catch: Exception -> L7
        return;
    L10:
        if (r3.hashCode() == (-1407254715)) goto L13;
        return;
    L13:
        if (r3.equals("attest") == false) goto L30;
        HashMap r4 = new HashMap();     // Catch: Exception -> L7
        Iterator<String> r6 = r5.getQueryParameterNames().iterator();     // Catch: Exception -> L7
    L16:
        if (r6.hasNext() == false) goto L26;
        String r7 = r6.next();     // Catch: Exception -> L7
        r4.put(r7, r5.getQueryParameter(r7));     // Catch: Exception -> L7
        goto L16
    L26:
        ap.a(pk1.f12427b.f12428a.getApplicationContext(), (String) r4.get("mechanism"), new wo(r4));     // Catch: Exception -> L21
        return;
    L21:
        e = move-exception;
        Log.e("OMIDLIB", "Error processing attestation request in OmidNativeUrlHandler", e);     // Catch: Exception -> L7
        return;
    L30:
        return;
    L7:
        e = move-exception;
        Log.e("OMIDLIB", "OmidNativeUrlHandler failed to handle url [" + r5.toString() + "]", e);
    }
}
