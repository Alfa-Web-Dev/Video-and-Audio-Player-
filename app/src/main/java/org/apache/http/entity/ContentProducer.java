package org.apache.http.entity;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public interface ContentProducer {
    void writeTo(OutputStream r3) throws IOException;
}
