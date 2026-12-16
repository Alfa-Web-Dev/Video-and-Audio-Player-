package com.inmobi.media;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3409zb {
    public static final ContentValues a(C3185qb r3) {
        Intrinsics.h(r3, "<this>");
        ContentValues r4 = new ContentValues();
        r4.put("filename", r3.f49068a);
        r4.put("saveTimestamp", Long.valueOf(r3.f49069b));
        r4.put("retryCount", Integer.valueOf(r3.f49070c));
        r4.put("lastRetryTimestamp", Long.valueOf(r3.f49071d));
        r4.put("checkpoints", Integer.valueOf(r3.f49073f));
        r4.put("hasLoggerFinished", Integer.valueOf(r3.f49072e ? 1 : 0));
        return r4;
    }

    public static final C3185qb a(ContentValues r10) {
        Intrinsics.h(r10, "<this>");
        String r3 = r10.getAsString("filename");
        Intrinsics.g(r3, "getAsString(...)");
        Long r4 = r10.getAsLong("saveTimestamp");
        Intrinsics.g(r4, "getAsLong(...)");
        long r5 = r4.longValue();
        Integer r6 = r10.getAsInteger("retryCount");
        Intrinsics.g(r6, "getAsInteger(...)");
        int r7 = r6.intValue();
        Long r8 = r10.getAsLong("lastRetryTimestamp");
        Intrinsics.g(r8, "getAsLong(...)");
        long r9 = r8.longValue();
        Integer r11 = r10.getAsInteger("checkpoints");
        Intrinsics.g(r11, "getAsInteger(...)");
        int r12 = r11.intValue();
        Integer r13 = r10.getAsInteger("hasLoggerFinished");
        if (r13 == null) goto L8;
        boolean r14 = true;
        if (r13.intValue() != 1) goto L8;
    L10:
        return new C3185qb(r3, r5, r7, r9, r14, r12);
    L8:
        r14 = false;
        goto L10
    }
}
