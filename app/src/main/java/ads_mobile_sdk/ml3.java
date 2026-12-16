package ads_mobile_sdk;

import android.content.Intent;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class ml3 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t41 f10390a;

    public ml3(t41 r3) {
        Intrinsics.h(r3, "gmaUtil");
        this.f10390a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        String r6 = (String) r4.get("text");
        String r7 = (String) r4.get("title");
        if (r6 == null) goto L16;
        if (StringsKt.w0(r6) == true) goto L16;
        Intent r8 = new Intent();
        r8.setAction("android.intent.action.SEND");
        r8.setType("text/plain");
        r8.putExtra("android.intent.extra.TEXT", r6);
        if (r7 != null) goto L10;
    L13:
        this.f10390a.a(Intent.createChooser(r8, r7));
        return Unit.f86163a;
    L10:
        if (StringsKt.w0(r7) == true) goto L13;
        r8.putExtra("android.intent.extra.TITLE", r7);
    L16:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.P;
    }
}
