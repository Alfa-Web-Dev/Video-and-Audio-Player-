package com.example.asd_cleaner.whatsapphub.move;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.photosgallery.mediadatastore.MediaStoreData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b \u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\u001f\u0010\"R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010\u0011R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b\u0019\u0010\"R\u0011\u0010(\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010)\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b%\u0010'R\u0011\u0010*\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b#\u0010'¨\u0006+"}, d2 = {"Lcom/example/asd_cleaner/whatsapphub/move/FolderItem;", "", "Landroid/net/Uri;", "uri", "", "name", "mimeType", "", "sizeLong", "date", "dateModifiedSeconds", "<init>", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;J)V", "Lcom/rocks/photosgallery/mediadatastore/MediaStoreData;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/rocks/photosgallery/mediadatastore/MediaStoreData;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "d", "()Landroid/net/Uri;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "getMimeType", "J", "()J", "e", "getDate", "f", "g", "()Z", "isVideo", "isImage", "isAudio", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FolderItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f27690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f27692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f27693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f27694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f27695f;

    public FolderItem(Uri r3, String r4, String r5, long r6, String r7, long r8) {
        Intrinsics.h(r3, "uri");
        Intrinsics.h(r4, "name");
        Intrinsics.h(r5, "mimeType");
        Intrinsics.h(r7, "date");
        this.f27690a = r3;
        this.f27691b = r4;
        this.f27692c = r5;
        this.f27693d = r6;
        this.f27694e = r7;
        this.f27695f = r8;
    }

    public final long a() {
        return this.f27695f;
    }

    public final String b() {
        return this.f27691b;
    }

    public final long c() {
        return this.f27693d;
    }

    public final Uri d() {
        return this.f27690a;
    }

    public final boolean e() {
        return StringsKt.a0(this.f27692c, "audio/", false, 2, null);
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof FolderItem) == true) goto L8;
        return false;
    L8:
        FolderItem r9 = (FolderItem) r8;
        if (Intrinsics.c(this.f27690a, r9.f27690a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f27691b, r9.f27691b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f27692c, r9.f27692c) == true) goto L18;
        return false;
    L18:
        if (this.f27693d == r9.f27693d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f27694e, r9.f27694e) == true) goto L24;
        return false;
    L24:
        if (this.f27695f == r9.f27695f) goto L26;
        return false;
    L26:
        return true;
    }

    public final boolean f() {
        return StringsKt.a0(this.f27692c, "image/", false, 2, null);
    }

    public final boolean g() {
        return StringsKt.a0(this.f27692c, "video/", false, 2, null);
    }

    public final MediaStoreData h() {
        return new MediaStoreData(0, this.f27690a.toString(), this.f27693d, null, 0, 0, 0, this.f27694e, "", this.f27691b, this.f27690a.toString());
    }

    public int hashCode() {
        return (((((((((this.f27690a.hashCode() * 31) + this.f27691b.hashCode()) * 31) + this.f27692c.hashCode()) * 31) + Long.hashCode(this.f27693d)) * 31) + this.f27694e.hashCode()) * 31) + Long.hashCode(this.f27695f);
    }

    public String toString() {
        return "FolderItem(uri=" + this.f27690a + ", name=" + this.f27691b + ", mimeType=" + this.f27692c + ", sizeLong=" + this.f27693d + ", date=" + this.f27694e + ", dateModifiedSeconds=" + this.f27695f + ")";
    }
}
