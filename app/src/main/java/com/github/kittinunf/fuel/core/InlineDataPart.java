package com.github.kittinunf.fuel.core;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0016\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0007R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0007R\u001a\u0010\u001a\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0014\u0010\u0007R\u001a\u0010\u001d\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0007R\u0014\u0010 \u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u001f¨\u0006!"}, d2 = {"Lcom/github/kittinunf/fuel/core/InlineDataPart;", "Lcom/github/kittinunf/fuel/core/DataPart;", "Ljava/io/ByteArrayInputStream;", "e", "()Ljava/io/ByteArrayInputStream;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getContent", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "c", "getName", "name", "d", "getFilename", "filename", DataTypes.OBJ_CONTENT_TYPE, "f", "a", "contentDisposition", "", "()Ljava/lang/Long;", "contentLength", "fuel"}, k = 1, mv = {1, 4, 0})
public final class InlineDataPart extends DataPart {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f32266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f32267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f32268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f32269f;

    @Override // com.github.kittinunf.fuel.core.DataPart
    public String a() {
        return this.f32269f;
    }

    @Override // com.github.kittinunf.fuel.core.DataPart
    public Long b() {
        String r3 = this.f32265b;
        Charset r4 = Charsets.f90872b;
        if (r3 == null) goto L7;
        byte[] r5 = r3.getBytes(r4);
        Intrinsics.g(r5, "(this as java.lang.String).getBytes(charset)");
        return Long.valueOf(r5.length);
    L7:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    @Override // com.github.kittinunf.fuel.core.DataPart
    public String c() {
        return this.f32268e;
    }

    @Override // com.github.kittinunf.fuel.core.DataPart
    public /* bridge */ /* synthetic */ InputStream d() {
        return e();
    }

    public ByteArrayInputStream e() {
        String r3 = this.f32265b;
        Charset r4 = Charsets.f90872b;
        if (r3 == null) goto L7;
        byte[] r5 = r3.getBytes(r4);
        Intrinsics.g(r5, "(this as java.lang.String).getBytes(charset)");
        return new ByteArrayInputStream(r5);
    L7:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L4;
        return true;
    L4:
        if ((r3 instanceof InlineDataPart) == false) goto L16;
        InlineDataPart r4 = (InlineDataPart) r3;
        if (Intrinsics.c(this.f32265b, r4.f32265b) == true) goto L8;
        return false;
    L8:
        if (Intrinsics.c(this.f32266c, r4.f32266c) == true) goto L10;
        return false;
    L10:
        if (Intrinsics.c(this.f32267d, r4.f32267d) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(c(), r4.c()) == true) goto L14;
        return false;
    L14:
        if (Intrinsics.c(a(), r4.a()) == true) goto L25;
        return false;
    L25:
        return true;
    L16:
        return false;
    }

    public int hashCode() {
        String r3 = this.f32265b;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = r5 * 31;
        String r7 = this.f32266c;
        if (r7 == null) goto L9;
        int r8 = r7.hashCode();
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f32267d;
        if (r10 == null) goto L13;
        int r11 = r10.hashCode();
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = c();
        if (r13 == null) goto L17;
        int r14 = r13.hashCode();
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = a();
        if (r16 == null) goto L22;
        r4 = r16.hashCode();
    L22:
        return r15 + r4;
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
        return "InlineDataPart(content=" + this.f32265b + ", name=" + this.f32266c + ", filename=" + this.f32267d + ", contentType=" + c() + ", contentDisposition=" + a() + ")";
    }
}
