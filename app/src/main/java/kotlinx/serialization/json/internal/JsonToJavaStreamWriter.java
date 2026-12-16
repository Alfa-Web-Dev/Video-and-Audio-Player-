package kotlinx.serialization.json.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.OutputStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0019\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u0016\u0010)\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0016\u0010+\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010*¨\u0006,"}, d2 = {"Lkotlinx/serialization/json/internal/JsonToJavaStreamWriter;", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "", "currentSize", "", TypedValues.Custom.S_STRING, "", "d", "(ILjava/lang/String;)V", "oldSize", "additional", "e", "(II)I", "f", "()V", "", "count", "g", "([CI)V", "codePoint", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "", "value", "writeLong", "(J)V", "", "char", "a", "(C)V", "text", "c", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/io/OutputStream;", "Ljava/io/OutputStream;", "stream", "", "[B", "buffer", "[C", "charArray", "I", "indexInBuffer", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class JsonToJavaStreamWriter implements InternalJsonWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f93310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f93311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char[] f93312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f93313d;

    private final void d(int r7, String r8) {
        int r3 = r7 - 1;
        int r4 = r8.length();
    L4:
        if (r3 >= r4) goto L16;
        int r9 = e(r7, 2);
        char r5 = r8.charAt(r3);
        if (r5 >= StringOpsKt.a().length) goto L14;
        byte r6 = StringOpsKt.a()[r5];
        if (r6 != 0) goto L11;
        int r10 = r9 + 1;
        this.f93312c[r9] = r5;
    L10:
        r7 = r10;
    L15:
        r3 = r3 + 1;
        goto L4
    L11:
        if (r6 != 1) goto L13;
        String r11 = StringOpsKt.b()[r5];
        Intrinsics.e(r11);
        int r12 = e(r9, r11.length());
        r11.getChars(0, r11.length(), this.f93312c, r12);
        r7 = r12 + r11.length();
        goto L15
    L13:
        char[] r13 = this.f93312c;
        r13[r9] = TokenParser.ESCAPE;
        r13[r9 + 1] = (char) r6;
        r7 = r9 + 2;
        goto L15
    L14:
        r10 = r9 + 1;
        this.f93312c[r9] = r5;
        goto L10
    L16:
        e(r7, 1);
        char[] r14 = this.f93312c;
        r14[r7] = TokenParser.DQUOTE;
        g(r14, r7 + 1);
        f();
    }

    private final int e(int r3, int r4) {
        int r5 = r4 + r3;
        char[] r6 = this.f93312c;
        if (r6.length > r5) goto L5;
        char[] r7 = Arrays.copyOf(r6, RangesKt.e(r5, r3 * 2));
        Intrinsics.g(r7, "copyOf(...)");
        this.f93312c = r7;
    L5:
        return r3;
    }

    private final void f() {
        this.f93310a.write(this.f93311b, 0, this.f93313d);
        this.f93313d = 0;
    }

    private final void g(char[] r12, int r13) {
        if (r13 < 0) goto L55;
        if (r13 > r12.length) goto L53;
        int r3 = 0;
    L6:
        if (r3 >= r13) goto L51;
        char r4 = r12[r3];
        if (r4 < 128) goto L10;
        if (r4 < 2048) goto L20;
        if (r4 < 55296) goto L48;
        if (r4 > 57343) goto L48;
        int r5 = r3 + 1;
        if (r5 >= r13) goto L32;
        char r7 = r12[r5];
    L34:
        if (r4 > 56319) goto L44;
        if (56320 > r7) goto L44;
        if (r7 >= 57344) goto L44;
        int r6 = (((r4 & 1023) << 10) | (r7 & 1023)) + 65536;
        if ((this.f93311b.length - this.f93313d) >= 4) goto L42;
        f();
    L42:
        byte[] r8 = this.f93311b;
        int r9 = this.f93313d;
        int r10 = r9 + 1;
        this.f93313d = r10;
        r8[r9] = (byte) ((r6 >> 18) | 240);
        int r11 = r9 + 2;
        this.f93313d = r11;
        r8[r10] = (byte) (((r6 >> 12) & 63) | 128);
        int r14 = r9 + 3;
        this.f93313d = r14;
        r8[r11] = (byte) (((r6 >> 6) & 63) | 128);
        this.f93313d = r9 + 4;
        r8[r14] = (byte) ((r6 & 63) | 128);
        r3 = r3 + 2;
    L44:
        if ((this.f93311b.length - this.f93313d) >= 1) goto L46;
        f();
    L46:
        byte[] r15 = this.f93311b;
        int r16 = this.f93313d;
        this.f93313d = r16 + 1;
        r15[r16] = (byte) 63;
        r3 = r5;
        goto L6
    L32:
        r7 = 0;
    L48:
        if ((this.f93311b.length - this.f93313d) >= 3) goto L50;
        f();
    L50:
        byte[] r17 = this.f93311b;
        int r18 = this.f93313d;
        int r19 = r18 + 1;
        this.f93313d = r19;
        r17[r18] = (byte) ((r4 >> '\f') | 224);
        int r20 = r18 + 2;
        this.f93313d = r20;
        r17[r19] = (byte) (((r4 >> 6) & 63) | 128);
        this.f93313d = r18 + 3;
        r17[r20] = (byte) ((r4 & '?') | 128);
    L23:
        r3 = r3 + 1;
        goto L6
    L20:
        if ((this.f93311b.length - this.f93313d) >= 2) goto L22;
        f();
    L22:
        byte[] r21 = this.f93311b;
        int r22 = this.f93313d;
        int r23 = r22 + 1;
        this.f93313d = r23;
        r21[r22] = (byte) ((r4 >> 6) | 192);
        this.f93313d = r22 + 2;
        r21[r23] = (byte) ((r4 & '?') | 128);
        goto L23
    L10:
        if ((this.f93311b.length - this.f93313d) >= 1) goto L12;
        f();
    L12:
        byte[] r24 = this.f93311b;
        int r25 = this.f93313d;
        int r26 = r25 + 1;
        this.f93313d = r26;
        r24[r25] = (byte) r4;
        r3 = r3 + 1;
        int r27 = Math.min(r13, (r24.length - r26) + r3);
    L13:
        if (r3 >= r27) goto L6;
        char r28 = r12[r3];
        if (r28 >= 128) goto L6;
        byte[] r29 = this.f93311b;
        int r30 = this.f93313d;
        this.f93313d = r30 + 1;
        r29[r30] = (byte) r28;
        r3 = r3 + 1;
        goto L13
    L51:
        return;
    L53:
        throw new IllegalArgumentException(("count > string.length: " + r13 + " > " + r12.length).toString());
    L55:
        throw new IllegalArgumentException("count < 0");
    }

    private final void h(int r9) {
        if (r9 >= 128) goto L10;
        if ((this.f93311b.length - this.f93313d) >= 1) goto L7;
        f();
    L7:
        byte[] r3 = this.f93311b;
        int r4 = this.f93313d;
        this.f93313d = r4 + 1;
        r3[r4] = (byte) r9;
        return;
    L10:
        if (r9 >= 2048) goto L17;
        if ((this.f93311b.length - this.f93313d) >= 2) goto L14;
        f();
    L14:
        byte[] r5 = this.f93311b;
        int r6 = this.f93313d;
        int r7 = r6 + 1;
        this.f93313d = r7;
        r5[r6] = (byte) ((r9 >> 6) | 192);
        this.f93313d = r6 + 2;
        r5[r7] = (byte) ((r9 & 63) | 128);
        return;
    L17:
        if (55296 > r9) goto L26;
        if (r9 >= 57344) goto L26;
        if ((this.f93311b.length - this.f93313d) >= 1) goto L23;
        f();
    L23:
        byte[] r10 = this.f93311b;
        int r8 = this.f93313d;
        this.f93313d = r8 + 1;
        r10[r8] = (byte) 63;
        return;
    L26:
        if (r9 >= 65536) goto L33;
        if ((this.f93311b.length - this.f93313d) >= 3) goto L30;
        f();
    L30:
        byte[] r11 = this.f93311b;
        int r12 = this.f93313d;
        int r13 = r12 + 1;
        this.f93313d = r13;
        r11[r12] = (byte) ((r9 >> 12) | 224);
        int r14 = r12 + 2;
        this.f93313d = r14;
        r11[r13] = (byte) (((r9 >> 6) & 63) | 128);
        this.f93313d = r12 + 3;
        r11[r14] = (byte) ((r9 & 63) | 128);
        return;
    L33:
        if (r9 > 1114111) goto L40;
        if ((this.f93311b.length - this.f93313d) >= 4) goto L37;
        f();
    L37:
        byte[] r15 = this.f93311b;
        int r16 = this.f93313d;
        int r17 = r16 + 1;
        this.f93313d = r17;
        r15[r16] = (byte) ((r9 >> 18) | 240);
        int r18 = r16 + 2;
        this.f93313d = r18;
        r15[r17] = (byte) (((r9 >> 12) & 63) | 128);
        int r19 = r16 + 3;
        this.f93313d = r19;
        r15[r18] = (byte) (((r9 >> 6) & 63) | 128);
        this.f93313d = r16 + 4;
        r15[r19] = (byte) ((r9 & 63) | 128);
        return;
    L40:
        throw new JsonEncodingException("Unexpected code point: " + r9);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void a(char r3) {
        h(r3);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void b(String r8) {
        Intrinsics.h(r8, "text");
        e(0, r8.length() + 2);
        char[] r3 = this.f93312c;
        r3[0] = TokenParser.DQUOTE;
        int r4 = r8.length();
        int r5 = 1;
        r8.getChars(0, r4, r3, 1);
        int r6 = r4 + 1;
    L3:
        if (r5 >= r6) goto L11;
        char r7 = r3[r5];
        if (r7 >= StringOpsKt.a().length) goto L10;
        if (StringOpsKt.a()[r7] == 0) goto L10;
        d(r5, r8);
        return;
    L10:
        r5 = r5 + 1;
        goto L3
    L11:
        r3[r6] = TokenParser.DQUOTE;
        g(r3, r4 + 2);
        f();
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void c(String r4) {
        Intrinsics.h(r4, "text");
        int r3 = r4.length();
        e(0, r3);
        r4.getChars(0, r3, this.f93312c, 0);
        g(this.f93312c, r3);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void writeLong(long r3) {
        c(String.valueOf(r3));
    }
}
