package com.rocks.themelibrary.statussaver;

import androidx.room.Entity;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Entity
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/rocks/themelibrary/statussaver/StatusFavouriteEntity;", "", "", "path", "", "favouritedAt", "extraString1", "extraString2", "extraString3", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "d", "()J", "c", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StatusFavouriteEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f76475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f76476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f76477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f76478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f76479e;

    public StatusFavouriteEntity(String r3, long r4, String r5, String r6, String r7) {
        Intrinsics.h(r3, "path");
        Intrinsics.h(r5, "extraString1");
        Intrinsics.h(r6, "extraString2");
        Intrinsics.h(r7, "extraString3");
        this.f76475a = r3;
        this.f76476b = r4;
        this.f76477c = r5;
        this.f76478d = r6;
        this.f76479e = r7;
    }

    public final String a() {
        return this.f76477c;
    }

    public final String b() {
        return this.f76478d;
    }

    public final String c() {
        return this.f76479e;
    }

    public final long d() {
        return this.f76476b;
    }

    public final String e() {
        return this.f76475a;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof StatusFavouriteEntity) == true) goto L8;
        return false;
    L8:
        StatusFavouriteEntity r9 = (StatusFavouriteEntity) r8;
        if (Intrinsics.c(this.f76475a, r9.f76475a) == true) goto L12;
        return false;
    L12:
        if (this.f76476b == r9.f76476b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f76477c, r9.f76477c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f76478d, r9.f76478d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f76479e, r9.f76479e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.f76475a.hashCode() * 31) + Long.hashCode(this.f76476b)) * 31) + this.f76477c.hashCode()) * 31) + this.f76478d.hashCode()) * 31) + this.f76479e.hashCode();
    }

    public String toString() {
        return "StatusFavouriteEntity(path=" + this.f76475a + ", favouritedAt=" + this.f76476b + ", extraString1=" + this.f76477c + ", extraString2=" + this.f76478d + ", extraString3=" + this.f76479e + ")";
    }

    public /* synthetic */ StatusFavouriteEntity(String r3, long r4, String r5, String r6, String r7, int r8, DefaultConstructorMarker r9) {
        if ((r8 & 4) == 0) goto L6;
        r5 = "";
    L6:
        if ((r8 & 8) == 0) goto L9;
        r6 = "";
    L9:
        if ((r8 & 16) == 0) goto L12;
        String r10 = "";
    L11:
        String r11 = r6;
        this(r3, r4, r5, r11, r10);
        return;
    L12:
        r10 = r7;
        goto L11
    }
}
