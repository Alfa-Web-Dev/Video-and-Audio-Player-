package org.jaudiotagger.audio.generic;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import org.jaudiotagger.tag.Tag;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractTagCreator {
    public AbstractTagCreator() {
    }

    public ByteBuffer convert(Tag r3) throws UnsupportedEncodingException {
        return convert(r3, 0);
    }

    public abstract ByteBuffer convert(Tag r3, int r4) throws UnsupportedEncodingException;
}
