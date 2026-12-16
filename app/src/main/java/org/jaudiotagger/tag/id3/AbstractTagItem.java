package org.jaudiotagger.tag.id3;

import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.tag.TagException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractTagItem {
    public static Logger logger;

    static {
        logger = Logger.getLogger("org.jaudiotagger.tag.id3");
    }

    public AbstractTagItem() {
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        return r3 instanceof AbstractTagItem;
    }

    public abstract String getIdentifier();

    public abstract int getSize();

    public boolean isSubsetOf(Object r3) {
        return r3 instanceof AbstractTagItem;
    }

    public abstract void read(ByteBuffer r3) throws TagException;

    public AbstractTagItem(AbstractTagItem r3) {
    }
}
