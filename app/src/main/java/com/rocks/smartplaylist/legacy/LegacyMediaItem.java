package com.rocks.smartplaylist.legacy;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.cast.MediaTrack;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b\u001c\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u0011R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u0019\u0010\u001f¨\u0006&"}, d2 = {"Lcom/rocks/smartplaylist/legacy/LegacyMediaItem;", "", "", "filePath", "", "mediaId", "title", MediaTrack.ROLE_SUBTITLE, "durationMs", "sizeBytes", "albumId", "resolution", "lastPlayedDuration", "addedAt", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JJJLjava/lang/String;JJ)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "f", "()J", "c", "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "e", CmcdData.STREAMING_FORMAT_HLS, "g", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LegacyMediaItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f73335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f73336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f73337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f73338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f73339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f73340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f73341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f73342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f73343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f73344j;

    public LegacyMediaItem(String r3, long r4, String r5, String r6, long r7, long r9, long r11, String r13, long r14, long r16) {
        Intrinsics.h(r3, "filePath");
        this.f73335a = r3;
        this.f73336b = r4;
        this.f73337c = r5;
        this.f73338d = r6;
        this.f73339e = r7;
        this.f73340f = r9;
        this.f73341g = r11;
        this.f73342h = r13;
        this.f73343i = r14;
        this.f73344j = r16;
    }

    public final long a() {
        return this.f73344j;
    }

    public final long b() {
        return this.f73341g;
    }

    public final long c() {
        return this.f73339e;
    }

    public final String d() {
        return this.f73335a;
    }

    public final long e() {
        return this.f73343i;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof LegacyMediaItem) == true) goto L8;
        return false;
    L8:
        LegacyMediaItem r9 = (LegacyMediaItem) r8;
        if (Intrinsics.c(this.f73335a, r9.f73335a) == true) goto L12;
        return false;
    L12:
        if (this.f73336b == r9.f73336b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f73337c, r9.f73337c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f73338d, r9.f73338d) == true) goto L21;
        return false;
    L21:
        if (this.f73339e == r9.f73339e) goto L24;
        return false;
    L24:
        if (this.f73340f == r9.f73340f) goto L27;
        return false;
    L27:
        if (this.f73341g == r9.f73341g) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f73342h, r9.f73342h) == true) goto L33;
        return false;
    L33:
        if (this.f73343i == r9.f73343i) goto L36;
        return false;
    L36:
        if (this.f73344j == r9.f73344j) goto L38;
        return false;
    L38:
        return true;
    }

    public final long f() {
        return this.f73336b;
    }

    public final String g() {
        return this.f73342h;
    }

    public final long h() {
        return this.f73340f;
    }

    public int hashCode() {
        int r3 = ((this.f73335a.hashCode() * 31) + Long.hashCode(this.f73336b)) * 31;
        String r4 = this.f73337c;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.f73338d;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (((((((r7 + r9) * 31) + Long.hashCode(this.f73339e)) * 31) + Long.hashCode(this.f73340f)) * 31) + Long.hashCode(this.f73341g)) * 31;
        String r11 = this.f73342h;
        if (r11 == null) goto L15;
        r5 = r11.hashCode();
    L15:
        return ((((r10 + r5) * 31) + Long.hashCode(this.f73343i)) * 31) + Long.hashCode(this.f73344j);
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String i() {
        return this.f73338d;
    }

    public final String j() {
        return this.f73337c;
    }

    public String toString() {
        return "LegacyMediaItem(filePath=" + this.f73335a + ", mediaId=" + this.f73336b + ", title=" + this.f73337c + ", subtitle=" + this.f73338d + ", durationMs=" + this.f73339e + ", sizeBytes=" + this.f73340f + ", albumId=" + this.f73341g + ", resolution=" + this.f73342h + ", lastPlayedDuration=" + this.f73343i + ", addedAt=" + this.f73344j + ")";
    }
}
