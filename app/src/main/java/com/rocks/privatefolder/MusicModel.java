package com.rocks.privatefolder;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b$\u0010\u000e\"\u0004\b)\u0010!R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001c¨\u0006-"}, d2 = {"Lcom/rocks/privatefolder/MusicModel;", "Ljava/io/Serializable;", "", "id", "", "filename", "filePath", "Landroid/net/Uri;", "uri", "fileLocation", "lastModified", "<init>", "(JLjava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;J)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()J", "setId", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "n", "(Ljava/lang/String;)V", "c", "g", "d", "Landroid/net/Uri;", CampaignEx.JSON_KEY_AD_K, "()Landroid/net/Uri;", "e", CmcdData.OBJECT_TYPE_MANIFEST, "f", "j", "o", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicModel implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f73159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f73161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Uri f73162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f73163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f73164f;

    public MusicModel(long r3, String r4, String r5, Uri r6, String r7, long r8) {
        Intrinsics.h(r5, "filePath");
        this.f73159a = r3;
        this.f73160b = r4;
        this.f73161c = r5;
        this.f73162d = r6;
        this.f73163e = r7;
        this.f73164f = r8;
    }

    public final String d() {
        return this.f73163e;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MusicModel) == true) goto L8;
        return false;
    L8:
        MusicModel r9 = (MusicModel) r8;
        if (this.f73159a == r9.f73159a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f73160b, r9.f73160b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f73161c, r9.f73161c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f73162d, r9.f73162d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f73163e, r9.f73163e) == true) goto L24;
        return false;
    L24:
        if (this.f73164f == r9.f73164f) goto L26;
        return false;
    L26:
        return true;
    }

    public final String g() {
        return this.f73161c;
    }

    public final String h() {
        return this.f73160b;
    }

    public int hashCode() {
        int r3 = Long.hashCode(this.f73159a) * 31;
        String r4 = this.f73160b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (((r3 + r6) * 31) + this.f73161c.hashCode()) * 31;
        Uri r8 = this.f73162d;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.f73163e;
        if (r11 == null) goto L15;
        r5 = r11.hashCode();
    L15:
        return ((r10 + r5) * 31) + Long.hashCode(this.f73164f);
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final long i() {
        return this.f73159a;
    }

    public final long j() {
        return this.f73164f;
    }

    public final Uri k() {
        return this.f73162d;
    }

    public final void m(String r3) {
        this.f73163e = r3;
    }

    public final void n(String r3) {
        this.f73160b = r3;
    }

    public final void o(long r3) {
        this.f73164f = r3;
    }

    public String toString() {
        return "MusicModel(id=" + this.f73159a + ", filename=" + this.f73160b + ", filePath=" + this.f73161c + ", uri=" + this.f73162d + ", fileLocation=" + this.f73163e + ", lastModified=" + this.f73164f + ")";
    }

    public /* synthetic */ MusicModel(long r11, String r13, String r14, Uri r15, String r16, long r17, int r19, DefaultConstructorMarker r20) {
        if ((r19 & 16) == 0) goto L5;
        String r7 = null;
    L7:
        if ((r19 & 32) == 0) goto L9;
        long r8 = 0;
    L10:
        this(r11, r13, r14, r15, r7, r8);
        return;
    L9:
        r8 = r17;
        goto L10
    L5:
        r7 = r16;
        goto L7
    }
}
