package androidx.media3.extractor.metadata.icy;

import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class IcyDecoder extends SimpleMetadataDecoder {
    private static final Pattern METADATA_ELEMENT = null;
    private static final String STREAM_KEY_NAME = "streamtitle";
    private static final String STREAM_KEY_URL = "streamurl";
    private final CharsetDecoder iso88591Decoder;
    private final CharsetDecoder utf8Decoder;

    static {
        METADATA_ELEMENT = Pattern.compile("(.+?)='(.*?)';", 32);
    }

    public IcyDecoder() {
        this.utf8Decoder = StandardCharsets.UTF_8.newDecoder();
        this.iso88591Decoder = StandardCharsets.ISO_8859_1.newDecoder();
    }

    @Nullable
    private String decodeToString(ByteBuffer r3) {
        String r4 = this.utf8Decoder.decode(r3).toString();     // Catch: Throwable -> L5 CharacterCodingException -> L8
        this.utf8Decoder.reset();
        r3.rewind();
        return r4;
    L8:
        this.utf8Decoder.reset();
        r3.rewind();
        String r5 = this.iso88591Decoder.decode(r3).toString();     // Catch: Throwable -> L12 CharacterCodingException -> L15
        this.iso88591Decoder.reset();
        r3.rewind();
        return r5;
    L15:
        this.iso88591Decoder.reset();
        r3.rewind();
        return null;
    L12:
        th = move-exception;
        this.iso88591Decoder.reset();
        r3.rewind();
        throw th;
    L5:
        th = move-exception;
        this.utf8Decoder.reset();
        r3.rewind();
        throw th;
    }

    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    protected Metadata decode(MetadataInputBuffer r8, ByteBuffer r9) {
        String r10 = decodeToString(r9);
        byte[] r3 = new byte[r9.limit()];
        r9.get(r3);
        String r4 = null;
        if (r10 == null) goto L5;
        Matcher r11 = METADATA_ELEMENT.matcher(r10);
        int r5 = 0;
        String r6 = null;
    L8:
        if (r11.find(r5) == false) goto L20;
        String r7 = r11.group(1);
        String r12 = r11.group(2);
        if (r7 == null) goto L18;
        String r13 = Ascii.f(r7);
        r13.getClass();
        if (r13.equals(STREAM_KEY_URL) == false) goto L14;
        r6 = r12;
        goto L18
    L14:
        if (r13.equals(STREAM_KEY_NAME) == false) goto L18;
        r4 = r12;
    L18:
        r5 = r11.end();
        goto L8
    L20:
        return new Metadata(new Metadata.Entry[]{new IcyInfo(r3, r4, r6)});
    L5:
        return new Metadata(new Metadata.Entry[]{new IcyInfo(r3, null, null)});
    }
}
