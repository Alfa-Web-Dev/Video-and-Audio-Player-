package ads_mobile_sdk;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class d84 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c24 f2624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoroutineScope f2625b;

    public d84(c24 r3, CoroutineScope r4) {
        Intrinsics.h(r3, "traceLogger");
        Intrinsics.h(r4, "uiScope");
        this.f2624a = r3;
        this.f2625b = r4;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r10, Map r11, Continuation r12) {
        c71 r13 = r10.d();     // Catch: NumberFormatException -> L17
        String r3 = (String) r11.get(TypedValues.TransitionType.S_DURATION);     // Catch: NumberFormatException -> L17
        if (r3 == null) goto L39;
        float r4 = Float.parseFloat(r3);     // Catch: NumberFormatException -> L17
        if (r13 != null) goto L21;
        boolean r14 = Intrinsics.c("1", r11.get("customControlsAllowed"));     // Catch: NumberFormatException -> L17
        Intrinsics.c("1", r11.get("clickToExpandAllowed"));     // Catch: NumberFormatException -> L17
        c71 r5 = new c71(this.f2625b, r10, r4, r14);     // Catch: NumberFormatException -> L17
        monitor-enter(r10);     // Catch: NumberFormatException -> L17
    L11:
        th = move-exception;
        throw th;     // Catch: NumberFormatException -> L17
    L9:
        if (r10.d() == null) goto L13;
        j21.a("Attempt to create multiple GmaWebViewVideoController.", null);     // Catch: Throwable -> L11
    L14:
        Unit r15 = Unit.f86163a;     // Catch: Throwable -> L11
        monitor-exit(r10);     // Catch: NumberFormatException -> L17
        r13 = r5;
        goto L21
    L13:
        r10.f2572x = r5;     // Catch: Throwable -> L11
    L21:
        boolean r16 = Intrinsics.c("1", r11.get("muted"));     // Catch: NumberFormatException -> L17
        String r6 = (String) r11.get("playbackState");     // Catch: NumberFormatException -> L17
        if (r6 == null) goto L37;
        int r7 = Integer.parseInt(r6);     // Catch: NumberFormatException -> L17
        w61[] r8 = w61.values();     // Catch: NumberFormatException -> L17
        int r9 = r8.length;     // Catch: NumberFormatException -> L17
        int r17 = 0;
    L24:
        if (r17 >= r9) goto L29;
        w61 r18 = r8[r17];     // Catch: NumberFormatException -> L17
        if (r18.f17419a == r7) goto L30;
        r17 = r17 + 1;     // Catch: NumberFormatException -> L17
    L30:
        if (r18 != null) goto L32;
        r18 = w61.f17414b;     // Catch: NumberFormatException -> L17
    L32:
        String r19 = (String) r11.get(InMobiNetworkValues.ASPECT_RATIO);     // Catch: NumberFormatException -> L17
        if (r19 == null) goto L35;
        r13.a(r4, r18, r16, Float.parseFloat(r19));     // Catch: NumberFormatException -> L17
    L43:
        return Unit.f86163a;
    L35:
        f34.a("Invalid videoMeta gmsg with no aspect ratio.", null, 6);     // Catch: NumberFormatException -> L17
        return Unit.f86163a;
    L29:
        r18 = null;
        goto L30
    L37:
        f34.a("Invalid videoMeta gmsg with no playback state.", null, 6);     // Catch: NumberFormatException -> L17
        return Unit.f86163a;
    L39:
        f34.a("Invalid videoMeta gmsg with no duration.", null, 6);     // Catch: NumberFormatException -> L17
        return Unit.f86163a;
    L17:
        e = move-exception;
        f34.a("Exception handling video metadata", e, 4);
        ((i24) this.f2624a).a("VideoMetadataGmsgHandler.onGmsg", e);
        goto L43
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18725k;
    }

    @Override // ads_mobile_sdk.d71
    public final boolean i() {
        return true;
    }
}
