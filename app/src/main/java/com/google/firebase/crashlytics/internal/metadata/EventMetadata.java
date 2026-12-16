package com.google.firebase.crashlytics.internal.metadata;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/google/firebase/crashlytics/internal/metadata/EventMetadata;", "", "", "sessionId", "", CampaignEx.JSON_KEY_TIMESTAMP, "", "additionalCustomKeys", "<init>", "(Ljava/lang/String;JLjava/util/Map;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "c", "()J", "Ljava/util/Map;", "()Ljava/util/Map;", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EventMetadata {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f42220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f42221c;

    public EventMetadata(String r9, long r10) {
        Intrinsics.h(r9, "sessionId");
        Map r5 = null;
        this(r9, r10, r5, 4, null);
    }

    public final Map a() {
        return this.f42221c;
    }

    public final String b() {
        return this.f42219a;
    }

    public final long c() {
        return this.f42220b;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof EventMetadata) == true) goto L8;
        return false;
    L8:
        EventMetadata r9 = (EventMetadata) r8;
        if (Intrinsics.c(this.f42219a, r9.f42219a) == true) goto L12;
        return false;
    L12:
        if (this.f42220b == r9.f42220b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f42221c, r9.f42221c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.f42219a.hashCode() * 31) + Long.hashCode(this.f42220b)) * 31) + this.f42221c.hashCode();
    }

    public String toString() {
        return "EventMetadata(sessionId=" + this.f42219a + ", timestamp=" + this.f42220b + ", additionalCustomKeys=" + this.f42221c + ')';
    }

    public EventMetadata(String r3, long r4, Map r5) {
        Intrinsics.h(r3, "sessionId");
        Intrinsics.h(r5, "additionalCustomKeys");
        this.f42219a = r3;
        this.f42220b = r4;
        this.f42221c = r5;
    }

    public /* synthetic */ EventMetadata(String r3, long r4, Map r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L5;
        r5 = MapsKt.j();
    L5:
        this(r3, r4, r5);
    }
}
