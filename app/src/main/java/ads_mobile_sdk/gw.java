package ads_mobile_sdk;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class gw implements d71 {
    public gw() {
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r11, Map r12, Continuation r13) {
        String r3 = (String) r12.get("urls");
        if (r3 != null) goto L5;
    L29:
        j21.c("URLs missing in canOpenURLs GMSG.", null);
        return Unit.f86163a;
    L5:
        if (r3.length() == 0) goto L29;
        List r4 = StringsKt.Z0(r3, new String[]{","}, false, 0, 6, null);
        JsonObject r5 = new JsonObject();
        PackageManager r6 = r11.getContext().getPackageManager();
        Iterator r7 = r4.iterator();
    L9:
        if (r7.hasNext() == false) goto L18;
        String r8 = (String) r7.next();
        List r9 = StringsKt.Z0(r8, new String[]{";"}, false, 2, 2, null);
        boolean r10 = false;
        String r14 = StringsKt.x1((String) r9.get(0)).toString();
        if (r9.size() <= 1) goto L13;
        String r15 = StringsKt.x1((String) r9.get(1)).toString();
    L15:
        if (r6.resolveActivity(new Intent(r15, Uri.parse(r14)), 65536) == null) goto L17;
        r10 = true;
    L17:
        r5.addProperty(r8, Boxing.a(r10));
        goto L9
    L13:
        r15 = "android.intent.action.VIEW";
        goto L15
    L18:
        String r16 = (String) r12.get("ad_mid");
        if (r16 != null) goto L21;
    L24:
        Object r17 = r11.a(r5, "openableURLs", r13);
        if (r17 != IntrinsicsKt.g()) goto L28;
        return r17;
    L28:
        return Unit.f86163a;
    L21:
        if (StringsKt.w0(r16) == true) goto L24;
        r5.addProperty("ad_mid", r16);
        goto L24
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18735u;
    }
}
