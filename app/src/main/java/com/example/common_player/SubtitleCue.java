package com.example.common_player;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/example/common_player/SubtitleCue;", "", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "start", "end", "text", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/example/common_player/SubtitleCue;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "d", "c", "e", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubtitleCue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28177d;

    public SubtitleCue(int r3, String r4, String r5, String r6) {
        Intrinsics.h(r4, "start");
        Intrinsics.h(r5, "end");
        Intrinsics.h(r6, "text");
        this.f28174a = r3;
        this.f28175b = r4;
        this.f28176c = r5;
        this.f28177d = r6;
    }

    public static /* synthetic */ SubtitleCue b(SubtitleCue r3, int r4, String r5, String r6, String r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r4 = r3.f28174a;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = r3.f28175b;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r6 = r3.f28176c;
    L12:
        if ((r8 & 8) == 0) goto L15;
        r7 = r3.f28177d;
    L15:
        return r3.a(r4, r5, r6, r7);
    }

    public final SubtitleCue a(int r3, String r4, String r5, String r6) {
        Intrinsics.h(r4, "start");
        Intrinsics.h(r5, "end");
        Intrinsics.h(r6, "text");
        return new SubtitleCue(r3, r4, r5, r6);
    }

    public final String c() {
        return this.f28176c;
    }

    public final String d() {
        return this.f28175b;
    }

    public final String e() {
        return this.f28177d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SubtitleCue) == true) goto L8;
        return false;
    L8:
        SubtitleCue r6 = (SubtitleCue) r5;
        if (this.f28174a == r6.f28174a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f28175b, r6.f28175b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f28176c, r6.f28176c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f28177d, r6.f28177d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f28174a) * 31) + this.f28175b.hashCode()) * 31) + this.f28176c.hashCode()) * 31) + this.f28177d.hashCode();
    }

    public String toString() {
        return "SubtitleCue(index=" + this.f28174a + ", start=" + this.f28175b + ", end=" + this.f28176c + ", text=" + this.f28177d + ")";
    }
}
