package com.rocks.music.folder;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0016\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0016\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0007\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010\b¨\u0006#"}, d2 = {"Lcom/rocks/music/folder/FolderItem;", "", "<init>", "()V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/String;", "fileName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "folderPath", "c", "id", "", "d", "I", "totalcount", "", "e", "Z", "isDirectory", "()Z", "setDirectory", "(Z)V", "", "Ljava/io/File;", "f", "[Ljava/io/File;", "()[Ljava/io/File;", "setFiles", "([Ljava/io/File;)V", "files", "g", "imageUri", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FolderItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f63140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f63141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f63142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f63144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File[] f63145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f63146g;

    public FolderItem() {
        this.f63140a = "";
        this.f63141b = "";
        this.f63142c = "";
        this.f63145f = new File[0];
    }

    public final File[] a() {
        return this.f63145f;
    }

    public String toString() {
        String r3 = this.f63140a;
        int r4 = this.f63143d;
        boolean r5 = this.f63144e;
        String r6 = Arrays.toString(this.f63145f);
        Intrinsics.g(r6, "toString(...)");
        return "FolderItem{fileName='" + r3 + "', totalcount=" + r4 + ", isDirectory=" + r5 + ", files=" + r6 + "}";
    }
}
