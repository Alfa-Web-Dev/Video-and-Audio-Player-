package cz.msebera.android.httpclient.io;

import cz.msebera.android.httpclient.HttpMessage;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpMessageWriterFactory<T extends HttpMessage> {
    HttpMessageWriter<T> create(SessionOutputBuffer r3);
}
