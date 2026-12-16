package org.jaudiotagger.tag.datatype;

import cz.msebera.android.httpclient.message.TokenParser;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class StringDateTime extends StringSizeTerminated {
    public StringDateTime(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
    }

    @Override // org.jaudiotagger.tag.datatype.StringSizeTerminated, org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated, org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if ((r3 instanceof StringDateTime) == true) goto L5;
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
        return r3.toString().replace(TokenParser.SP, 'T');
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void setValue(Object r3) {
        if (r3 == null) goto L5;
        this.value = r3.toString().replace(TokenParser.SP, 'T');
        return;
    }

    public StringDateTime(StringDateTime r3) {
        super(r3);
    }
}
