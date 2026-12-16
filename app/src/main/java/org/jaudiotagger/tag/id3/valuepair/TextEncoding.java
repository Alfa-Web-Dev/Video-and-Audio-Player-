package org.jaudiotagger.tag.id3.valuepair;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.jaudiotagger.tag.datatype.AbstractIntStringValuePair;

/* JADX INFO: loaded from: classes5.dex */
public class TextEncoding extends AbstractIntStringValuePair {
    public static final byte ISO_8859_1 = 0;
    public static final int TEXT_ENCODING_FIELD_SIZE = 1;
    public static final byte UTF_16 = 1;
    public static final byte UTF_16BE = 2;
    public static final byte UTF_8 = 3;
    private static TextEncoding textEncodings;
    private final Map<Integer, Charset> idToCharset;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private TextEncoding() {
        HashMap r3 = new HashMap();
        this.idToCharset = r3;
        r3.put(0, StandardCharsets.ISO_8859_1);
        r3.put(1, StandardCharsets.UTF_16);
        r3.put(2, StandardCharsets.UTF_16BE);
        r3.put(3, StandardCharsets.UTF_8);
        Iterator r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry r5 = (Map.Entry) r4.next();
        Map<I, V> r6 = this.idToValue;
        Object r7 = r5.getKey();
        r6.put((I) r7, (V) ((Charset) r5.getValue()).name());
        goto L4
    L6:
        createMaps();
    }

    public static synchronized TextEncoding getInstanceOf() {
        monitor-enter(TextEncoding.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (textEncodings != null) goto L9;
        textEncodings = new TextEncoding();     // Catch: Throwable -> L7
    L9:
        TextEncoding r3 = textEncodings;     // Catch: Throwable -> L7
        monitor-exit(TextEncoding.class);
        return r3;
    }

    public Charset getCharsetForId(int r3) {
        return this.idToCharset.get(Integer.valueOf(r3));
    }

    public Integer getIdForCharset(Charset r3) {
        return (Integer) this.valueToId.get(r3.name());
    }
}
