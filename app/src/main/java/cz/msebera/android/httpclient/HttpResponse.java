package cz.msebera.android.httpclient;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpResponse extends HttpMessage {
    HttpEntity getEntity();

    Locale getLocale();

    StatusLine getStatusLine();

    void setEntity(HttpEntity r3);

    void setLocale(Locale r3);

    void setReasonPhrase(String r3) throws IllegalStateException;

    void setStatusCode(int r3) throws IllegalStateException;

    void setStatusLine(ProtocolVersion r3, int r4);

    void setStatusLine(ProtocolVersion r3, int r4, String r5);

    void setStatusLine(StatusLine r3);
}
