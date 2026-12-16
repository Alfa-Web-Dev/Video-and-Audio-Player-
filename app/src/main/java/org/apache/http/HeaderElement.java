package org.apache.http;

/* JADX INFO: loaded from: classes7.dex */
public interface HeaderElement {
    String getName();

    NameValuePair getParameter(int r3);

    NameValuePair getParameterByName(String r3);

    int getParameterCount();

    NameValuePair[] getParameters();

    String getValue();
}
