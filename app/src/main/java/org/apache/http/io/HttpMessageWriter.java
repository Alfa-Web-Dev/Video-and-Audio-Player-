package org.apache.http.io;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpMessageWriter {
    void write(HttpMessage r3) throws IOException, HttpException;
}
