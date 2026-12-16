package com.google.api.client.googleapis.util;

import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.Beta;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public final class Utils {

    private static class JsonFactoryInstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final JsonFactory f35163a = null;

        static {
            f35163a = new JacksonFactory();
        }
    }

    private static class TransportInstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final HttpTransport f35164a = null;

        static {
            f35164a = new NetHttpTransport();
        }
    }
}
