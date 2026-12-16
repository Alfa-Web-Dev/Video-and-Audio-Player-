package com.rocks.videostudio.data;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/rocks/videostudio/data/MusicTrack;", "", "", "id", "name", "path", "sha256", "", "durationSec", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;F)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "F", "()F", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicTrack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f77219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f77220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f77221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f77222e;

    public MusicTrack(String r3, String r4, String r5, String r6, float r7) {
        Intrinsics.h(r3, "id");
        Intrinsics.h(r4, "name");
        Intrinsics.h(r5, "path");
        this.f77218a = r3;
        this.f77219b = r4;
        this.f77220c = r5;
        this.f77221d = r6;
        this.f77222e = r7;
    }

    public final float a() {
        return this.f77222e;
    }

    public final String b() {
        return this.f77218a;
    }

    public final String c() {
        return this.f77219b;
    }

    public final String d() {
        return this.f77220c;
    }

    public final String e() {
        return this.f77221d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof MusicTrack) == true) goto L8;
        return false;
    L8:
        MusicTrack r6 = (MusicTrack) r5;
        if (Intrinsics.c(this.f77218a, r6.f77218a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f77219b, r6.f77219b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f77220c, r6.f77220c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f77221d, r6.f77221d) == true) goto L21;
        return false;
    L21:
        if (Float.compare(this.f77222e, r6.f77222e) == 0) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        int r3 = ((((this.f77218a.hashCode() * 31) + this.f77219b.hashCode()) * 31) + this.f77220c.hashCode()) * 31;
        String r4 = this.f77221d;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return ((r3 + r5) * 31) + Float.hashCode(this.f77222e);
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "MusicTrack(id=" + this.f77218a + ", name=" + this.f77219b + ", path=" + this.f77220c + ", sha256=" + this.f77221d + ", durationSec=" + this.f77222e + ")";
    }
}
