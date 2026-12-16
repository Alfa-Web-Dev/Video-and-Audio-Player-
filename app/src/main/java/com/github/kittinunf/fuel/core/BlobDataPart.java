package com.github.kittinunf.fuel.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\f\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001%J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0004R\u0017\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0018\u0010\u0007R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0010\u0010\u001dR\u001a\u0010 \u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b\u0014\u0010\u0007R\u001a\u0010#\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010\u0007¨\u0006&"}, d2 = {"Lcom/github/kittinunf/fuel/core/BlobDataPart;", "Lcom/github/kittinunf/fuel/core/DataPart;", "Ljava/io/InputStream;", "d", "()Ljava/io/InputStream;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/io/InputStream;", "getInputStream", "inputStream", "c", "Ljava/lang/String;", "getName", "name", "getFilename", "filename", "", "e", "Ljava/lang/Long;", "()Ljava/lang/Long;", "contentLength", "f", DataTypes.OBJ_CONTENT_TYPE, "g", "a", "contentDisposition", CmcdData.STREAMING_FORMAT_HLS, "Companion", "fuel"}, k = 1, mv = {1, 4, 0})
public final class BlobDataPart extends DataPart {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Companion f32158h = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InputStream f32159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f32160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f32161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f32162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f32163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f32164g;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/github/kittinunf/fuel/core/BlobDataPart$Companion;", "", "<init>", "()V", "fuel"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }
    }

    static {
        f32158h = new Companion(null);
    }

    @Override // com.github.kittinunf.fuel.core.DataPart
    public String a() {
        return this.f32164g;
    }

    @Override // com.github.kittinunf.fuel.core.DataPart
    public Long b() {
        return this.f32162e;
    }

    @Override // com.github.kittinunf.fuel.core.DataPart
    public String c() {
        return this.f32163f;
    }

    @Override // com.github.kittinunf.fuel.core.DataPart
    public InputStream d() {
        return this.f32159b;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L4;
        return true;
    L4:
        if ((r3 instanceof BlobDataPart) == false) goto L18;
        BlobDataPart r4 = (BlobDataPart) r3;
        if (Intrinsics.c(this.f32159b, r4.f32159b) == true) goto L8;
        return false;
    L8:
        if (Intrinsics.c(this.f32160c, r4.f32160c) == true) goto L10;
        return false;
    L10:
        if (Intrinsics.c(this.f32161d, r4.f32161d) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(b(), r4.b()) == true) goto L14;
        return false;
    L14:
        if (Intrinsics.c(c(), r4.c()) == true) goto L16;
        return false;
    L16:
        if (Intrinsics.c(a(), r4.a()) == true) goto L28;
        return false;
    L28:
        return true;
    L18:
        return false;
    }

    public int hashCode() {
        InputStream r3 = this.f32159b;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = r5 * 31;
        String r7 = this.f32160c;
        if (r7 == null) goto L9;
        int r8 = r7.hashCode();
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f32161d;
        if (r10 == null) goto L13;
        int r11 = r10.hashCode();
    L14:
        int r12 = (r9 + r11) * 31;
        Long r13 = b();
        if (r13 == null) goto L17;
        int r14 = r13.hashCode();
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = c();
        if (r16 == null) goto L21;
        int r17 = r16.hashCode();
    L22:
        int r18 = (r15 + r17) * 31;
        String r19 = a();
        if (r19 == null) goto L26;
        r4 = r19.hashCode();
    L26:
        return r18 + r4;
    L21:
        r17 = 0;
        goto L22
    L17:
        r14 = 0;
        goto L18
    L13:
        r11 = 0;
        goto L14
    L9:
        r8 = 0;
        goto L10
    L5:
        r5 = 0;
        goto L6
    }

    public String toString() {
        return "BlobDataPart(inputStream=" + this.f32159b + ", name=" + this.f32160c + ", filename=" + this.f32161d + ", contentLength=" + b() + ", contentType=" + c() + ", contentDisposition=" + a() + ")";
    }
}
