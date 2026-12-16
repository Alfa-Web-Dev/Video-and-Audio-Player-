package org.apache.http.protocol;

import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpExpectationVerifier {
    void verify(HttpRequest r3, HttpResponse r4, HttpContext r5) throws HttpException;
}
