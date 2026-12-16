package com.rocks.smartplaylist.legacy;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/rocks/smartplaylist/legacy/LegacyPlaylist;", "", "", "name", "coverPath", "", "itemCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "I", "getItemCount", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LegacyPlaylist {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f73345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f73346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f73347c;

    public LegacyPlaylist(String r3, String r4, int r5) {
        Intrinsics.h(r3, "name");
        this.f73345a = r3;
        this.f73346b = r4;
        this.f73347c = r5;
    }

    public final String a() {
        return this.f73346b;
    }

    public final String b() {
        return this.f73345a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof LegacyPlaylist) == true) goto L8;
        return false;
    L8:
        LegacyPlaylist r6 = (LegacyPlaylist) r5;
        if (Intrinsics.c(this.f73345a, r6.f73345a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f73346b, r6.f73346b) == true) goto L15;
        return false;
    L15:
        if (this.f73347c == r6.f73347c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r3 = this.f73345a.hashCode() * 31;
        String r4 = this.f73346b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return ((r3 + r5) * 31) + Integer.hashCode(this.f73347c);
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "LegacyPlaylist(name=" + this.f73345a + ", coverPath=" + this.f73346b + ", itemCount=" + this.f73347c + ")";
    }
}
