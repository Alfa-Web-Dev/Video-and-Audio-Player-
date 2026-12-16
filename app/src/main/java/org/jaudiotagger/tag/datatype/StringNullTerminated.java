package org.jaudiotagger.tag.datatype;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class StringNullTerminated extends TextEncodedStringNullTerminated {
    public StringNullTerminated(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
    }

    @Override // org.jaudiotagger.tag.datatype.TextEncodedStringNullTerminated, org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if ((r3 instanceof StringNullTerminated) == true) goto L5;
        return false;
    L5:
        if (super.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.jaudiotagger.tag.datatype.TextEncodedStringNullTerminated, org.jaudiotagger.tag.datatype.AbstractString
    protected Charset getTextEncodingCharSet() {
        return StandardCharsets.ISO_8859_1;
    }

    public StringNullTerminated(StringNullTerminated r3) {
        super(r3);
    }
}
