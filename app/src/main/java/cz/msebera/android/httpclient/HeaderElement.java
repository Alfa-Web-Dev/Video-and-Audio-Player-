package cz.msebera.android.httpclient;

/* JADX INFO: loaded from: classes6.dex */
public interface HeaderElement {
    String getName();

    NameValuePair getParameter(int r3);

    NameValuePair getParameterByName(String r3);

    int getParameterCount();

    NameValuePair[] getParameters();

    String getValue();
}
