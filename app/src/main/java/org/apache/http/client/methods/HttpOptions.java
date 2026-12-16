package org.apache.http.client.methods;

import java.net.URI;
import java.util.HashSet;
import java.util.Set;
import org.apache.http.HeaderElement;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpResponse;
import org.apache.http.annotation.NotThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class HttpOptions extends HttpRequestBase {
    public static final String METHOD_NAME = "OPTIONS";

    public HttpOptions() {
    }

    public Set<String> getAllowedMethods(HttpResponse r6) {
        if (r6 == null) goto L11;
        HeaderIterator r7 = r6.headerIterator("Allow");
        HashSet r3 = new HashSet();
    L5:
        if (r7.hasNext() == false) goto L9;
        HeaderElement[] r4 = r7.nextHeader().getElements();
        int r5 = r4.length;
        int r8 = 0;
    L7:
        if (r8 >= r5) goto L5;
        r3.add(r4[r8].getName());
        r8 = r8 + 1;
        goto L7
    L9:
        return r3;
    L11:
        throw new IllegalArgumentException("HTTP response may not be null");
    }

    @Override // org.apache.http.client.methods.HttpRequestBase, org.apache.http.client.methods.HttpUriRequest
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
