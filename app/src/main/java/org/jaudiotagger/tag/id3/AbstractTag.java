package org.jaudiotagger.tag.id3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractTag extends AbstractTagItem {
    protected static final String TYPE_TAG = "tag";

    public AbstractTag() {
    }

    public abstract void delete(RandomAccessFile r3) throws IOException;

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean equals(Object r3) {
        if ((r3 instanceof AbstractTag) == true) goto L5;
        return false;
    L5:
        if (super.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public abstract Iterator iterator();

    public abstract boolean seek(ByteBuffer r3);

    public abstract void write(RandomAccessFile r3) throws IOException;

    public AbstractTag(AbstractTag r3) {
        super(r3);
    }
}
