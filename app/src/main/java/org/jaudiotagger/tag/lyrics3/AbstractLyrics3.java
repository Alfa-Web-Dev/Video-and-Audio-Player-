package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.tag.id3.AbstractTag;
import org.jaudiotagger.tag.id3.ID3v1Tag;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractLyrics3 extends AbstractTag {
    public AbstractLyrics3() {
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTag
    public void delete(RandomAccessFile r3) throws IOException {
        new ID3v1Tag();
    }

    public AbstractLyrics3(AbstractLyrics3 r3) {
        super(r3);
    }
}
