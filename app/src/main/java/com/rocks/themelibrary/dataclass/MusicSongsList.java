package com.rocks.themelibrary.dataclass;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/rocks/themelibrary/dataclass/MusicSongsList;", "", "", "id", "", "artist", "album", "title", "filePath", "albumId", "artistId", "Landroid/net/Uri;", "thubnail", "", "Duration", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Landroid/net/Uri;Ljava/lang/Integer;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "getId", "()Ljava/lang/Long;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getArtist", "c", "getAlbum", "d", "getTitle", "e", "getFilePath", "f", "getAlbumId", "g", "getArtistId", CmcdData.STREAMING_FORMAT_HLS, "Landroid/net/Uri;", "getThubnail", "()Landroid/net/Uri;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/Integer;", "getDuration", "()Ljava/lang/Integer;", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicSongsList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f75936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f75937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f75938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f75939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f75940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Long f75941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Long f75942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Uri f75943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Integer f75944i;

    public MusicSongsList(Long r3, String r4, String r5, String r6, String r7, Long r8, Long r9, Uri r10, Integer r11) {
        this.f75936a = r3;
        this.f75937b = r4;
        this.f75938c = r5;
        this.f75939d = r6;
        this.f75940e = r7;
        this.f75941f = r8;
        this.f75942g = r9;
        this.f75943h = r10;
        this.f75944i = r11;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof MusicSongsList) == true) goto L8;
        return false;
    L8:
        MusicSongsList r6 = (MusicSongsList) r5;
        if (Intrinsics.c(this.f75936a, r6.f75936a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f75937b, r6.f75937b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f75938c, r6.f75938c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f75939d, r6.f75939d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f75940e, r6.f75940e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f75941f, r6.f75941f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f75942g, r6.f75942g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f75943h, r6.f75943h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f75944i, r6.f75944i) == true) goto L35;
        return false;
    L35:
        return true;
    }

    public int hashCode() {
        Long r3 = this.f75936a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f75937b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f75938c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.f75939d;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.f75940e;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        Long r19 = this.f75941f;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 + r20) * 31;
        Long r22 = this.f75942g;
        if (r22 != null) goto L29;
        int r23 = 0;
    L30:
        int r24 = (r21 + r23) * 31;
        Uri r25 = this.f75943h;
        if (r25 != null) goto L33;
        int r26 = 0;
    L34:
        int r27 = (r24 + r26) * 31;
        Integer r28 = this.f75944i;
        if (r28 == null) goto L39;
        r4 = r28.hashCode();
    L39:
        return r27 + r4;
    L33:
        r26 = r25.hashCode();
        goto L34
    L29:
        r23 = r22.hashCode();
        goto L30
    L25:
        r20 = r19.hashCode();
        goto L26
    L21:
        r17 = r16.hashCode();
        goto L22
    L17:
        r14 = r13.hashCode();
        goto L18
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
        return "MusicSongsList(id=" + this.f75936a + ", artist=" + this.f75937b + ", album=" + this.f75938c + ", title=" + this.f75939d + ", filePath=" + this.f75940e + ", albumId=" + this.f75941f + ", artistId=" + this.f75942g + ", thubnail=" + this.f75943h + ", Duration=" + this.f75944i + ")";
    }
}
