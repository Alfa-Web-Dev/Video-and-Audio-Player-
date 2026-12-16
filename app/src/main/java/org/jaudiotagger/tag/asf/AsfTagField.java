package org.jaudiotagger.tag.asf;

import org.jaudiotagger.audio.asf.data.MetadataDescriptor;
import org.jaudiotagger.tag.TagField;

/* JADX INFO: loaded from: classes3.dex */
public class AsfTagField implements TagField, Cloneable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected MetadataDescriptor toWrap;

    static {
    }

    public AsfTagField(AsfFieldKey r4) {
        this.toWrap = new MetadataDescriptor(r4.getHighestContainer(), r4.getFieldName(), 0);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.jaudiotagger.tag.TagField
    public void copyContent(TagField r3) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    public MetadataDescriptor getDescriptor() {
        return this.toWrap;
    }

    @Override // org.jaudiotagger.tag.TagField
    public String getId() {
        return this.toWrap.getName();
    }

    @Override // org.jaudiotagger.tag.TagField
    public byte[] getRawContent() {
        return this.toWrap.getRawData();
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isBinary() {
        if (this.toWrap.getType() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isCommon() {
        return AsfTag.COMMON_FIELDS.contains(AsfFieldKey.getAsfFieldKey(getId()));
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isEmpty() {
        return this.toWrap.isEmpty();
    }

    @Override // org.jaudiotagger.tag.TagField
    public String toString() {
        return this.toWrap.getString();
    }

    @Override // org.jaudiotagger.tag.TagField
    public void isBinary(boolean r3) {
        if (r3 == false) goto L4;
    L8:
        MetadataDescriptor r4 = this.toWrap;
        r4.setBinaryValue(r4.getRawData());
        return;
    L4:
        if (isBinary() == false) goto L8;
        throw new UnsupportedOperationException("No conversion supported.");
    }

    public AsfTagField(MetadataDescriptor r3) {
        this.toWrap = r3.createCopy();
    }

    public AsfTagField(String r4) {
        this.toWrap = new MetadataDescriptor(AsfFieldKey.getAsfFieldKey(r4).getHighestContainer(), r4, 0);
    }
}
