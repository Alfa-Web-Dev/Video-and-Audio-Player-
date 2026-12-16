package ads_mobile_sdk;

import android.content.Context;
import android.os.SystemClock;
import com.google.common.base.Splitter;
import com.google.gson.JsonObject;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.optionals.OptionalsKt;

/* JADX INFO: loaded from: classes.dex */
public final class i80 implements zc4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fn f6851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Optional f6852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final zy f6853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f6854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f6855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k80 f6856i;

    public i80(Context r3, String r4, String r5, fn r6, Optional r7, zy r8) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "afmaVersion");
        Intrinsics.h(r5, "adId");
        Intrinsics.h(r6, "appSettings");
        Intrinsics.h(r7, "optionalGmaWebView");
        Intrinsics.h(r8, "clock");
        this.f6848a = r3;
        this.f6849b = r4;
        this.f6850c = r5;
        this.f6851d = r6;
        this.f6852e = r7;
        this.f6853f = r8;
        this.f6854g = new AtomicBoolean(false);
        this.f6855h = new AtomicBoolean(false);
        this.f6856i = new k80();
    }

    public final Object b(Continuation r7) {
        d61 r3 = (d61) OptionalsKt.b(this.f6852e);
        if (r3 == null) goto L5;
        JsonObject r4 = this.f6856i.a(this.f6848a, this.f6849b, this.f6850c, this.f6851d);
        Splitter r5 = j21.f7516a;
        j21.c("Calling: AFMA_updateActiveView(" + r4 + ");");
        Object r8 = r3.b(r4, "AFMA_updateActiveView", r7);
        if (r8 != IntrinsicsKt.g()) goto L10;
        return r8;
    L10:
        return Unit.f86163a;
    L5:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.zc4
    public final Object b(k84 r4, Continuation r5) {
        k80 r3 = this.f6856i;
        if (this.f6855h.get() == false) goto L5;
        boolean r6 = false;
    L6:
        r3.f8424a = r6;
        k80 r7 = this.f6856i;
        this.f6853f.getClass();
        r7.f8427d = SystemClock.elapsedRealtime();
        this.f6856i.f8429f = r4;
        if (this.f6854g.get() == false) goto L14;
        Object r8 = b(r5);
        if (r8 != IntrinsicsKt.g()) goto L12;
        return r8;
    L12:
        return Unit.f86163a;
    L14:
        return Unit.f86163a;
    L5:
        r6 = r4.f8440b;
        goto L6
    }
}
