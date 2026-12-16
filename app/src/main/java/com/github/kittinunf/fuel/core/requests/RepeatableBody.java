package com.github.kittinunf.fuel.core.requests;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.github.kittinunf.fuel.core.Body;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010&\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\"\u0010\u0002\u001a\u00020\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0004¨\u0006+"}, d2 = {"Lcom/github/kittinunf/fuel/core/requests/RepeatableBody;", "Lcom/github/kittinunf/fuel/core/Body;", "body", "<init>", "(Lcom/github/kittinunf/fuel/core/Body;)V", "Ljava/io/OutputStream;", "outputStream", "", "writeTo", "(Ljava/io/OutputStream;)J", "", "toByteArray", "()[B", "Ljava/io/InputStream;", "a", "()Ljava/io/InputStream;", "", "isEmpty", "()Z", "d", "", DataTypes.OBJ_CONTENT_TYPE, "c", "(Ljava/lang/String;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/github/kittinunf/fuel/core/requests/RepeatableBody;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getLength", "()Ljava/lang/Long;", "length", "Lcom/github/kittinunf/fuel/core/Body;", "getBody", "()Lcom/github/kittinunf/fuel/core/Body;", "setBody", "fuel"}, k = 1, mv = {1, 4, 0})
public final class RepeatableBody implements Body {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f32384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Body f32385b;

    public RepeatableBody(Body r3) {
        Intrinsics.h(r3, "body");
        this.f32385b = r3;
        this.f32384a = r3.getLength();
    }

    @Override // com.github.kittinunf.fuel.core.Body
    public InputStream a() {
        return this.f32385b.a();
    }

    @Override // com.github.kittinunf.fuel.core.Body
    public RepeatableBody b() {
        return this;
    }

    @Override // com.github.kittinunf.fuel.core.Body
    public String c(String r3) {
        return this.f32385b.c(r3);
    }

    @Override // com.github.kittinunf.fuel.core.Body
    public boolean d() {
        return this.f32385b.d();
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L4;
        return true;
    L4:
        if ((r3 instanceof RepeatableBody) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(this.f32385b, ((RepeatableBody) r3).f32385b) == true) goto L13;
        return false;
    L13:
        return true;
    }

    @Override // com.github.kittinunf.fuel.core.Body
    public Long getLength() {
        return this.f32384a;
    }

    public int hashCode() {
        Body r3 = this.f32385b;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.hashCode();
    }

    @Override // com.github.kittinunf.fuel.core.Body
    public boolean isEmpty() {
        return this.f32385b.isEmpty();
    }

    @Override // com.github.kittinunf.fuel.core.Body
    public byte[] toByteArray() {
        return this.f32385b.toByteArray();
    }

    public String toString() {
        return "RepeatableBody(body=" + this.f32385b + ")";
    }

    @Override // com.github.kittinunf.fuel.core.Body
    public long writeTo(OutputStream r10) {
        Intrinsics.h(r10, "outputStream");
        final ByteArrayInputStream r3 = new ByteArrayInputStream(toByteArray());
        final long r4 = this.f32385b.writeTo(r10);
        this.f32385b = DefaultBody.Companion.b(DefaultBody.f32352g, new RepeatableBody$writeTo$$inlined$also$lambda$1(this, r3), new RepeatableBody$writeTo$1$2(r4), null, 4, null);
        return r4;
    }
}
