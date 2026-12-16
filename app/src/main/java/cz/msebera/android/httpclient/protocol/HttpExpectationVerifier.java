package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpResponse;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpExpectationVerifier {
    void verify(HttpRequest r3, HttpResponse r4, HttpContext r5) throws HttpException;
}
