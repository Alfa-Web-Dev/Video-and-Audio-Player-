package com.malmstein.fenster.bookmark;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u001f¨\u0006("}, d2 = {"Lcom/malmstein/fenster/bookmark/BookMarkDataItem;", "Ljava/io/Serializable;", "", "pointOfTime", "", "name", "extra1", "extra2", "extra3", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "d", "()J", "setPointOfTime", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getName", "f", "(Ljava/lang/String;)V", "c", "getExtra1", "setExtra1", "getExtra2", "setExtra2", "e", "getExtra3", "setExtra3", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookMarkDataItem implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f50380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f50381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f50382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f50383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f50384e;

    public BookMarkDataItem(long r3, String r4, String r5, String r6, String r7) {
        Intrinsics.h(r4, "name");
        this.f50380a = r3;
        this.f50381b = r4;
        this.f50382c = r5;
        this.f50383d = r6;
        this.f50384e = r7;
    }

    public final long d() {
        return this.f50380a;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof BookMarkDataItem) == true) goto L8;
        return false;
    L8:
        BookMarkDataItem r9 = (BookMarkDataItem) r8;
        if (this.f50380a == r9.f50380a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f50381b, r9.f50381b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f50382c, r9.f50382c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f50383d, r9.f50383d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f50384e, r9.f50384e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final void f(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f50381b = r3;
    }

    public final String getName() {
        return this.f50381b;
    }

    public int hashCode() {
        int r3 = ((Long.hashCode(this.f50380a) * 31) + this.f50381b.hashCode()) * 31;
        String r4 = this.f50382c;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.f50383d;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.f50384e;
        if (r11 == null) goto L15;
        r5 = r11.hashCode();
    L15:
        return r10 + r5;
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public String toString() {
        return "BookMarkDataItem(pointOfTime=" + this.f50380a + ", name=" + this.f50381b + ", extra1=" + this.f50382c + ", extra2=" + this.f50383d + ", extra3=" + this.f50384e + ")";
    }

    public /* synthetic */ BookMarkDataItem(long r3, String r4, String r5, String r6, String r7, int r8, DefaultConstructorMarker r9) {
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
