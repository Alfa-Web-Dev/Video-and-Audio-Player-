package org.chromium.net;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes7.dex */
public final class ChromiumNetworkAdapter {
    private ChromiumNetworkAdapter() {
    }

    public static URLConnection openConnection(URL r3, java.net.Proxy r4, NetworkTrafficAnnotationTag r5) throws IOException {
        return r3.openConnection(r4);
    }

    public static InputStream openStream(URL r3, NetworkTrafficAnnotationTag r4) throws IOException {
        return r3.openStream();
    }

    public static URLConnection openConnection(URL r3, NetworkTrafficAnnotationTag r4) throws IOException {
        return r3.openConnection();
    }
}
