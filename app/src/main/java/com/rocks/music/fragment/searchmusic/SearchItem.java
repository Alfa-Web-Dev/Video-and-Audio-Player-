package com.rocks.music.fragment.searchmusic;

import android.database.Cursor;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u001a\u0010\u001bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0019\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u001bR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0019\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b(\u0010\u001bR$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010 \u001a\u0004\b\u001c\u0010\"\"\u0004\b)\u0010$R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010/\u001a\u0004\b'\u00100\"\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/rocks/music/fragment/searchmusic/SearchItem;", "", "", "adapterType", "songName", "", "songId", "songCount", "artistName", "albumId", "", "title", "Landroid/database/Cursor;", "songCursor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ZLandroid/database/Cursor;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setAdapterType", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", "setSongName", "c", "Ljava/lang/Long;", "f", "()Ljava/lang/Long;", "setSongId", "(Ljava/lang/Long;)V", "d", "setSongCount", "e", "setArtistName", "setAlbumId", "Z", CmcdData.STREAMING_FORMAT_HLS, "()Z", "setTitle", "(Z)V", "Landroid/database/Cursor;", "()Landroid/database/Cursor;", "setSongCursor", "(Landroid/database/Cursor;)V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f63606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f63607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f63608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f63609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f63610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f63611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f63612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Cursor f63613h;

    public SearchItem(String r3, String r4, Long r5, String r6, String r7, Long r8, boolean r9, Cursor r10) {
        Intrinsics.h(r3, "adapterType");
        this.f63606a = r3;
        this.f63607b = r4;
        this.f63608c = r5;
        this.f63609d = r6;
        this.f63610e = r7;
        this.f63611f = r8;
        this.f63612g = r9;
        this.f63613h = r10;
    }

    public final String a() {
        return this.f63606a;
    }

    public final Long b() {
        return this.f63611f;
    }

    public final String c() {
        return this.f63610e;
    }

    public final String d() {
        return this.f63609d;
    }

    public final Cursor e() {
        return this.f63613h;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SearchItem) == true) goto L8;
        return false;
    L8:
        SearchItem r6 = (SearchItem) r5;
        if (Intrinsics.c(this.f63606a, r6.f63606a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f63607b, r6.f63607b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f63608c, r6.f63608c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f63609d, r6.f63609d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f63610e, r6.f63610e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f63611f, r6.f63611f) == true) goto L27;
        return false;
    L27:
        if (this.f63612g == r6.f63612g) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f63613h, r6.f63613h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    public final Long f() {
        return this.f63608c;
    }

    public final String g() {
        return this.f63607b;
    }

    public final boolean h() {
        return this.f63612g;
    }

    public int hashCode() {
        int r3 = this.f63606a.hashCode() * 31;
        String r4 = this.f63607b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        Long r8 = this.f63608c;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.f63609d;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        String r14 = this.f63610e;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 + r15) * 31;
        Long r17 = this.f63611f;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = (((r16 + r18) * 31) + Boolean.hashCode(this.f63612g)) * 31;
        Cursor r20 = this.f63613h;
        if (r20 == null) goto L27;
        r5 = r20.hashCode();
    L27:
        return r19 + r5;
    L21:
        r18 = r17.hashCode();
        goto L22
    L17:
        r15 = r14.hashCode();
        goto L18
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public String toString() {
        return "SearchItem(adapterType=" + this.f63606a + ", songName=" + this.f63607b + ", songId=" + this.f63608c + ", songCount=" + this.f63609d + ", artistName=" + this.f63610e + ", albumId=" + this.f63611f + ", title=" + this.f63612g + ", songCursor=" + this.f63613h + ")";
    }
}
