package io.ktor.utils.io.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0016\u0018\u0000 62\u00020\u0001:\u00019B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\nJ\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\nJ\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\nJ\u000f\u0010\u001a\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001d\u0010\nJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0000H\u0014¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020!¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0016J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R \u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010-R$\u00102\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u00101R$\u00104\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b3\u00101R$\u0010\u0011\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010/\u001a\u0004\b5\u00101R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010/\u001a\u0004\b6\u00101R\u0017\u00108\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b7\u00101\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006:"}, d2 = {"Lio/ktor/utils/io/core/Buffer;", "", "Lio/ktor/utils/io/bits/Memory;", "memory", "<init>", "(Ljava/nio/ByteBuffer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "count", "", "c", "(I)V", "a", "position", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", "d", "startGap", CampaignEx.JSON_KEY_AD_Q, "endGap", "p", CmcdData.STREAMING_FORMAT_SS, "()V", "t", "limit", "u", "n", CmcdData.OBJECT_TYPE_MANIFEST, "newReadPosition", "o", "copy", "e", "(Lio/ktor/utils/io/core/Buffer;)V", "", CmcdData.STREAM_TYPE_LIVE, "()B", "value", "v", "(B)V", "r", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "Ljava/nio/ByteBuffer;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/nio/ByteBuffer;", "<set-?>", "I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()I", "readPosition", CampaignEx.JSON_KEY_AD_K, "writePosition", "j", "g", "f", "capacity", "Companion", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class Buffer {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Companion f84777g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f84778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f84779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f84780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f84781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f84782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f84783f;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/ktor/utils/io/core/Buffer$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/core/Buffer;", "a", "()Lio/ktor/utils/io/core/Buffer;", "Empty", "", "ReservedSize", "I", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Buffer a() {
            return ChunkBuffer.f84826j.a();
        }

        private Companion() {
        }
    }

    static {
        f84777g = new Companion(null);
    }

    public /* synthetic */ Buffer(ByteBuffer r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    public final void a(int r3) {
        int r4 = this.f84780c + r3;
        if (r3 >= 0) goto L5;
    L8:
        BufferKt.a(r3, g() - k());
        throw new KotlinNothingValueException();
    L5:
        if (r4 > this.f84782e) goto L8;
        this.f84780c = r4;
    }

    public final boolean b(int r3) {
        int r4 = this.f84782e;
        int r5 = this.f84780c;
        if (r3 < r5) goto L12;
        if (r3 < r4) goto L10;
        if (r3 != r4) goto L8;
        this.f84780c = r3;
        return false;
    L8:
        BufferKt.a(r3 - r5, g() - k());
        throw new KotlinNothingValueException();
    L10:
        this.f84780c = r3;
        return true;
    L12:
        BufferKt.a(r3 - r5, g() - k());
        throw new KotlinNothingValueException();
    }

    public final void c(int r3) {
        if (r3 != 0) goto L4;
        return;
    L4:
        int r4 = this.f84779b + r3;
        if (r3 >= 0) goto L7;
    L10:
        BufferKt.b(r3, k() - i());
        throw new KotlinNothingValueException();
    L7:
        if (r4 > this.f84780c) goto L10;
        this.f84779b = r4;
    }

    public final void d(int r3) {
        if (r3 >= 0) goto L4;
    L9:
        BufferKt.b(r3 - this.f84779b, k() - i());
        throw new KotlinNothingValueException();
    L4:
        if (r3 > this.f84780c) goto L9;
        if (this.f84779b == r3) goto L11;
        this.f84779b = r3;
        return;
    }

    protected void e(Buffer r3) {
        Intrinsics.h(r3, "copy");
        r3.f84782e = this.f84782e;
        r3.f84781d = this.f84781d;
        r3.f84779b = this.f84779b;
        r3.f84780c = this.f84780c;
    }

    public final int f() {
        return this.f84783f;
    }

    public final int g() {
        return this.f84782e;
    }

    public final ByteBuffer h() {
        return this.f84778a;
    }

    public final int i() {
        return this.f84779b;
    }

    public final int j() {
        return this.f84781d;
    }

    public final int k() {
        return this.f84780c;
    }

    public final byte l() {
        int r3 = this.f84779b;
        if (r3 == this.f84780c) goto L7;
        this.f84779b = r3 + 1;
        return this.f84778a.get(r3);
    L7:
        throw new EOFException("No readable bytes available.");
    }

    public final void m() {
        this.f84782e = this.f84783f;
    }

    public final void n() {
        o(0);
        m();
    }

    public final void o(int r3) {
        if (r3 < 0) goto L12;
        if (r3 > this.f84779b) goto L10;
        this.f84779b = r3;
        if (this.f84781d <= r3) goto L13;
        this.f84781d = r3;
        return;
    L13:
        return;
    L10:
        throw new IllegalArgumentException(("newReadPosition shouldn't be ahead of the read position: " + r3 + " > " + this.f84779b).toString());
    L12:
        throw new IllegalArgumentException(("newReadPosition shouldn't be negative: " + r3).toString());
    }

    public final void p(int r4) {
        if (r4 < 0) goto L19;
        int r3 = this.f84783f - r4;
        if (r3 < this.f84780c) goto L7;
        this.f84782e = r3;
        return;
    L7:
        if (r3 >= 0) goto L10;
        BufferKt.c(this, r4);
    L10:
        if (r3 >= this.f84781d) goto L13;
        BufferKt.e(this, r4);
    L13:
        if (this.f84779b != this.f84780c) goto L16;
        this.f84782e = r3;
        this.f84779b = r3;
        this.f84780c = r3;
        return;
    L16:
        BufferKt.d(this, r4);
        return;
    L19:
        throw new IllegalArgumentException(("endGap shouldn't be negative: " + r4).toString());
    }

    public final void q(int r3) {
        if (r3 < 0) goto L18;
        int r4 = this.f84779b;
        if (r4 < r3) goto L8;
        this.f84781d = r3;
        return;
    L8:
        if (r4 == this.f84780c) goto L10;
        BufferKt.g(this, r3);
        throw new KotlinNothingValueException();
    L10:
        if (r3 > this.f84782e) goto L13;
        this.f84780c = r3;
        this.f84779b = r3;
        this.f84781d = r3;
        return;
    L13:
        BufferKt.h(this, r3);
        throw new KotlinNothingValueException();
    L18:
        throw new IllegalArgumentException(("startGap shouldn't be negative: " + r3).toString());
    }

    public void r() {
        n();
        t();
    }

    public final void s() {
        this.f84781d = 0;
        this.f84779b = 0;
        this.f84780c = this.f84783f;
    }

    public final void t() {
        u(this.f84783f - this.f84781d);
    }

    public String toString() {
        return "Buffer(" + (k() - i()) + " used, " + (g() - k()) + " free, " + (this.f84781d + (f() - g())) + " reserved of " + this.f84783f + ')';
    }

    public final void u(int r3) {
        int r4 = this.f84781d;
        this.f84779b = r4;
        this.f84780c = r4;
        this.f84782e = r3;
    }

    public final void v(byte r3) {
        int r4 = this.f84780c;
        if (r4 == this.f84782e) goto L7;
        this.f84778a.put(r4, r3);
        this.f84780c = r4 + 1;
        return;
    L7:
        throw new InsufficientSpaceException("No free space in the buffer to write a byte");
    }

    private Buffer(ByteBuffer r3) {
        this.f84778a = r3;
        this.f84782e = r3.limit();
        this.f84783f = r3.limit();
    }
}
