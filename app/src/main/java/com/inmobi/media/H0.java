package com.inmobi.media;

import android.content.ContentValues;
import com.inmobi.adquality.models.AdQualityResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2934g9 f46675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f46676b;

    public H0(C2934g9 r3) {
        Intrinsics.h(r3, "databaseHelper");
        this.f46675a = r3;
    }

    public final Object a(AdQualityResult r7, ContinuationImpl r8) {
        if ((r8 instanceof G0) == false) goto L7;
        G0 r3 = (G0) r8;
        int r4 = r3.f46617c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f46617c = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f46615a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f46617c;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r9);
    L20:
        WeakReference r10 = this.f46676b;
        if (r10 == null) goto L28;
        C3398z0 r11 = (C3398z0) r10.get();
        if (r11 == null) goto L28;
        if (r11.f49724a.f46239b.get() == false) goto L28;
        r11.f49724a.f46239b.set(false);
        r11.f49724a.a();
    L28:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r9);
        C2934g9 r12 = this.f46675a;
        Intrinsics.h(r7, "<this>");
        ContentValues r13 = new ContentValues();
        r13.put("image_location", r7.getImageLocation());
        String r14 = r7.getSdkModelResult();
        if (r14 != null) goto L17;
        r14 = "";
    L17:
        r13.put("sdk_model_result", r14);
        r13.put("beacon_url", r7.getBeaconUrl());
        r13.put("extras", r7.getExtras());
        r3.f46617c = 1;
        if (r12.a("ad_quality_db", r13, 4, r3) != r5) goto L20;
        return r5;
    L7:
        r3 = new G0(this, r8);
        goto L8
    }

    public final Object a(ContinuationImpl r8) {
        if ((r8 instanceof F0) == false) goto L7;
        F0 r3 = (F0) r8;
        int r4 = r3.f46526c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f46526c = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f46524a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f46526c;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r9);
    L17:
        Iterable r10 = (Iterable) r9;
        ArrayList r7 = new ArrayList(CollectionsKt.y(r10, 10));
        Iterator r11 = r10.iterator();
    L19:
        if (r11.hasNext() == false) goto L21;
        ContentValues r12 = (ContentValues) r11.next();
        Intrinsics.h(r12, "<this>");
        String r13 = r12.getAsString("image_location");
        Intrinsics.g(r13, "getAsString(...)");
        String r14 = r12.getAsString("sdk_model_result");
        String r15 = r12.getAsString("beacon_url");
        Intrinsics.g(r15, "getAsString(...)");
        r7.add(new AdQualityResult(r13, r14, r15, r12.getAsString("extras")));
        goto L19
    L21:
        return r7;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r9);
        C2934g9 r16 = this.f46675a;
        r3.f46526c = 1;
        r16.getClass();
        r9 = r16.a(new C2831c9(r16, "SELECT * FROM ad_quality_db", null), r3);
        if (r9 != r5) goto L17;
        return r5;
    L7:
        r3 = new F0(this, r8);
        goto L8
    }
}
