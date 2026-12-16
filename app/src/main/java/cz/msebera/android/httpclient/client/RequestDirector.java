package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface RequestDirector {
    HttpResponse execute(HttpHost r3, HttpRequest r4, HttpContext r5) throws HttpException, IOException;
}
