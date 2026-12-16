package org.jaudiotagger.tag.mp4.field;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4TagTextNumberField extends Mp4TagTextField {
    public static final int NUMBER_LENGTH = 2;
    protected List<Short> numbers;

    public Mp4TagTextNumberField(String r3, String r4) {
        super(r3, r4);
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagTextField, org.jaudiotagger.tag.mp4.Mp4TagField
    protected void build(ByteBuffer r3) throws UnsupportedEncodingException {
        Mp4BoxHeader r4 = new Mp4BoxHeader(r3);
        Mp4DataBox r5 = new Mp4DataBox(r4, r3);
        this.dataSize = r4.getDataLength();
        this.content = r5.getContent();
        this.numbers = r5.getNumbers();
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagTextField, org.jaudiotagger.tag.TagField
    public void copyContent(TagField r3) {
        if ((r3 instanceof Mp4TagTextNumberField) == false) goto L6;
        Mp4TagTextNumberField r4 = (Mp4TagTextNumberField) r3;
        this.content = r4.getContent();
        this.numbers = r4.getNumbers();
        return;
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagTextField, org.jaudiotagger.tag.mp4.Mp4TagField
    protected byte[] getDataBytes() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        Iterator<Short> r4 = this.numbers.iterator();
    L4:
        if (r4.hasNext() == false) goto L12;
        r3.write(Utils.getSizeBEInt16(r4.next().shortValue()));     // Catch: IOException -> L8
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    L12:
        return r3.toByteArray();
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagTextField, org.jaudiotagger.tag.mp4.Mp4TagField
    public Mp4FieldType getFieldType() {
        return Mp4FieldType.IMPLICIT;
    }

    public List<Short> getNumbers() {
        return this.numbers;
    }

    public Mp4TagTextNumberField(String r3, ByteBuffer r4) throws UnsupportedEncodingException {
        super(r3, r4);
    }
}
