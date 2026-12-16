package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f84 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f4401b;

    public f84(Context r3, i0 r4) {
        Intrinsics.h(r3, "applicationContext");
        Intrinsics.h(r4, "activityTracker");
        this.f4400a = r3;
        this.f4401b = r4;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r6, Map r7, Continuation r8) {
        JsonObject r9 = new JsonObject();
        int[] r3 = new int[2];
        r6.getLocationInWindow(r3);
        r9.addProperty("xInPixels", Boxing.e(r3[0]));
        r9.addProperty("yInPixels", Boxing.e(r3[1]));
        Context r4 = this.f4401b.g();
        if (r4 != null) goto L7;
        r4 = this.f4400a;
    L7:
        if (Build.VERSION.SDK_INT < 30) goto L16;
        WindowManager r5 = (WindowManager) r4.getSystemService(WindowManager.class);
        if (r5 == null) goto L15;
        WindowMetrics r10 = oh4.a(r5);
        if (r10 == null) goto L15;
        int r11 = ah4.a(r10).width();
        int r12 = ah4.a(r10).height();
    L24:
        r9.addProperty("windowWidthInPixels", Boxing.e(r11));
        r9.addProperty("windowHeightInPixels", Boxing.e(r12));
        Object r13 = r6.a(r9, "locationReady", r8);
        if (r13 != IntrinsicsKt.g()) goto L28;
        return r13;
    L28:
        return Unit.f86163a;
    L15:
        return Unit.f86163a;
    L16:
        DisplayMetrics r14 = new DisplayMetrics();
        WindowManager r15 = (WindowManager) r4.getSystemService(WindowManager.class);
        if (r15 == null) goto L19;
        Display r16 = r15.getDefaultDisplay();
    L20:
        if (r16 == null) goto L22;
        r16.getMetrics(r14);
        int r17 = r14.widthPixels;
        int r18 = r14.heightPixels;
        r11 = r17;
        r12 = r18;
        goto L24
    L22:
        return Unit.f86163a;
    L19:
        r16 = null;
        goto L20
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18737w;
    }
}
