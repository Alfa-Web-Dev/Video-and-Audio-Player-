package cz.msebera.android.httpclient.entity;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface ContentProducer {
    void writeTo(OutputStream r3) throws IOException;
}
