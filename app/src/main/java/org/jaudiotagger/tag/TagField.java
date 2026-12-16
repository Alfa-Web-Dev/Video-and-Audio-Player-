package org.jaudiotagger.tag;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public interface TagField {
    void copyContent(TagField r3);

    String getId();

    byte[] getRawContent() throws UnsupportedEncodingException;

    void isBinary(boolean r3);

    boolean isBinary();

    boolean isCommon();

    boolean isEmpty();

    String toString();
}
