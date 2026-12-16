package com.inmobi.media;

import android.content.ContentValues;
import com.inmobi.media.core.config.models.Config;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.a4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2774a4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2934g9 f47849a;

    public C2774a4(C2934g9 r3) {
        Intrinsics.h(r3, "databaseHelper");
        this.f47849a = r3;
    }

    public final Object a(ContinuationImpl r8) {
        if ((r8 instanceof Z3) == false) goto L7;
        Z3 r3 = (Z3) r8;
        int r4 = r3.f47797c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f47797c = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f47795a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f47797c;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r9);
    L17:
        ((List) r9).toString();
        ArrayList r7 = new ArrayList();
        Iterator r10 = ((Iterable) r9).iterator();
    L19:
        if (r10.hasNext() == false) goto L29;
        ContentValues r11 = (ContentValues) r10.next();
        Intrinsics.h(r11, "<this>");
        String r12 = r11.getAsString("config_value");
        Long r13 = r11.getAsLong("update_ts");
        JSONObject r14 = new JSONObject(r12);     // Catch: Exception -> L30
        String r15 = r11.getAsString("config_type");     // Catch: Exception -> L30
        Intrinsics.g(r15, "getAsString(...)");     // Catch: Exception -> L30
        Intrinsics.e(r13);     // Catch: Exception -> L30
        long r16 = r13.longValue();     // Catch: Exception -> L30
        Intrinsics.h(r15, "configType");     // Catch: Exception -> L30
        Class r17 = AbstractC3252t4.a(r15);     // Catch: Exception -> L30
        Intrinsics.h(r14, "jsonObject");     // Catch: Exception -> L30
        Intrinsics.h(r17, "type");     // Catch: Exception -> L30
        Config r18 = (Config) r17.cast(AbstractC3084ma.a(r14, r17, null, null));     // Catch: Exception -> L30
        if (r18 == null) goto L25;
        r18.setLastUpdateTimeStamp(r16);     // Catch: Exception -> L30
    L26:
        String.valueOf(r18);
        if (r18 == null) goto L19;
        r7.add(r18);
    L25:
        r18 = null;
        goto L26
    L29:
        return r7;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r9);
        C2934g9 r19 = this.f47849a;
        r3.f47797c = 1;
        r19.getClass();
        r9 = r19.a(new C2831c9(r19, "SELECT * FROM config_db", null), r3);
        if (r9 != r5) goto L17;
        return r5;
    L7:
        r3 = new Z3(this, r8);
        goto L8
    }
}
