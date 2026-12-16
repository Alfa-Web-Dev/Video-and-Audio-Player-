package com.simplemobiletools.commons.models;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import androidx.documentfile.provider.DocumentFile;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.simplemobiletools.commons.extensions.ContextKt;
import com.simplemobiletools.commons.extensions.Context_storageKt;
import com.simplemobiletools.commons.extensions.DocumentFileKt;
import com.simplemobiletools.commons.extensions.FileKt;
import com.simplemobiletools.commons.extensions.IntKt;
import com.simplemobiletools.commons.extensions.StringKt;
import com.simplemobiletools.commons.helpers.AlphanumericComparator;
import com.simplemobiletools.commons.helpers.ConstantsKt;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0016\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001?BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u001d\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010\u000fJ\u0017\u0010 \u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b#\u0010!J\u0017\u0010$\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b$\u0010!J\u0017\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b+\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00107\u001a\u0004\b<\u00109\"\u0004\b=\u0010;¨\u0006@"}, d2 = {"Lcom/simplemobiletools/commons/models/FileDirItem;", "", "", "path", "name", "", "isDirectory", "", "children", "", "size", "modified", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZIJJ)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "other", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/simplemobiletools/commons/models/FileDirItem;)I", CampaignEx.JSON_KEY_AD_K, "Landroid/content/Context;", "context", "countHidden", "v", "(Landroid/content/Context;Z)J", "u", "(Landroid/content/Context;Z)I", "countHiddenItems", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/Context;)J", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;)Ljava/lang/String;", "e", "d", "z", "Landroid/graphics/Point;", "w", "(Landroid/content/Context;)Landroid/graphics/Point;", "a", "Ljava/lang/String;", "t", "p", "c", "Z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", "C", "(Z)V", "I", "f", "()I", "B", "(I)V", "J", "x", "()J", ExifInterface.LONGITUDE_EAST, "(J)V", "o", "setModified", "g", "Companion", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class FileDirItem implements Comparable<FileDirItem> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Companion f78813g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f78814h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f78815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f78816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f78817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f78818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f78819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f78820f;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/simplemobiletools/commons/models/FileDirItem$Companion;", "", "<init>", "()V", "", "sorting", "I", "getSorting", "()I", "a", "(I)V", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final void a(int r3) {
            FileDirItem.a(r3);
        }

        private Companion() {
        }
    }

    static {
        f78813g = new Companion(null);
    }

    public FileDirItem(String r3, String r4, boolean r5, int r6, long r7, long r8) {
        Intrinsics.h(r3, "path");
        Intrinsics.h(r4, "name");
        this.f78815a = r3;
        this.f78816b = r4;
        this.f78817c = r5;
        this.f78818d = r6;
        this.f78819e = r7;
        this.f78820f = r8;
    }

    public static final /* synthetic */ void a(int r3) {
        f78814h = r3;
    }

    public final boolean A() {
        return this.f78817c;
    }

    public final void B(int r3) {
        this.f78818d = r3;
    }

    public final void C(boolean r3) {
        this.f78817c = r3;
    }

    public final void E(long r3) {
        this.f78819e = r3;
    }

    public int b(FileDirItem r9) {
        Intrinsics.h(r9, "other");
        boolean r3 = this.f78817c;
        if (r3 == true) goto L5;
    L7:
        int r4 = 1;
        if (r3 == false) goto L10;
    L12:
        int r5 = f78814h;
        if ((r5 & 1) == 0) goto L19;
        if ((r5 & 32768) == 0) goto L17;
        AlphanumericComparator r6 = new AlphanumericComparator();
        String r7 = this.f78816b;
        Locale r8 = Locale.ROOT;
        String r10 = r7.toLowerCase(r8);
        Intrinsics.g(r10, "toLowerCase(...)");
        String r11 = r9.f78816b.toLowerCase(r8);
        Intrinsics.g(r11, "toLowerCase(...)");
        int r12 = r6.a(r10, r11);
    L38:
        if ((f78814h & 1024) != 0) goto L40;
        return r12;
    L40:
        return r12 * (-1);
    L17:
        String r13 = this.f78816b;
        Locale r14 = Locale.ROOT;
        String r15 = r13.toLowerCase(r14);
        Intrinsics.g(r15, "toLowerCase(...)");
        String r16 = r9.f78816b.toLowerCase(r14);
        Intrinsics.g(r16, "toLowerCase(...)");
        r12 = r15.compareTo(r16);
        goto L38
    L19:
        if ((r5 & 4) == 0) goto L29;
        long r17 = this.f78819e;
        long r18 = r9.f78819e;
        if (r17 != r18) goto L24;
    L22:
        r4 = 0;
    L27:
        r12 = r4;
        goto L38
    L24:
        if (r17 > r18) goto L27;
    L26:
        r4 = -1;
        goto L27
    L29:
        if ((r5 & 2) == 0) goto L36;
        long r19 = this.f78820f;
        long r20 = r9.f78820f;
        if (r19 == r20) goto L22;
        if (r19 <= r20) goto L26;
    L36:
        String r21 = k();
        Locale r22 = Locale.ROOT;
        String r23 = r21.toLowerCase(r22);
        Intrinsics.g(r23, "toLowerCase(...)");
        String r24 = r9.k().toLowerCase(r22);
        Intrinsics.g(r24, "toLowerCase(...)");
        r12 = r23.compareTo(r24);
        goto L38
    L10:
        if (r9.f78817c == false) goto L12;
        return 1;
    L5:
        if (r9.f78817c == true) goto L7;
        return -1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(FileDirItem r3) {
        return b(r3);
    }

    public final String d(Context r3) {
        Intrinsics.h(r3, "context");
        return ContextKt.d(r3, this.f78815a);
    }

    public final String e(Context r3) {
        Intrinsics.h(r3, "context");
        return ContextKt.e(r3, this.f78815a);
    }

    public final int f() {
        return this.f78818d;
    }

    public final int h(Context r10, boolean r11) {
        Intrinsics.h(r10, "context");
        if (Context_storageKt.x(r10, this.f78815a) == false) goto L21;
        DocumentFile r12 = Context_storageKt.e(r10, this.f78815a);
        if (r12 == null) goto L19;
        DocumentFile[] r13 = r12.listFiles();
        if (r13 == null) goto L19;
        ArrayList r3 = new ArrayList();
        int r4 = r13.length;
        int r5 = 0;
    L9:
        if (r5 >= r4) goto L18;
        DocumentFile r6 = r13[r5];
        if (r11 == true) goto L15;
        String r7 = r6.getName();
        Intrinsics.e(r7);
        if (StringsKt.a0(r7, ".", false, 2, null) == false) goto L15;
    L16:
        r5 = r5 + 1;
    L15:
        r3.add(r6);
        goto L16
    L18:
        return r3.size();
    L19:
        return 0;
    L21:
        return FileKt.a(new File(this.f78815a), r11);
    }

    public final String i(Context r4) {
        Intrinsics.h(r4, "context");
        Integer r5 = ContextKt.i(r4, this.f78815a);
        if (r5 != null) goto L5;
        return null;
    L5:
        return IntKt.b(r5.intValue(), false, 1, null);
    }

    public final String k() {
        if (this.f78817c == false) goto L7;
        return this.f78816b;
    L7:
        return StringsKt.k1(this.f78815a, '.', "");
    }

    public final long l(Context r6) {
        Intrinsics.h(r6, "context");
        if (Context_storageKt.x(r6, this.f78815a) == false) goto L11;
        DocumentFile r7 = Context_storageKt.h(r6, this.f78815a);
        if (r7 != null) goto L7;
        return 0;
    L7:
        return r7.lastModified();
    L11:
        if (ConstantsKt.u() == false) goto L17;
        if (StringsKt.a0(this.f78815a, "content://", false, 2, null) == false) goto L17;
        return ContextKt.n(r6, this.f78815a);
    L17:
        return new File(this.f78815a).lastModified();
    }

    public final long o() {
        return this.f78820f;
    }

    public final String p() {
        return this.f78816b;
    }

    public final String s() {
        return StringKt.j(this.f78815a);
    }

    public final String t() {
        return this.f78815a;
    }

    public String toString() {
        return "FileDirItem(path=" + this.f78815a + ", name=" + this.f78816b + ", isDirectory=" + this.f78817c + ", children=" + this.f78818d + ", size=" + this.f78819e + ", modified=" + this.f78820f + ")";
    }

    public final int u(Context r3, boolean r4) {
        Intrinsics.h(r3, "context");
        if (Context_storageKt.x(r3, this.f78815a) == false) goto L11;
        DocumentFile r5 = Context_storageKt.e(r3, this.f78815a);
        if (r5 != null) goto L7;
        return 0;
    L7:
        return DocumentFileKt.c(r5, r4);
    L11:
        return FileKt.d(new File(this.f78815a), r4);
    }

    public final long v(Context r8, boolean r9) {
        Intrinsics.h(r8, "context");
        if (Context_storageKt.x(r8, this.f78815a) == false) goto L10;
        DocumentFile r10 = Context_storageKt.e(r8, this.f78815a);
        if (r10 != null) goto L7;
        return 0;
    L7:
        return DocumentFileKt.d(r10, r9);
    L10:
        if (ConstantsKt.u() == false) goto L19;
        if (StringsKt.a0(this.f78815a, "content://", false, 2, null) == false) goto L19;
        InputStream r11 = r8.getContentResolver().openInputStream(Uri.parse(this.f78815a));     // Catch: Exception -> L20
        if (r11 == null) goto L23;
        return r11.available();
    L23:
        return 0;
    L24:
        return 0;
    L19:
        return FileKt.e(new File(this.f78815a), r9);
    }

    public final Point w(Context r3) {
        Intrinsics.h(r3, "context");
        return ContextKt.s(r3, this.f78815a);
    }

    public final long x() {
        return this.f78819e;
    }

    public final String z(Context r3) {
        Intrinsics.h(r3, "context");
        return ContextKt.w(r3, this.f78815a);
    }

    public /* synthetic */ FileDirItem(String r9, String r10, boolean r11, int r12, long r13, long r15, int r17, DefaultConstructorMarker r18) {
        if ((r17 & 2) == 0) goto L5;
        String r3 = "";
    L6:
        int r4 = 0;
        if ((r17 & 4) == 0) goto L9;
        boolean r5 = false;
    L11:
        if ((r17 & 8) != 0) goto L15;
        r4 = r12;
    L15:
        if ((r17 & 16) == 0) goto L17;
        long r6 = 0;
    L19:
        if ((r17 & 32) == 0) goto L22;
        long r19 = 0;
    L23:
        this(r9, r3, r5, r4, r6, r19);
        return;
    L22:
        r19 = r15;
        goto L23
    L17:
        r6 = r13;
        goto L19
    L9:
        r5 = r11;
        goto L11
    L5:
        r3 = r10;
        goto L6
    }
}
