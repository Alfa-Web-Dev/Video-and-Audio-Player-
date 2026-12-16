package com.google.api.client.googleapis.services;

import com.google.api.client.googleapis.batch.BatchRequest;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Strings;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractGoogleClient {
    static final Logger logger = null;
    private final String applicationName;
    private final String batchPath;
    private final GoogleClientRequestInitializer googleClientRequestInitializer;
    private final ObjectParser objectParser;
    private final HttpRequestFactory requestFactory;
    private final String rootUrl;
    private final String servicePath;
    private final boolean suppressPatternChecks;
    private final boolean suppressRequiredParameterChecks;

    public static abstract class Builder {
        String applicationName;
        String batchPath;
        GoogleClientRequestInitializer googleClientRequestInitializer;
        HttpRequestInitializer httpRequestInitializer;
        final ObjectParser objectParser;
        String rootUrl;
        String servicePath;
        boolean suppressPatternChecks;
        boolean suppressRequiredParameterChecks;
        final HttpTransport transport;

        protected Builder(HttpTransport r3, String r4, String r5, ObjectParser r6, HttpRequestInitializer r7) {
            this.transport = (HttpTransport) Preconditions.d(r3);
            this.objectParser = r6;
            setRootUrl(r4);
            setServicePath(r5);
            this.httpRequestInitializer = r7;
        }

        public final String getApplicationName() {
            return this.applicationName;
        }

        public final GoogleClientRequestInitializer getGoogleClientRequestInitializer() {
            return this.googleClientRequestInitializer;
        }

        public final HttpRequestInitializer getHttpRequestInitializer() {
            return this.httpRequestInitializer;
        }

        public ObjectParser getObjectParser() {
            return this.objectParser;
        }

        public final String getRootUrl() {
            return this.rootUrl;
        }

        public final String getServicePath() {
            return this.servicePath;
        }

        public final boolean getSuppressPatternChecks() {
            return this.suppressPatternChecks;
        }

        public final boolean getSuppressRequiredParameterChecks() {
            return this.suppressRequiredParameterChecks;
        }

        public final HttpTransport getTransport() {
            return this.transport;
        }

        public Builder setApplicationName(String r3) {
            this.applicationName = r3;
            return this;
        }

        public Builder setBatchPath(String r3) {
            this.batchPath = r3;
            return this;
        }

        public Builder setGoogleClientRequestInitializer(GoogleClientRequestInitializer r3) {
            this.googleClientRequestInitializer = r3;
            return this;
        }

        public Builder setHttpRequestInitializer(HttpRequestInitializer r3) {
            this.httpRequestInitializer = r3;
            return this;
        }

        public Builder setRootUrl(String r3) {
            this.rootUrl = AbstractGoogleClient.normalizeRootUrl(r3);
            return this;
        }

        public Builder setServicePath(String r3) {
            this.servicePath = AbstractGoogleClient.normalizeServicePath(r3);
            return this;
        }

        public Builder setSuppressAllChecks(boolean r3) {
            return setSuppressPatternChecks(true).setSuppressRequiredParameterChecks(true);
        }

        public Builder setSuppressPatternChecks(boolean r3) {
            this.suppressPatternChecks = r3;
            return this;
        }

        public Builder setSuppressRequiredParameterChecks(boolean r3) {
            this.suppressRequiredParameterChecks = r3;
            return this;
        }
    }

    static {
        logger = Logger.getLogger(AbstractGoogleClient.class.getName());
    }

    protected AbstractGoogleClient(Builder r3) {
        this.googleClientRequestInitializer = r3.googleClientRequestInitializer;
        this.rootUrl = normalizeRootUrl(r3.rootUrl);
        this.servicePath = normalizeServicePath(r3.servicePath);
        this.batchPath = r3.batchPath;
        if (Strings.a(r3.applicationName) == false) goto L5;
        logger.warning("Application name is not set. Call Builder#setApplicationName.");
    L5:
        this.applicationName = r3.applicationName;
        HttpRequestInitializer r4 = r3.httpRequestInitializer;
        if (r4 != null) goto L8;
        HttpRequestFactory r5 = r3.transport.c();
    L9:
        this.requestFactory = r5;
        this.objectParser = r3.objectParser;
        this.suppressPatternChecks = r3.suppressPatternChecks;
        this.suppressRequiredParameterChecks = r3.suppressRequiredParameterChecks;
        return;
    L8:
        r5 = r3.transport.d(r4);
        goto L9
    }

    static String normalizeRootUrl(String r3) {
        Preconditions.e(r3, "root URL cannot be null.");
        if (r3.endsWith("/") == false) goto L5;
        return r3;
    L5:
        return r3.concat("/");
    }

    static String normalizeServicePath(String r3) {
        Preconditions.e(r3, "service path cannot be null");
        if (r3.length() != 1) goto L7;
        Preconditions.b("/".equals(r3), "service path must equal \"/\" if it is of length 1.");
        return "";
    L7:
        if (r3.length() > 0) goto L9;
        return r3;
    L9:
        if (r3.endsWith("/") == true) goto L12;
        r3 = r3.concat("/");
    L12:
        if (r3.startsWith("/") == true) goto L14;
        return r3;
    L14:
        return r3.substring(1);
    }

    public final BatchRequest batch() {
        return batch(null);
    }

    public final String getApplicationName() {
        return this.applicationName;
    }

    public final String getBaseUrl() {
        String r3 = String.valueOf(this.rootUrl);
        String r4 = String.valueOf(this.servicePath);
        if (r4.length() == 0) goto L7;
        return r3.concat(r4);
    L7:
        return new String(r3);
    }

    public final GoogleClientRequestInitializer getGoogleClientRequestInitializer() {
        return this.googleClientRequestInitializer;
    }

    public ObjectParser getObjectParser() {
        return this.objectParser;
    }

    public final HttpRequestFactory getRequestFactory() {
        return this.requestFactory;
    }

    public final String getRootUrl() {
        return this.rootUrl;
    }

    public final String getServicePath() {
        return this.servicePath;
    }

    public final boolean getSuppressPatternChecks() {
        return this.suppressPatternChecks;
    }

    public final boolean getSuppressRequiredParameterChecks() {
        return this.suppressRequiredParameterChecks;
    }

    protected void initialize(AbstractGoogleClientRequest r3) {
        if (getGoogleClientRequestInitializer() == null) goto L6;
        getGoogleClientRequestInitializer().initialize(r3);
        return;
    }

    public final BatchRequest batch(HttpRequestInitializer r5) {
        BatchRequest r3 = new BatchRequest(getRequestFactory().f(), r5);
        String r4 = String.valueOf(getRootUrl());
        String r6 = String.valueOf(this.batchPath);
        if (r6.length() == 0) goto L5;
        String r7 = r4.concat(r6);
    L6:
        r3.b(new GenericUrl(r7));
        return r3;
    L5:
        r7 = new String(r4);
        goto L6
    }
}
