package cz.msebera.android.httpclient.pool;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface ConnFactory<T, C> {
    C create(T r3) throws IOException;
}
