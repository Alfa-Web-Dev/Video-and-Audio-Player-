package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.ID3Tags;

/* JADX INFO: loaded from: classes4.dex */
public class StringDate extends StringFixedLength {
    public StringDate(String r3, AbstractTagFrameBody r4) {
        super(r3, r4, 8);
    }

    @Override // org.jaudiotagger.tag.datatype.StringFixedLength, org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if ((r3 instanceof StringDate) == true) goto L5;
        return false;
    L5:
        if (super.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public Object getValue() {
        Object r3 = this.value;
        if (r3 != null) goto L5;
        return null;
    L5:
        return ID3Tags.stripChar(r3.toString(), '-');
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void setValue(Object r3) {
        if (r3 == null) goto L5;
        this.value = ID3Tags.stripChar(r3.toString(), '-');
        return;
    }

    public StringDate(StringDate r3) {
        super(r3);
    }
}
