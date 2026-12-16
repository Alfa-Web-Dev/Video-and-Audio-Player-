package cz.msebera.android.httpclient.client.cache;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface ResourceFactory {
    Resource copy(String r3, Resource r4) throws IOException;

    Resource generate(String r3, InputStream r4, InputLimit r5) throws IOException;
}
