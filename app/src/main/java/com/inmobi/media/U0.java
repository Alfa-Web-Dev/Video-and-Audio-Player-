package com.inmobi.media;

import com.google.android.gms.cast.CastStatusCodes;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.common.model.AdResponse;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U0 f47517a = null;

    static {
        f47517a = new U0();
    }

    public U0() {
    }

    public final Object a(String r7, ContinuationImpl r8) {
        if ((r8 instanceof T0) == false) goto L7;
        T0 r3 = (T0) r8;
        int r4 = r3.f47455c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f47455c = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f47453a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f47455c;
        if (r6 == 0) goto L17;
        if (r6 != 1) goto L16;
        ResultKt.b(r9);     // Catch: Exception -> L13
    L21:
        AdResponse r10 = (AdResponse) r9;     // Catch: Exception -> L13
        if (r10 == null) goto L24;
        return r10;
    L24:
        Map r11 = MapsKt.p(new Pair[]{TuplesKt.a("errorCode", Boxing.g(2232))});
        throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new Ni(r11));
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        ResultKt.b(r9);
        Intrinsics.h(AdResponse.class, "clazz");     // Catch: Exception -> L13
        Intrinsics.h(AdResponse.class, "type");     // Catch: Exception -> L13
        r3.f47455c = 1;     // Catch: Exception -> L13
        JSONObject r12 = new JSONObject(r7);     // Catch: Exception -> L13
        Intrinsics.h(r12, "jsonObject");     // Catch: Exception -> L13
        Intrinsics.h(AdResponse.class, "type");     // Catch: Exception -> L13
        r9 = AdResponse.class.cast(AbstractC3084ma.a(r12, AdResponse.class, null, null));     // Catch: Exception -> L13
        if (r9 != r5) goto L21;
        return r5;
    L13:
        e = move-exception;
        if ((e instanceof JSONException) == false) goto L29;
        int r13 = CastStatusCodes.ERROR_CAST_PLATFORM_NOT_CONNECTED;
    L33:
        e.toString();
        Map r14 = MapsKt.p(new Pair[]{TuplesKt.a("errorCode", Boxing.g((short) r13))});
        throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new Ni(r14));
    L29:
        if ((e instanceof ClassCastException) == false) goto L31;
        r13 = 2207;
        goto L33
    L31:
        r13 = 2204;
    L7:
        r3 = new T0(this, r8);
        goto L8
    }
}
