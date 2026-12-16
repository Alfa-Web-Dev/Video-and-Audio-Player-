package com.rocks.music.trash;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010\"R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010\u001b\"\u0004\b.\u0010\u001dR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010\u000f\"\u0004\b/\u0010\"¨\u00060"}, d2 = {"Lcom/rocks/music/trash/TrashModel;", "Ljava/io/Serializable;", "", "id", "", "filename", "filePath", "Landroid/net/Uri;", "uri", "fileLocation", "lastModified", "date", "<init>", "(JLjava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;JLjava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()J", "setId", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "setFilename", "(Ljava/lang/String;)V", "c", "g", "d", "Landroid/net/Uri;", "j", "()Landroid/net/Uri;", "e", "getFileLocation", "setFileLocation", "f", "getLastModified", "setLastModified", "setDate", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TrashModel implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f69025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f69026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f69027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Uri f69028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f69029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f69030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f69031g;

    public TrashModel(long r3, String r4, String r5, Uri r6, String r7, long r8, String r10) {
        Intrinsics.h(r5, "filePath");
        Intrinsics.h(r10, "date");
        this.f69025a = r3;
        this.f69026b = r4;
        this.f69027c = r5;
        this.f69028d = r6;
        this.f69029e = r7;
        this.f69030f = r8;
        this.f69031g = r10;
    }

    public final String d() {
        return this.f69031g;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof TrashModel) == true) goto L8;
        return false;
    L8:
        TrashModel r9 = (TrashModel) r8;
        if (this.f69025a == r9.f69025a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f69026b, r9.f69026b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f69027c, r9.f69027c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f69028d, r9.f69028d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f69029e, r9.f69029e) == true) goto L24;
        return false;
    L24:
        if (this.f69030f == r9.f69030f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f69031g, r9.f69031g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public final String g() {
        return this.f69027c;
    }

    public final String h() {
        return this.f69026b;
    }

    public int hashCode() {
        int r3 = Long.hashCode(this.f69025a) * 31;
        String r4 = this.f69026b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (((r3 + r6) * 31) + this.f69027c.hashCode()) * 31;
        Uri r8 = this.f69028d;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.f69029e;
        if (r11 == null) goto L15;
        r5 = r11.hashCode();
    L15:
        return ((((r10 + r5) * 31) + Long.hashCode(this.f69030f)) * 31) + this.f69031g.hashCode();
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final long i() {
        return this.f69025a;
    }

    public final Uri j() {
        return this.f69028d;
    }

    public String toString() {
        return "TrashModel(id=" + this.f69025a + ", filename=" + this.f69026b + ", filePath=" + this.f69027c + ", uri=" + this.f69028d + ", fileLocation=" + this.f69029e + ", lastModified=" + this.f69030f + ", date=" + this.f69031g + ")";
    }
}
