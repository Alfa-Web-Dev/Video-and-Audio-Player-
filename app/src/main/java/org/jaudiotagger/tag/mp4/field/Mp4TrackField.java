package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.mp4.Mp4FieldKey;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4TrackField extends Mp4TagTextNumberField {
    private static final int NONE_END_VALUE_INDEX = 3;
    private static final int NONE_VALUE_INDEX = 0;
    private static final int TRACK_NO_INDEX = 1;
    private static final int TRACK_TOTAL_INDEX = 2;

    public Mp4TrackField(String r8) throws FieldDataInvalidException {
        super(Mp4FieldKey.TRACK.getFieldName(), r8);
        ArrayList r3 = new ArrayList();
        this.numbers = r3;
        r3.add(new Short("0"));
        String[] r9 = r8.split("/");
        int r4 = r9.length;
        if (r4 != 1) goto L5;
        this.numbers.add(Short.valueOf(Short.parseShort(r9[0])));     // Catch: NumberFormatException -> L19
        this.numbers.add(new Short("0"));
        this.numbers.add(new Short("0"));
        return;
    L20:
        throw new FieldDataInvalidException("Value of:" + r9[0] + " is invalid for field:" + this.id);
    L5:
        if (r4 != 2) goto L15;
        this.numbers.add(Short.valueOf(Short.parseShort(r9[0])));     // Catch: NumberFormatException -> L12
        this.numbers.add(Short.valueOf(Short.parseShort(r9[1])));     // Catch: NumberFormatException -> L10
        this.numbers.add(new Short("0"));
        return;
    L11:
        throw new FieldDataInvalidException("Value of:" + r9[1] + " is invalid for field:" + this.id);
    L13:
        throw new FieldDataInvalidException("Value of:" + r9[0] + " is invalid for field:" + this.id);
    L15:
        throw new FieldDataInvalidException("Value is invalid for field:" + this.id);
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagTextNumberField, org.jaudiotagger.tag.mp4.field.Mp4TagTextField, org.jaudiotagger.tag.mp4.Mp4TagField
    protected void build(ByteBuffer r3) throws UnsupportedEncodingException {
        Mp4BoxHeader r4 = new Mp4BoxHeader(r3);
        Mp4DataBox r5 = new Mp4DataBox(r4, r3);
        this.dataSize = r4.getDataLength();
        this.numbers = r5.getNumbers();
        StringBuffer r6 = new StringBuffer();
        List<Short> r7 = this.numbers;
        if (r7 != null) goto L5;
    L14:
        this.content = r6.toString();
        return;
    L5:
        if (r7.size() <= 1) goto L10;
        if (this.numbers.get(1).shortValue() <= 0) goto L10;
        r6.append(this.numbers.get(1));
    L10:
        if (this.numbers.size() <= 2) goto L14;
        if (this.numbers.get(2).shortValue() <= 0) goto L14;
        r6.append("/");
        r6.append(this.numbers.get(2));
        goto L14
    }

    public Short getTrackNo() {
        return this.numbers.get(1);
    }

    public Short getTrackTotal() {
        if (this.numbers.size() > 2) goto L7;
        return 0;
    L7:
        return this.numbers.get(2);
    }

    public void setTrackNo(int r3) {
        this.numbers.set(1, Short.valueOf((short) r3));
    }

    public void setTrackTotal(int r3) {
        this.numbers.set(2, Short.valueOf((short) r3));
    }

    public Mp4TrackField(int r4) {
        super(Mp4FieldKey.TRACK.getFieldName(), String.valueOf(r4));
        ArrayList r3 = new ArrayList();
        this.numbers = r3;
        r3.add(new Short("0"));
        this.numbers.add(Short.valueOf((short) r4));
        this.numbers.add(new Short("0"));
        this.numbers.add(new Short("0"));
    }

    public Mp4TrackField(int r4, int r5) {
        super(Mp4FieldKey.TRACK.getFieldName(), String.valueOf(r4));
        ArrayList r3 = new ArrayList();
        this.numbers = r3;
        r3.add(new Short("0"));
        this.numbers.add(Short.valueOf((short) r4));
        this.numbers.add(Short.valueOf((short) r5));
        this.numbers.add(new Short("0"));
    }

    public Mp4TrackField(String r3, ByteBuffer r4) throws UnsupportedEncodingException {
        super(r3, r4);
    }
}
