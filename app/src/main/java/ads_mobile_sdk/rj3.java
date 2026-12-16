package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class rj3 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f13829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f13830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f13831e;

    public rj3(String r3, String r4, String r5, String r6, String r7) {
        this.f13827a = r3;
        this.f13828b = r4;
        this.f13829c = r5;
        this.f13830d = r6;
        this.f13831e = r7;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r4) {
        k31 r5 = (k31) r4;
        Intrinsics.h(r5, "$this$null");
        r5.getClass();
        Intrinsics.h("CUI_NAME_TAMPER_DETECTED", "value");
        r5.f8326a.j0("CUI_NAME_TAMPER_DETECTED");
        if (this.f13827a.length() <= 0) goto L6;
        String r3 = this.f13827a;
        Intrinsics.h(r3, "value");
        r5.f8326a.i(r3);
    L6:
        if (this.f13828b.length() <= 0) goto L9;
        String r6 = this.f13828b;
        Intrinsics.h(r6, "value");
        r5.f8326a.k0(r6);
    L9:
        if (this.f13829c.length() <= 0) goto L12;
        String r7 = this.f13829c;
        Intrinsics.h(r7, "value");
        r5.f8326a.l0(r7);
    L12:
        if (this.f13830d.length() <= 0) goto L15;
        String r8 = this.f13830d;
        Intrinsics.h(r8, "value");
        r5.f8326a.m0(r8);
    L15:
        if (this.f13831e.length() <= 0) goto L18;
        String r9 = this.f13831e;
        Intrinsics.h(r9, "value");
        r5.f8326a.c0(r9);
    L18:
        return Unit.f86163a;
    }
}
