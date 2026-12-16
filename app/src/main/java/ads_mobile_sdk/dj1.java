package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class dj1 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c24 f2887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o93 f2888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fn f2889c;

    public dj1(c24 r3, o93 r4, fn r5) {
        Intrinsics.h(r3, "traceLogger");
        Intrinsics.h(r4, "requestConfigurationWrapper");
        Intrinsics.h(r5, "appSettings");
        this.f2887a = r3;
        this.f2888b = r4;
        this.f2889c = r5;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r6, Map r7, Continuation r8) {
        String r9 = (String) r7.get("applicationMuted");
        if (r9 == null) goto L5;
        this.f2889c.a(Intrinsics.c(r9, "1"));
    L5:
        String r10 = (String) r7.get("applicationVolume");
        if (r10 != null) goto L40;
    L11:
        RequestConfiguration.Builder r11 = this.f2888b.a().a();
        Iterator<E> r3 = RequestConfiguration.MaxAdContentRating.d().iterator();
    L12:
        Object r4 = null;
        if (r3.hasNext() == false) goto L17;
        Object r5 = r3.next();
        if (Intrinsics.c(((RequestConfiguration.MaxAdContentRating) r5).h(), r7.get("maxAdContentRating")) == false) goto L12;
    L18:
        RequestConfiguration.MaxAdContentRating r12 = (RequestConfiguration.MaxAdContentRating) r5;
        if (r12 == null) goto L21;
        r11.d(r12);
    L21:
        String r13 = (String) r7.get("publisherPrivacyPersonalizationState");
        if (r13 != null) goto L38;
    L36:
        this.f2888b.a(r11.a());
        return Unit.f86163a;
    L38:
        int r14 = Integer.parseInt(r13);     // Catch: NumberFormatException -> L29
        Iterator<E> r15 = RequestConfiguration.PublisherPrivacyPersonalizationState.d().iterator();     // Catch: NumberFormatException -> L29
    L25:
        if (r15.hasNext() == false) goto L31;
        Object r16 = r15.next();     // Catch: NumberFormatException -> L29
        if (((RequestConfiguration.PublisherPrivacyPersonalizationState) r16).h() != r14) goto L25;
        r4 = r16;
    L31:
        RequestConfiguration.PublisherPrivacyPersonalizationState r17 = (RequestConfiguration.PublisherPrivacyPersonalizationState) r4;     // Catch: NumberFormatException -> L29
        if (r17 == null) goto L36;
        r11.e(r17);     // Catch: NumberFormatException -> L29
    L29:
        e = move-exception;
        ((i24) this.f2887a).a("Failed to parse publisher privacy personalization state: " + r13 + ".", e);
        Unit r18 = Unit.f86163a;
        goto L36
    L17:
        r5 = null;
        goto L18
    L40:
        this.f2889c.a(Float.parseFloat(r10));     // Catch: NumberFormatException -> L9
    L9:
        e = move-exception;
        ((i24) this.f2887a).a("Failed to parse application volume: " + r10 + ".", e);
        goto L11
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.M;
    }
}
