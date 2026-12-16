package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.StringTokenizer;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.Pair;
import org.jaudiotagger.tag.datatype.PairedTextEncodedStringNullTerminated;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractFrameBodyPairs extends AbstractID3v2FrameBody implements ID3v24FrameBody {
    public AbstractFrameBodyPairs() {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, (byte) 0);
    }

    public void addPair(String r4) {
        StringTokenizer r3 = new StringTokenizer(r4, WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR);
        if (r3.countTokens() != 2) goto L6;
        addPair(r3.nextToken(), r3.nextToken());
        return;
    L6:
        addPair("", r4);
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public abstract String getIdentifier();

    public String getKeyAtIndex(int r3) {
        return ((PairedTextEncodedStringNullTerminated) getObject(DataTypes.OBJ_TEXT)).getValue().getMapping().get(r3).getKey();
    }

    public int getNumberOfPairs() {
        return ((PairedTextEncodedStringNullTerminated) getObject(DataTypes.OBJ_TEXT)).getValue().getNumberOfPairs();
    }

    public PairedTextEncodedStringNullTerminated.ValuePairs getPairing() {
        return (PairedTextEncodedStringNullTerminated.ValuePairs) getObject(DataTypes.OBJ_TEXT).getValue();
    }

    public String getText() {
        PairedTextEncodedStringNullTerminated r3 = (PairedTextEncodedStringNullTerminated) getObject(DataTypes.OBJ_TEXT);
        StringBuilder r4 = new StringBuilder();
        Iterator<Pair> r5 = r3.getValue().getMapping().iterator();
        int r6 = 1;
    L4:
        if (r5.hasNext() == false) goto L10;
        Pair r7 = r5.next();
        r4.append(r7.getKey() + 0 + r7.getValue());
        if (r6 == getNumberOfPairs()) goto L8;
        r4.append(0);
    L8:
        r6 = r6 + 1;
        goto L4
    L10:
        return r4.toString();
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    public String getUserFriendlyValue() {
        return getText();
    }

    public String getValueAtIndex(int r3) {
        return ((PairedTextEncodedStringNullTerminated) getObject(DataTypes.OBJ_TEXT)).getValue().getMapping().get(r3).getValue();
    }

    public void resetPairs() {
        ((PairedTextEncodedStringNullTerminated) getObject(DataTypes.OBJ_TEXT)).getValue().getMapping().clear();
    }

    public void setText(String r4) {
        PairedTextEncodedStringNullTerminated.ValuePairs r3 = new PairedTextEncodedStringNullTerminated.ValuePairs();
        StringTokenizer r5 = new StringTokenizer(r4, WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR);
    L4:
        if (r5.hasMoreTokens() == false) goto L8;
        String r6 = r5.nextToken();
        if (r5.hasMoreTokens() == false) goto L4;
        r3.add(r6, r5.nextToken());
        goto L4
    L8:
        setObjectValue(DataTypes.OBJ_TEXT, r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new NumberHashMap(DataTypes.OBJ_TEXT_ENCODING, this, 1));
        this.objectList.add(new PairedTextEncodedStringNullTerminated(DataTypes.OBJ_TEXT, this));
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody
    public void write(ByteArrayOutputStream r3) {
        if (((PairedTextEncodedStringNullTerminated) getObject(DataTypes.OBJ_TEXT)).canBeEncoded() == true) goto L5;
        setTextEncoding((byte) 1);
    L5:
        super.write(r3);
    }

    public AbstractFrameBodyPairs(byte r3, String r4) {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, Byte.valueOf(r3));
        setText(r4);
    }

    public void addPair(String r3, String r4) {
        ((PairedTextEncodedStringNullTerminated) getObject(DataTypes.OBJ_TEXT)).getValue().add(r3, r4);
    }

    public AbstractFrameBodyPairs(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
