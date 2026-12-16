package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;
import java.util.Objects;
import kotlin.ExceptionsKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.l9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3058l9 implements Gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InMobiJsonResponse f48663b;

    public C3058l9(String r3) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
        this.f48662a = r3;
    }

    @Override // com.inmobi.media.Gg
    public final Object a(Continuation r6) {
        if ((r6 instanceof C3033k9) == false) goto L7;
        C3033k9 r3 = (C3033k9) r6;
        int r4 = r3.f48571d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f48571d = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f48569b;
        Object r5 = IntrinsicsKt.g();
        int r8 = r3.f48571d;
        if (r8 == 0) goto L18;
        if (r8 != 1) goto L17;
        C3058l9 r9 = r3.f48568a;
        ResultKt.b(r7);     // Catch: Throwable -> L14
    L23:
        r9.f48663b = (InMobiJsonResponse) r7;     // Catch: Throwable -> L14
        return Unit.f86163a;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        ResultKt.b(r7);
        Intrinsics.h(InMobiJsonResponse.class, "clazz");     // Catch: Throwable -> L14
        Intrinsics.h(InMobiJsonResponse.class, "type");     // Catch: Throwable -> L14
        String r10 = this.f48662a;     // Catch: Throwable -> L14
        r3.f48568a = this;     // Catch: Throwable -> L14
        r3.f48571d = 1;     // Catch: Throwable -> L14
        JSONObject r11 = new JSONObject(r10);     // Catch: Throwable -> L14
        Intrinsics.h(r11, "jsonObject");     // Catch: Throwable -> L14
        Intrinsics.h(InMobiJsonResponse.class, "type");     // Catch: Throwable -> L14
        r7 = InMobiJsonResponse.class.cast(AbstractC3084ma.a(r11, InMobiJsonResponse.class, null, null));     // Catch: Throwable -> L14
        if (r7 != r5) goto L22;
        return r5;
    L22:
        r9 = this;
    L14:
        th = move-exception;
        ExceptionsKt.b(th);
        if ((th instanceof JSONException) == false) goto L29;
        int r12 = 2309;
    L33:
        Map r13 = MapsKt.p(new Pair[]{TuplesKt.a("errorCode", Boxing.g((short) r12))});
        throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new Ni(r13));
    L29:
        if ((th instanceof ClassCastException) == false) goto L31;
        r12 = 2310;
        goto L33
    L31:
        r12 = 2311;
    L7:
        r3 = new C3033k9(this, (ContinuationImpl) r6);
        goto L8
    }

    @Override // com.inmobi.media.Gg
    public final /* bridge */ /* synthetic */ Object b() {
        return c();
    }

    public final InMobiJsonResponse c() {
        Objects.toString(this.f48663b);
        return this.f48663b;
    }

    @Override // com.inmobi.media.Gg
    public final void a() {
        if (this.f48663b != null) goto L5;
    L7:
        Map r3 = MapsKt.p(new Pair[]{TuplesKt.a("errorCode", (short) 3)});
        throw new Ig(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new Ni(r3));
    L5:
        if (this.f48662a.length() == 0) goto L7;
    }
}
