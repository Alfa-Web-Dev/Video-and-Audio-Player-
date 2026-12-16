package cz.msebera.android.httpclient;

/* JADX INFO: loaded from: classes6.dex */
public interface RequestLine {
    String getMethod();

    ProtocolVersion getProtocolVersion();

    String getUri();
}
