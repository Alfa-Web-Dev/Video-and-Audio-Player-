package org.jaudiotagger.tag.asf;

import java.nio.charset.Charset;
import org.jaudiotagger.audio.asf.data.AsfHeader;
import org.jaudiotagger.audio.asf.data.MetadataDescriptor;
import org.jaudiotagger.audio.asf.util.Utils;
import org.jaudiotagger.tag.TagTextField;

/* JADX INFO: loaded from: classes3.dex */
public class AsfTagTextField extends AsfTagField implements TagTextField {
    public AsfTagTextField(AsfFieldKey r3, String r4) {
        super(r3);
        this.toWrap.setString(r4);
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public String getContent() {
        return getDescriptor().getString();
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public Charset getEncoding() {
        return AsfHeader.ASF_CHARSET;
    }

    @Override // org.jaudiotagger.tag.asf.AsfTagField, org.jaudiotagger.tag.TagField
    public boolean isEmpty() {
        return Utils.isBlank(getContent());
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public void setContent(String r3) {
        getDescriptor().setString(r3);
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public void setEncoding(Charset r3) {
        if (AsfHeader.ASF_CHARSET.equals(r3) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Only UTF-16LE is possible with ASF.");
    }

    public AsfTagTextField(MetadataDescriptor r3) {
        super(r3);
        if (r3.getType() == 1) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Cannot interpret binary as string.");
    }

    public AsfTagTextField(String r3, String r4) {
        super(r3);
        this.toWrap.setString(r4);
    }
}
