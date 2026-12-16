package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.HttpResponse;

/* JADX INFO: loaded from: classes6.dex */
public interface ConnectionBackoffStrategy {
    boolean shouldBackoff(HttpResponse r3);

    boolean shouldBackoff(Throwable r3);
}
