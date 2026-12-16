package org.jaudiotagger.tag.id3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import org.jaudiotagger.tag.datatype.AbstractDataType;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractTagFrameBody extends AbstractTagItem {
    private AbstractTagFrame header;
    protected ArrayList<AbstractDataType> objectList;

    protected AbstractTagFrameBody() {
        this.objectList = new ArrayList();
        setupObjectList();
    }

    public void createStructure() {
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean equals(Object r4) {
        if ((r4 instanceof AbstractTagFrameBody) == true) goto L6;
        return false;
    L6:
        if (this.objectList.equals(((AbstractTagFrameBody) r4).objectList) == true) goto L8;
    L11:
        return false;
    L8:
        if (super.equals(r4) == false) goto L11;
        return true;
    }

    public String getBriefDescription() {
        Iterator<AbstractDataType> r3 = this.objectList.iterator();
        String r4 = "";
    L4:
        if (r3.hasNext() == false) goto L10;
        AbstractDataType r5 = r3.next();
        if (r5.toString() == null) goto L4;
        if (r5.toString().length() <= 0) goto L4;
        r4 = r4 + r5.getIdentifier() + "=\"" + r5.toString() + "\"; ";
        goto L4
    L10:
        return r4;
    }

    public AbstractTagFrame getHeader() {
        return this.header;
    }

    public final String getLongDescription() {
        Iterator<AbstractDataType> r3 = this.objectList.iterator();
        String r4 = "";
    L4:
        if (r3.hasNext() == false) goto L10;
        AbstractDataType r5 = r3.next();
        if (r5.toString() == null) goto L4;
        if (r5.toString().length() <= 0) goto L4;
        r4 = r4 + r5.getIdentifier() + " = " + r5.toString() + "\n";
        goto L4
    L10:
        return r4;
    }

    public final AbstractDataType getObject(String r4) {
        ListIterator<AbstractDataType> r3 = this.objectList.listIterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        AbstractDataType r5 = r3.next();
        if (r5.getIdentifier().equals(r4) == false) goto L4;
        return r5;
    L8:
        return null;
    }

    public final Object getObjectValue(String r3) {
        return getObject(r3).getValue();
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public int getSize() {
        ListIterator<AbstractDataType> r3 = this.objectList.listIterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r4 + r3.next().getSize();
        goto L4
    L6:
        return r4;
    }

    public final byte getTextEncoding() {
        AbstractDataType r3 = getObject(DataTypes.OBJ_TEXT_ENCODING);
        if (r3 != null) goto L5;
        return 0;
    L5:
        return ((Long) r3.getValue()).byteValue();
    }

    public String getUserFriendlyValue() {
        return toString();
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean isSubsetOf(Object r5) {
        if ((r5 instanceof AbstractTagFrameBody) == true) goto L5;
        return false;
    L5:
        ArrayList<AbstractDataType> r6 = ((AbstractTagFrameBody) r5).objectList;
        Iterator<AbstractDataType> r3 = this.objectList.iterator();
    L7:
        if (r3.hasNext() == false) goto L13;
        AbstractDataType r4 = r3.next();
        if (r4.getValue() == null) goto L7;
        if (r6.contains(r4) == true) goto L7;
        return false;
    L13:
        return true;
    }

    public Iterator iterator() {
        return this.objectList.iterator();
    }

    public void setHeader(AbstractTagFrame r3) {
        this.header = r3;
    }

    public final void setObjectValue(String r4, Object r5) {
        ListIterator<AbstractDataType> r3 = this.objectList.listIterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        AbstractDataType r6 = r3.next();
        if (r6.getIdentifier().equals(r4) == false) goto L4;
        r6.setValue(r5);
        goto L4
    }

    public final void setTextEncoding(byte r3) {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, Byte.valueOf(r3));
    }

    protected abstract void setupObjectList();

    public String toString() {
        return getBriefDescription();
    }

    protected AbstractTagFrameBody(AbstractTagFrameBody r4) {
        this.objectList = new ArrayList();
        int r3 = 0;
    L4:
        if (r3 >= r4.objectList.size()) goto L6;
        AbstractDataType r5 = (AbstractDataType) ID3Tags.copyObject(r4.objectList.get(r3));
        r5.setBody(this);
        this.objectList.add(r5);
        r3 = r3 + 1;
        goto L4
    }
}
