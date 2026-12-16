package cz.msebera.android.httpclient.client.methods;

import cz.msebera.android.httpclient.HeaderElement;
import cz.msebera.android.httpclient.HeaderIterator;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.util.Args;
import java.net.URI;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class HttpOptions extends HttpRequestBase {
    public static final String METHOD_NAME = "OPTIONS";

    public HttpOptions() {
    }

    public Set<String> getAllowedMethods(HttpResponse r6) {
        Args.notNull(r6, "HTTP response");
        HeaderIterator r7 = r6.headerIterator("Allow");
        HashSet r3 = new HashSet();
    L4:
        if (r7.hasNext() == false) goto L8;
        HeaderElement[] r4 = r7.nextHeader().getElements();
        int r5 = r4.length;
        int r8 = 0;
    L6:
        if (r8 >= r5) goto L4;
        r3.add(r4[r8].getName());
        r8 = r8 + 1;
        goto L6
    L8:
        return r3;
    }

    @Override // cz.msebera.android.httpclient.client.methods.HttpRequestBase, cz.msebera.android.httpclient.client.methods.HttpUriRequest
    public String getMethod() {
        return "OPTIONS";
    }

    public HttpOptions(URI r3) {
        setURI(r3);
    }

    public HttpOptions(String r3) {
        setURI(URI.create(r3));
    }
}
