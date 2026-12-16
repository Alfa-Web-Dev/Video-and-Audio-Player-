package org.jaudiotagger.tag;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public interface TagTextField extends TagField {
    String getContent();

    Charset getEncoding();

    void setContent(String r3);

    void setEncoding(Charset r3);
}
