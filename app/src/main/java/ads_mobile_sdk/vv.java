package ads_mobile_sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class vv implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17116a;

    public vv(Context r3) {
        Intrinsics.h(r3, "context");
        this.f17116a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r5, Map r6, Continuation r7) {
        Intent r3 = null;
        if (Build.VERSION.SDK_INT < 30) goto L6;
        f34.a("CanOpenAppGmsgHandler not enabled on R+ devices.", null, 6);
        return Unit.f86163a;
    L6:
        String r8 = (String) r6.get("package_name");
        if (r8 != null) goto L9;
    L22:
        f34.a("Package name missing in canOpenApp GMSG.", null, 6);
        return Unit.f86163a;
    L9:
        if (r8.length() == 0) goto L22;
        PackageManager r4 = this.f17116a.getPackageManager();
        if (r4 == null) goto L14;
        r3 = r4.getLaunchIntentForPackage(r8);
    L14:
        if (r3 == null) goto L16;
        boolean r9 = true;
    L17:
        JsonObject r10 = new JsonObject();
        r10.addProperty(r8, Boxing.a(r9));
        Object r11 = r5.a(r10, "openableApp", r7);
        if (r11 != IntrinsicsKt.g()) goto L21;
        return r11;
    L21:
        return Unit.f86163a;
    L16:
        r9 = false;
        goto L17
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.G;
    }
}
