package kotlin.io;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000e\u001a\u00020\n*\u00020\r2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010*\u00020\u0004H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a>\u0010\u001f\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n0\u001a¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Ljava/io/File;", "", "g", "(Ljava/io/File;)[B", "Ljava/nio/charset/Charset;", "charset", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;", "text", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "Ljava/io/OutputStream;", "o", "(Ljava/io/OutputStream;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "Ljava/nio/charset/CharsetEncoder;", "kotlin.jvm.PlatformType", "f", "(Ljava/nio/charset/Charset;)Ljava/nio/charset/CharsetEncoder;", "", "chunkSize", "encoder", "Ljava/nio/ByteBuffer;", "d", "(ILjava/nio/charset/CharsetEncoder;)Ljava/nio/ByteBuffer;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "line", "action", "e", "(Ljava/io/File;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)V", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/util/List;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/io/FilesKt")
@SourceDebugExtension
class FilesKt__FileReadWriteKt extends FilesKt__FilePathComponentsKt {
    public static /* synthetic */ Unit c(ArrayList r3, String r4) {
        return j(r3, r4);
    }

    public static final ByteBuffer d(int r3, CharsetEncoder r4) {
        Intrinsics.h(r4, "encoder");
        ByteBuffer r5 = ByteBuffer.allocate(r3 * ((int) Math.ceil(r4.maxBytesPerChar())));
        Intrinsics.g(r5, "allocate(...)");
        return r5;
    }

    public static final void e(File r3, Charset r4, Function1 r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "charset");
        Intrinsics.h(r5, "action");
        TextStreamsKt.c(new BufferedReader(new InputStreamReader(new FileInputStream(r3), r4)), r5);
    }

    public static final CharsetEncoder f(Charset r3) {
        Intrinsics.h(r3, "<this>");
        CharsetEncoder r4 = r3.newEncoder();
        CodingErrorAction r5 = CodingErrorAction.REPLACE;
        return r4.onMalformedInput(r5).onUnmappableCharacter(r5);
    }

    public static byte[] g(File r10) {
        Intrinsics.h(r10, "<this>");
        FileInputStream r3 = new FileInputStream(r10);
        long r4 = r10.length();     // Catch: Throwable -> L12
        if (r4 > 2147483647L) goto L28;
        int r5 = (int) r4;
        byte[] r6 = new byte[r5];     // Catch: Throwable -> L12
        int r7 = r5;
        int r8 = 0;
    L8:
        if (r7 <= 0) goto L15;
        int r9 = r3.read(r6, r8, r7);     // Catch: Throwable -> L12
        if (r9 < 0) goto L15;
        r7 = r7 - r9;
        r8 = r8 + r9;
    L15:
        if (r7 <= 0) goto L17;
        r6 = Arrays.copyOf(r6, r8);     // Catch: Throwable -> L12
        Intrinsics.g(r6, "copyOf(...)");     // Catch: Throwable -> L12
    L23:
        CloseableKt.a(r3, null);
        return r6;
    L17:
        int r11 = r3.read();     // Catch: Throwable -> L12
        if (r11 == (-1)) goto L23;
        ExposingBufferByteArrayOutputStream r12 = new ExposingBufferByteArrayOutputStream(8193);     // Catch: Throwable -> L12
        r12.write(r11);     // Catch: Throwable -> L12
        ByteStreamsKt.b(r3, r12, 0, 2, null);     // Catch: Throwable -> L12
        int r13 = r12.size() + r5;     // Catch: Throwable -> L12
        if (r13 < 0) goto L26;
        byte[] r14 = r12.d();     // Catch: Throwable -> L12
        byte[] r15 = Arrays.copyOf(r6, r13);     // Catch: Throwable -> L12
        Intrinsics.g(r15, "copyOf(...)");     // Catch: Throwable -> L12
        r6 = ArraysKt.i(r14, r15, r5, 0, r12.size());     // Catch: Throwable -> L12
        goto L23
    L26:
        throw new OutOfMemoryError("File " + r10 + " is too big to fit in memory.");     // Catch: Throwable -> L12
    L28:
        throw new OutOfMemoryError("File " + r10 + " is too big (" + r4 + " bytes) to fit in memory.");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        CloseableKt.a(r3, th);
        throw th;
    }

    public static final List h(File r3, Charset r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "charset");
        final ArrayList r5 = new ArrayList();
        e(r3, r4, new a(r5));
        return r5;
    }

    public static /* synthetic */ List i(File r3, Charset r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = Charsets.f90872b;
    L6:
        return h(r3, r4);
    }

    private static final Unit j(ArrayList r3, String r4) {
        Intrinsics.h(r4, "it");
        r3.add(r4);
        return Unit.f86163a;
    }

    public static final String k(File r3, Charset r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "charset");
        InputStreamReader r5 = new InputStreamReader(new FileInputStream(r3), r4);
        String r6 = TextStreamsKt.e(r5);     // Catch: Throwable -> L6
        CloseableKt.a(r5, null);
        return r6;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        CloseableKt.a(r5, th);
        throw th;
    }

    public static /* synthetic */ String l(File r3, Charset r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = Charsets.f90872b;
    L6:
        return k(r3, r4);
    }

    public static void m(File r3, String r4, Charset r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "text");
        Intrinsics.h(r5, "charset");
        FileOutputStream r6 = new FileOutputStream(r3);
        o(r6, r4, r5);     // Catch: Throwable -> L6
        Unit r7 = Unit.f86163a;     // Catch: Throwable -> L6
        CloseableKt.a(r6, null);
        return;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        CloseableKt.a(r6, th);
        throw th;
    }

    public static /* synthetic */ void n(File r3, String r4, Charset r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L5;
        r5 = Charsets.f90872b;
    L5:
        m(r3, r4, r5);
    }

    public static final void o(OutputStream r9, String r10, Charset r11) {
        Intrinsics.h(r9, "<this>");
        Intrinsics.h(r10, "text");
        Intrinsics.h(r11, "charset");
        if (r10.length() >= 16384) goto L6;
        byte[] r12 = r10.getBytes(r11);
        Intrinsics.g(r12, "getBytes(...)");
        r9.write(r12);
        return;
    L6:
        CharsetEncoder r13 = f(r11);
        CharBuffer r3 = CharBuffer.allocate(8192);
        Intrinsics.e(r13);
        ByteBuffer r4 = d(8192, r13);
        int r5 = 0;
        int r6 = 0;
    L8:
        if (r5 >= r10.length()) goto L22;
        int r7 = Math.min(8192 - r6, r10.length() - r5);
        int r8 = r5 + r7;
        char[] r14 = r3.array();
        Intrinsics.g(r14, "array(...)");
        r10.getChars(r5, r8, r14, r6);
        r3.limit(r7 + r6);
        r6 = 1;
        if (r8 != r10.length()) goto L12;
        boolean r15 = true;
    L14:
        if (r13.encode(r3, r4, r15).isUnderflow() == false) goto L21;
        r9.write(r4.array(), 0, r4.position());
        if (r3.position() == r3.limit()) goto L18;
        r3.put(0, r3.get());
    L19:
        r3.clear();
        r4.clear();
        r5 = r8;
        goto L8
    L18:
        r6 = 0;
        goto L19
    L21:
        throw new IllegalStateException("Check failed.");
    L12:
        r15 = false;
        goto L14
    }
}
