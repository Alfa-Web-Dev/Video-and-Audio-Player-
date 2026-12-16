package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.mp4.Mp4FieldKey;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4DiscNoField extends Mp4TagTextNumberField {
    private static final int DISC_NO_INDEX = 1;
    private static final int DISC_TOTAL_INDEX = 2;
    private static final int NONE_VALUE_INDEX = 0;

    public Mp4DiscNoField(String r7) throws FieldDataInvalidException {
        super(Mp4FieldKey.DISCNUMBER.getFieldName(), r7);
        ArrayList r3 = new ArrayList();
        this.numbers = r3;
        r3.add(new Short("0"));
        String[] r8 = r7.split("/");
        int r4 = r8.length;
        if (r4 != 1) goto L5;
        this.numbers.add(Short.valueOf(Short.parseShort(r8[0])));     // Catch: NumberFormatException -> L18
        this.numbers.add(new Short("0"));
        return;
    L19:
        throw new FieldDataInvalidException("Value of:" + r8[0] + " is invalid for field:" + this.id);
    L5:
        if (r4 != 2) goto L14;
        this.numbers.add(Short.valueOf(Short.parseShort(r8[0])));     // Catch: NumberFormatException -> L11
        this.numbers.add(Short.valueOf(Short.parseShort(r8[1])));     // Catch: NumberFormatException -> L9
        return;
    L10:
        throw new FieldDataInvalidException("Value of:" + r8[1] + " is invalid for field:" + this.id);
    L12:
        throw new FieldDataInvalidException("Value of:" + r8[0] + " is invalid for field:" + this.id);
    L14:
        throw new FieldDataInvalidException("Value is invalid for field:" + this.id);
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagTextNumberField, org.jaudiotagger.tag.mp4.field.Mp4TagTextField, org.jaudiotagger.tag.mp4.Mp4TagField
    protected void build(ByteBuffer r3) throws UnsupportedEncodingException {
        Mp4BoxHeader r4 = new Mp4BoxHeader(r3);
        Mp4DataBox r5 = new Mp4DataBox(r4, r3);
        this.dataSize = r4.getDataLength();
        this.numbers = r5.getNumbers();
        StringBuffer r6 = new StringBuffer();
        if (this.numbers.size() <= 1) goto L8;
        if (this.numbers.get(1).shortValue() <= 0) goto L8;
        r6.append(this.numbers.get(1));
    L8:
        if (this.numbers.size() > 2) goto L10;
    L12:
        this.content = r6.toString();
        return;
    L10:
        if (this.numbers.get(2).shortValue() <= 0) goto L12;
        r6.append("/");
        r6.append(this.numbers.get(2));
        goto L12
    }

    public Short getDiscNo() {
        return this.numbers.get(1);
    }

    public Short getDiscTotal() {
        if (this.numbers.size() > 2) goto L7;
        return 0;
    L7:
        return this.numbers.get(2);
    }

    public void setDiscNo(int r3) {
        this.numbers.set(1, Short.valueOf((short) r3));
    }

    public void setDiscTotal(int r3) {
        this.numbers.set(2, Short.valueOf((short) r3));
    }

    public Mp4DiscNoField(int r4) {
        super(Mp4FieldKey.DISCNUMBER.getFieldName(), String.valueOf(r4));
        ArrayList r3 = new ArrayList();
        this.numbers = r3;
        r3.add(new Short("0"));
        this.numbers.add(Short.valueOf((short) r4));
        this.numbers.add(new Short("0"));
    }

    public Mp4DiscNoField(int r4, int r5) {
        super(Mp4FieldKey.DISCNUMBER.getFieldName(), String.valueOf(r4));
        ArrayList r3 = new ArrayList();
        this.numbers = r3;
        r3.add(new Short("0"));
        this.numbers.add(Short.valueOf((short) r4));
        this.numbers.add(Short.valueOf((short) r5));
    }

    public Mp4DiscNoField(String r3, ByteBuffer r4) throws UnsupportedEncodingException {
        super(r3, r4);
    }
}
