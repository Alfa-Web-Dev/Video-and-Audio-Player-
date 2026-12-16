package org.jaudiotagger.tag.mp4.atom;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.AbstractMp4Box;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.mp4.field.Mp4FieldType;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4DataBox extends AbstractMp4Box {
    public static final int DATA_HEADER_LENGTH = 16;
    public static final String IDENTIFIER = "data";
    public static final int NULL_LENGTH = 4;
    public static final int NUMBER_LENGTH = 2;
    public static final int PRE_DATA_LENGTH = 8;
    public static final int TYPE_LENGTH = 3;
    public static final int TYPE_POS = 1;
    public static final int TYPE_POS_INCLUDING_HEADER = 9;
    public static final int VERSION_LENGTH = 1;
    private byte[] bytedata;
    private String content;
    private List<Short> numbers;
    private int type;

    public Mp4DataBox(Mp4BoxHeader r7, ByteBuffer r8) {
        this.header = r7;
        if (r7.getId().equals("data") == false) goto L33;
        ByteBuffer r3 = r8.slice();
        this.dataBuffer = r3;
        int r4 = Utils.getIntBE(r3, 1, 3);
        this.type = r4;
        if (r4 != Mp4FieldType.TEXT.getFileClassId()) goto L8;
        this.content = Utils.getString(this.dataBuffer, 8, r7.getDataLength() - 8, r7.getEncoding());
        return;
    L8:
        int r5 = 0;
        if (this.type != Mp4FieldType.IMPLICIT.getFileClassId()) goto L23;
        this.numbers = new ArrayList();
    L12:
        if (r5 >= ((r7.getDataLength() - 8) / 2)) goto L14;
        int r6 = r5 * 2;
        this.numbers.add(Short.valueOf(Utils.getShortBE(this.dataBuffer, r6 + 8, r6 + 9)));
        r5 = r5 + 1;
        goto L12
    L14:
        StringBuffer r9 = new StringBuffer();
        ListIterator<Short> r10 = this.numbers.listIterator();
    L16:
        if (r10.hasNext() == false) goto L20;
        r9.append(r10.next());
        if (r10.hasNext() == false) goto L16;
        r9.append("/");
        goto L16
    L20:
        this.content = r9.toString();
        return;
    L23:
        if (this.type != Mp4FieldType.INTEGER.getFileClassId()) goto L29;
        this.content = Utils.getIntBE(this.dataBuffer, 8, r7.getDataLength() - 1) + "";
        this.bytedata = new byte[r7.getDataLength() - 8];
        int r11 = r8.position();
        r8.position(r11 + 8);
        r8.get(this.bytedata);
        r8.position(r11);
        this.numbers = new ArrayList();
    L26:
        if (r5 >= ((r7.getDataLength() - 8) / 2)) goto L42;
        int r12 = r5 * 2;
        this.numbers.add(Short.valueOf(Utils.getShortBE(this.dataBuffer, r12 + 8, r12 + 9)));
        r5 = r5 + 1;
        goto L26
    L42:
        return;
    L29:
        if (this.type != Mp4FieldType.COVERART_JPEG.getFileClassId()) goto L41;
        this.content = Utils.getString(this.dataBuffer, 8, r7.getDataLength() - 8, r7.getEncoding());
        return;
    L41:
        return;
    L33:
        throw new RuntimeException("Unable to process data box because identifier is:" + r7.getId());
    }

    public byte[] getByteData() {
        return this.bytedata;
    }

    public String getContent() {
        return this.content;
    }

    public List<Short> getNumbers() {
        return this.numbers;
    }

    public int getType() {
        return this.type;
    }
}
