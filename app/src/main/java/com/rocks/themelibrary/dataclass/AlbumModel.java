package com.rocks.themelibrary.dataclass;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0004\"\u0004\b\u0017\u0010\u0018R$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0004\"\u0004\b\u001c\u0010\u0018R$\u0010$\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/rocks/themelibrary/dataclass/AlbumModel;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "a", "Ljava/lang/Long;", "getAlbumid", "()Ljava/lang/Long;", "setAlbumid", "(Ljava/lang/Long;)V", "albumid", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getAlbumname", "setAlbumname", "(Ljava/lang/String;)V", "albumname", "c", "getArtist", "setArtist", "artist", "d", "Ljava/lang/Integer;", "getSongcount", "()Ljava/lang/Integer;", "setSongcount", "(Ljava/lang/Integer;)V", "songcount", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlbumModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f75932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f75933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f75934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f75935d;

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AlbumModel) == true) goto L8;
        return false;
    L8:
        AlbumModel r6 = (AlbumModel) r5;
        if (Intrinsics.c(this.f75932a, r6.f75932a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f75933b, r6.f75933b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f75934c, r6.f75934c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f75935d, r6.f75935d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        Long r3 = this.f75932a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f75933b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f75934c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        Integer r13 = this.f75935d;
        if (r13 == null) goto L19;
        r4 = r13.hashCode();
    L19:
        return r12 + r4;
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "AlbumModel(albumid=" + this.f75932a + ", albumname=" + this.f75933b + ", artist=" + this.f75934c + ", songcount=" + this.f75935d + ")";
    }
}
