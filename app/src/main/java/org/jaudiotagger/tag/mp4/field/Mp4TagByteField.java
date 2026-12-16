package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.mp4.Mp4FieldKey;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4TagByteField extends Mp4TagTextField {
    public static String FALSE_VALUE = "0";
    public static String TRUE_VALUE = "1";
    private byte[] bytedata;
    private int realDataLength;

    static {
    }

    public Mp4TagByteField(Mp4FieldKey r3, String r4) throws FieldDataInvalidException {
        this(r3, r4, 1);
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagTextField, org.jaudiotagger.tag.mp4.Mp4TagField
    protected void build(ByteBuffer r3) throws UnsupportedEncodingException {
        Mp4BoxHeader r4 = new Mp4BoxHeader(r3);
        Mp4DataBox r5 = new Mp4DataBox(r4, r3);
        int r6 = r4.getDataLength();
        this.dataSize = r6;
        this.realDataLength = r6 - 8;
        this.bytedata = r5.getByteData();
        this.content = r5.getContent();
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagTextField, org.jaudiotagger.tag.mp4.Mp4TagField
    protected byte[] getDataBytes() throws UnsupportedEncodingException {
        byte[] r3 = this.bytedata;
        if (r3 == null) goto L5;
        return r3;
    L5:
        int r4 = this.realDataLength;
        if (r4 == 1) goto L18;
        if (r4 == 2) goto L16;
        if (r4 != 4) goto L14;
        return Utils.getSizeBEInt32(new Integer(this.content).intValue());
    L14:
        throw new RuntimeException(this.id + ":" + this.realDataLength + ":Dont know how to write byte fields of this length");
    L16:
        return Utils.getSizeBEInt16(new Short(this.content).shortValue());
    L18:
        return new byte[]{new Short(this.content).byteValue()};
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagTextField, org.jaudiotagger.tag.mp4.Mp4TagField
    public Mp4FieldType getFieldType() {
        return Mp4FieldType.INTEGER;
    }

    public Mp4TagByteField(Mp4FieldKey r3, String r4, int r5) throws FieldDataInvalidException {
        super(r3.getFieldName(), r4);
        this.realDataLength = r5;
        Long.parseLong(r4);     // Catch: NumberFormatException -> L5
        return;
    L6:
        throw new FieldDataInvalidException("Value of:" + r4 + " is invalid for field:" + r3);
    }

    public Mp4TagByteField(String r3, ByteBuffer r4) throws UnsupportedEncodingException {
        super(r3, r4);
    }
}
