package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public class Utf8Old extends Utf8 {
    private static final ThreadLocal<Cache> CACHE = null;

    private static class Cache {
        final CharsetDecoder decoder;
        final CharsetEncoder encoder;
        CharSequence lastInput;
        ByteBuffer lastOutput;

        Cache() {
            this.lastInput = null;
            this.lastOutput = null;
            Charset r3 = StandardCharsets.UTF_8;
            this.encoder = r3.newEncoder();
            this.decoder = r3.newDecoder();
        }
    }

    static {
        final Supplier r3 = new a();
        CACHE = new b(r3);
    }

    public Utf8Old() {
    }

    public static /* synthetic */ Cache a() {
        return new Cache();
    }

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public String decodeUtf8(ByteBuffer r3, int r4, int r5) {
        CharsetDecoder r6 = CACHE.get().decoder;
        r6.reset();
        ByteBuffer r7 = r3.duplicate();
        r7.position(r4);
        r7.limit(r4 + r5);
        return r6.decode(r7).toString();
    L5:
        e = move-exception;
        throw new IllegalArgumentException("Bad encoding", e);
    }

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public void encodeUtf8(CharSequence r3, ByteBuffer r4) {
        Cache r5 = CACHE.get();
        if (r5.lastInput == r3) goto L5;
        encodedLength(r3);
    L5:
        r4.put(r5.lastOutput);
    }

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public int encodedLength(CharSequence r5) {
        Cache r3 = CACHE.get();
        int r4 = (int) (r5.length() * r3.encoder.maxBytesPerChar());
        ByteBuffer r6 = r3.lastOutput;
        if (r6 != null) goto L5;
    L6:
        r3.lastOutput = ByteBuffer.allocate(Math.max(128, r4));
    L7:
        r3.lastOutput.clear();
        r3.lastInput = r5;
        if ((r5 instanceof CharBuffer) == false) goto L10;
        CharBuffer r7 = (CharBuffer) r5;
    L11:
        CoderResult r8 = r3.encoder.encode(r7, r3.lastOutput, true);
        if (r8.isError() == true) goto L20;
    L18:
        r3.lastOutput.flip();
        return r3.lastOutput.remaining();
    L20:
        r8.throwException();     // Catch: CharacterCodingException -> L15
    L15:
        e = move-exception;
        throw new IllegalArgumentException("bad character encoding", e);
    L10:
        r7 = CharBuffer.wrap(r5);
        goto L11
    L5:
        if (r6.capacity() >= r4) goto L7;
        goto L6
    }
}
