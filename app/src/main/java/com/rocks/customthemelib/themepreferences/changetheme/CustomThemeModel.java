package com.rocks.customthemelib.themepreferences.changetheme;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001f\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006\""}, d2 = {"Lcom/rocks/customthemelib/themepreferences/changetheme/CustomThemeModel;", "Ljava/io/Serializable;", "<init>", "()V", "Landroid/content/Context;", "context", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;)V", "", "a", "I", "d", "()I", "j", "(I)V", "mBlueProgress", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", CampaignEx.JSON_KEY_AD_K, "mOpacityProgress", "", "c", "Ljava/lang/String;", "getSavedThemeFilePath", "()Ljava/lang/String;", "n", "(Ljava/lang/String;)V", "savedThemeFilePath", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_MANIFEST, "originalPath", "e", "Companion", "customthemelib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomThemeModel implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f60812e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f60813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f60814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f60815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f60816d;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/rocks/customthemelib/themepreferences/changetheme/CustomThemeModel$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/rocks/customthemelib/themepreferences/changetheme/CustomThemeModel;", "a", "(Landroid/content/Context;)Lcom/rocks/customthemelib/themepreferences/changetheme/CustomThemeModel;", "customthemelib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final CustomThemeModel a(Context r5) {
            CustomThemeModel r3 = new CustomThemeModel();
            if (r5 == null) goto L5;
            File r6 = r5.getFilesDir();
        L6:
            File r4 = new File(r6, "themeData.dat");
            if (r4.exists() == true) goto L24;
        L21:
            return r3;
        L24:
            FileInputStream r7 = new FileInputStream(r4);     // Catch: IOException -> L15 ClassNotFoundException -> L17
            ObjectInputStream r8 = new ObjectInputStream(r7);     // Catch: IOException -> L15 ClassNotFoundException -> L17
            Object r9 = r8.readObject();     // Catch: IOException -> L15 ClassNotFoundException -> L17
            Intrinsics.f(r9, "null cannot be cast to non-null type com.rocks.customthemelib.themepreferences.changetheme.CustomThemeModel");     // Catch: IOException -> L15 ClassNotFoundException -> L17
            CustomThemeModel r10 = (CustomThemeModel) r9;     // Catch: IOException -> L15 ClassNotFoundException -> L17
            r8.close();     // Catch: IOException -> L11 ClassNotFoundException -> L13
            r7.close();     // Catch: IOException -> L11 ClassNotFoundException -> L13
            return r10;
        L11:
            e = e;
            r3 = r10;
        L19:
            e.printStackTrace();
        L13:
            e = e;
            r3 = r10;
        L20:
            e.printStackTrace();
            goto L21
        L15:
            e = e;
        L17:
            e = e;
            goto L20
        L5:
            r6 = null;
            goto L6
        }

        private Companion() {
        }
    }

    static {
        f60812e = new Companion(null);
    }

    public CustomThemeModel() {
        this.f60815c = "";
        this.f60816d = "";
    }

    public final int d() {
        return this.f60813a;
    }

    public final int g() {
        return this.f60814b;
    }

    public final String h() {
        return this.f60816d;
    }

    public final void i(Context r3) {
    L5:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (r3 == null) goto L7;
        File r4 = r3.getFilesDir();     // Catch: IOException -> L5
    L8:
        FileOutputStream r5 = new FileOutputStream(new File(r4, "themeData.dat"));     // Catch: IOException -> L5
        ObjectOutputStream r6 = new ObjectOutputStream(r5);     // Catch: IOException -> L5
        r6.writeObject(this);     // Catch: IOException -> L5
        r6.close();     // Catch: IOException -> L5
        r5.close();     // Catch: IOException -> L5
        return;
    L7:
        r4 = null;
        goto L8
    }

    public final void j(int r3) {
        this.f60813a = r3;
    }

    public final void k(int r3) {
        this.f60814b = r3;
    }

    public final void m(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f60816d = r3;
    }

    public final void n(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f60815c = r3;
    }
}
