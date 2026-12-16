package com.rocks.music.chromecast.songs.model.folder;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010'\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b(\u0010)R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010*\u001a\u0004\b\u000b\u0010+\"\u0004\b,\u0010-R*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001a\u001a\u0004\b4\u0010\u0013\"\u0004\b.\u0010\u001c¨\u00065"}, d2 = {"Lcom/rocks/music/chromecast/songs/model/folder/SongFoldersDataClass;", "", "", "fileName", "folderPath", "id", "", "lastModified", "", "totalCount", "", "isDirectory", "", "Ljava/io/File;", "files", "imageUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZ[Ljava/io/File;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "c", "getId", "f", "J", "getLastModified", "()J", "setLastModified", "(J)V", "I", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "Z", "()Z", "setDirectory", "(Z)V", "g", "[Ljava/io/File;", "getFiles", "()[Ljava/io/File;", "setFiles", "([Ljava/io/File;)V", "getImageUri", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongFoldersDataClass {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f62457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f62458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f62459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f62460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f62461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f62462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private File[] f62463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f62464h;

    public SongFoldersDataClass(String r3, String r4, String r5, long r6, int r7, boolean r8, File[] r9, String r10) {
        Intrinsics.h(r3, "fileName");
        Intrinsics.h(r4, "folderPath");
        Intrinsics.h(r5, "id");
        this.f62457a = r3;
        this.f62458b = r4;
        this.f62459c = r5;
        this.f62460d = r6;
        this.f62461e = r7;
        this.f62462f = r8;
        this.f62463g = r9;
        this.f62464h = r10;
    }

    public final String a() {
        return this.f62457a;
    }

    public final String b() {
        return this.f62458b;
    }

    public final int c() {
        return this.f62461e;
    }

    public final void d(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f62457a = r3;
    }

    public final void e(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f62458b = r3;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof SongFoldersDataClass) == true) goto L8;
        return false;
    L8:
        SongFoldersDataClass r9 = (SongFoldersDataClass) r8;
        if (Intrinsics.c(this.f62457a, r9.f62457a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f62458b, r9.f62458b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f62459c, r9.f62459c) == true) goto L18;
        return false;
    L18:
        if (this.f62460d == r9.f62460d) goto L21;
        return false;
    L21:
        if (this.f62461e == r9.f62461e) goto L24;
        return false;
    L24:
        if (this.f62462f == r9.f62462f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f62463g, r9.f62463g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f62464h, r9.f62464h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    public final void f(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f62459c = r3;
    }

    public final void g(String r3) {
        this.f62464h = r3;
    }

    public final void h(int r3) {
        this.f62461e = r3;
    }

    public int hashCode() {
        int r3 = ((((((((((this.f62457a.hashCode() * 31) + this.f62458b.hashCode()) * 31) + this.f62459c.hashCode()) * 31) + Long.hashCode(this.f62460d)) * 31) + Integer.hashCode(this.f62461e)) * 31) + Boolean.hashCode(this.f62462f)) * 31;
        File[] r4 = this.f62463g;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.f62464h;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = Arrays.hashCode(r4);
        goto L6
    }

    public String toString() {
        String r3 = this.f62457a;
        int r4 = this.f62461e;
        boolean r5 = this.f62462f;
        File[] r6 = this.f62463g;
        if (r6 == null) goto L5;
        String r7 = Arrays.toString(r6);
        Intrinsics.g(r7, "toString(...)");
    L7:
        return "FolderItem(fileName='" + r3 + "', totalCount=" + r4 + ", isDirectory=" + r5 + ", files=" + r7 + ")";
    L5:
        r7 = null;
        goto L7
    }

    public /* synthetic */ SongFoldersDataClass(String r3, String r4, String r5, long r6, int r7, boolean r8, File[] r9, String r10, int r11, DefaultConstructorMarker r12) {
        if ((r11 & 1) == 0) goto L6;
        r3 = "";
    L6:
        if ((r11 & 2) == 0) goto L9;
        r4 = "";
    L9:
        if ((r11 & 4) == 0) goto L12;
        r5 = "";
    L12:
        if ((r11 & 8) == 0) goto L15;
        r6 = 0;
    L15:
        if ((r11 & 16) == 0) goto L18;
        r7 = 0;
    L18:
        if ((r11 & 32) == 0) goto L21;
        r8 = false;
    L21:
        if ((r11 & 64) == 0) goto L24;
        r9 = null;
    L24:
        if ((r11 & 128) == 0) goto L27;
        String r13 = null;
    L26:
        File[] r14 = r9;
        long r15 = r6;
        String r16 = r5;
        this(r3, r4, r16, r15, r7, r8, r14, r13);
        return;
    L27:
        r13 = r10;
        goto L26
    }
}
