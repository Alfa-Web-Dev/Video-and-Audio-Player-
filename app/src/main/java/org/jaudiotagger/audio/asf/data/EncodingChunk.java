package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class EncodingChunk extends Chunk {
    private final List<String> strings;

    public EncodingChunk(BigInteger r3) {
        super(GUID.GUID_ENCODING, r3);
        this.strings = new ArrayList();
    }

    public void addString(String r3) {
        this.strings.add(r3);
    }

    public Collection<String> getStrings() {
        return new ArrayList(this.strings);
    }

    @Override // org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r5) {
        StringBuilder r3 = new StringBuilder(super.prettyPrint(r5));
        this.strings.iterator();
        Iterator<String> r4 = this.strings.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        String r6 = r4.next();
        r3.append(r5);
        r3.append("  | : ");
        r3.append(r6);
        r3.append(Utils.LINE_SEPARATOR);
        goto L4
    L7:
        return r3.toString();
    }
}
