package org.jaudiotagger.tag.id3;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;

/* JADX INFO: loaded from: classes5.dex */
public class AggregatedFrame implements TagTextField {
    protected Set<AbstractID3v2Frame> frames;

    public AggregatedFrame() {
        this.frames = new LinkedHashSet();
    }

    public void addFrame(AbstractID3v2Frame r3) {
        this.frames.add(r3);
    }

    @Override // org.jaudiotagger.tag.TagField
    public void copyContent(TagField r3) {
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public String getContent() {
        StringBuilder r3 = new StringBuilder();
        Iterator<AbstractID3v2Frame> r4 = this.frames.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r3.append(r4.next().getContent());
        goto L4
    L7:
        return r3.toString();
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public Charset getEncoding() {
        byte r3 = this.frames.iterator().next().getBody().getTextEncoding();
        return TextEncoding.getInstanceOf().getCharsetForId(r3);
    }

    public Set<AbstractID3v2Frame> getFrames() {
        return this.frames;
    }

    @Override // org.jaudiotagger.tag.TagField
    public String getId() {
        StringBuilder r3 = new StringBuilder();
        Iterator<AbstractID3v2Frame> r4 = this.frames.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r3.append(r4.next().getId());
        goto L4
    L7:
        return r3.toString();
    }

    @Override // org.jaudiotagger.tag.TagField
    public byte[] getRawContent() throws UnsupportedEncodingException {
        throw new UnsupportedEncodingException();
    }

    @Override // org.jaudiotagger.tag.TagField
    public void isBinary(boolean r3) {
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isCommon() {
        return true;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isEmpty() {
        return false;
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public void setContent(String r3) {
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public void setEncoding(Charset r3) {
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isBinary() {
        return false;
    }
}
