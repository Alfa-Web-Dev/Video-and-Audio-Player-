package com.loopj.android.http;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpResponse;
import java.io.IOException;
import java.net.URI;

/* JADX INFO: loaded from: classes5.dex */
public interface ResponseHandlerInterface {
    Header[] getRequestHeaders();

    URI getRequestURI();

    Object getTag();

    boolean getUsePoolThread();

    boolean getUseSynchronousMode();

    void onPostProcessResponse(ResponseHandlerInterface r3, HttpResponse r4);

    void onPreProcessResponse(ResponseHandlerInterface r3, HttpResponse r4);

    void sendCancelMessage();

    void sendFailureMessage(int r3, Header[] r4, byte[] r5, Throwable r6);

    void sendFinishMessage();

    void sendProgressMessage(long r3, long r4);

    void sendResponseMessage(HttpResponse r3) throws IOException;

    void sendRetryMessage(int r3);

    void sendStartMessage();

    void sendSuccessMessage(int r3, Header[] r4, byte[] r5);

    void setRequestHeaders(Header[] r3);

    void setRequestURI(URI r3);

    void setTag(Object r3);

    void setUsePoolThread(boolean r3);

    void setUseSynchronousMode(boolean r3);
}
