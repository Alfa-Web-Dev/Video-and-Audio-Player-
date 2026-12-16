package com.google.api.client.googleapis.services;

import com.google.api.client.googleapis.MethodOverride;
import com.google.api.client.googleapis.batch.BatchCallback;
import com.google.api.client.googleapis.batch.BatchRequest;
import com.google.api.client.googleapis.media.MediaHttpDownloader;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.api.client.http.AbstractInputStreamContent;
import com.google.api.client.http.EmptyContent;
import com.google.api.client.http.GZipEncoding;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.http.HttpResponseInterceptor;
import com.google.api.client.http.UriTemplate;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Preconditions;
import cz.msebera.android.httpclient.client.methods.HttpPatch;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractGoogleClientRequest<T> extends GenericData {
    public static final String USER_AGENT_SUFFIX = "Google-API-Java-Client";
    private final AbstractGoogleClient abstractGoogleClient;
    private boolean disableGZipContent;
    private MediaHttpDownloader downloader;
    private final HttpContent httpContent;
    private HttpHeaders lastResponseHeaders;
    private int lastStatusCode;
    private String lastStatusMessage;
    private HttpHeaders requestHeaders;
    private final String requestMethod;
    private Class<T> responseClass;
    private MediaHttpUploader uploader;
    private final String uriTemplate;

    protected AbstractGoogleClientRequest(AbstractGoogleClient r3, String r4, String r5, HttpContent r6, Class r7) {
        this.requestHeaders = new HttpHeaders();
        this.lastStatusCode = -1;
        this.responseClass = (Class) Preconditions.d(r7);
        this.abstractGoogleClient = (AbstractGoogleClient) Preconditions.d(r3);
        this.requestMethod = (String) Preconditions.d(r4);
        this.uriTemplate = (String) Preconditions.d(r5);
        this.httpContent = r6;
        String r8 = r3.getApplicationName();
        if (r8 == null) goto L6;
        HttpHeaders r9 = this.requestHeaders;
        StringBuilder r10 = new StringBuilder((r8.length() + 1) + USER_AGENT_SUFFIX.length());
        r10.append(r8);
        r10.append(" ");
        r10.append(USER_AGENT_SUFFIX);
        r9.P(r10.toString());
        return;
    L6:
        this.requestHeaders.P(USER_AGENT_SUFFIX);
    }

    private HttpRequest b(boolean r5) {
        boolean r3 = false;
        if (this.uploader != null) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.a(r4);
        if (r5 == true) goto L9;
    L10:
        r3 = true;
    L11:
        Preconditions.a(r3);
        if (r5 == false) goto L14;
        String r6 = "HEAD";
    L15:
        final HttpRequest r7 = getAbstractGoogleClient().getRequestFactory().d(r6, buildHttpRequestUrl(), this.httpContent);
        new MethodOverride().a(r7);
        r7.v(getAbstractGoogleClient().getObjectParser());
        if (this.httpContent == null) goto L18;
    L24:
        r7.e().putAll(this.requestHeaders);
        if (this.disableGZipContent == true) goto L27;
        r7.s(new GZipEncoding());
    L27:
        final HttpResponseInterceptor r8 = r7.k();
        r7.x(new AnonymousClass1(this, r8, r7));
        return r7;
    L18:
        if (this.requestMethod.equals("POST") == false) goto L20;
    L23:
        r7.r(new EmptyContent());
        goto L24
    L20:
        if (this.requestMethod.equals("PUT") == true) goto L23;
        if (this.requestMethod.equals(HttpPatch.METHOD_NAME) == false) goto L24;
    L14:
        r6 = this.requestMethod;
        goto L15
    L9:
        if (this.requestMethod.equals("GET") == false) goto L11;
    L5:
        r4 = false;
        goto L6
    }

    private HttpResponse c(boolean r4) {
        if (this.uploader != null) goto L5;
        HttpResponse r5 = b(r4).a();
    L12:
        this.lastResponseHeaders = r5.f();
        this.lastStatusCode = r5.h();
        this.lastStatusMessage = r5.i();
        return r5;
    L5:
        GenericUrl r6 = buildHttpRequestUrl();
        boolean r3 = getAbstractGoogleClient().getRequestFactory().d(this.requestMethod, r6, this.httpContent).l();
        r5 = this.uploader.l(this.requestHeaders).k(this.disableGZipContent).p(r6);
        r5.g().v(getAbstractGoogleClient().getObjectParser());
        if (r3 == false) goto L12;
        if (r5.l() == true) goto L12;
        throw newExceptionOnError(r5);
    }

    public HttpRequest buildHttpRequest() throws IOException {
        return b(false);
    }

    public GenericUrl buildHttpRequestUrl() {
        return new GenericUrl(UriTemplate.b(this.abstractGoogleClient.getBaseUrl(), this.uriTemplate, this, true));
    }

    protected HttpRequest buildHttpRequestUsingHead() throws IOException {
        return b(true);
    }

    protected final void checkRequiredParameter(Object r3, String r4) {
        if (this.abstractGoogleClient.getSuppressRequiredParameterChecks() == true) goto L7;
        if (r3 != null) goto L7;
        boolean r5 = false;
    L8:
        Preconditions.c(r5, "Required parameter %s must be specified", new Object[]{r4});
        return;
    L7:
        r5 = true;
        goto L8
    }

    public T execute() throws IOException {
        return (T) executeUnparsed().m(this.responseClass);
    }

    public void executeAndDownloadTo(OutputStream r3) throws IOException {
        executeUnparsed().b(r3);
    }

    public InputStream executeAsInputStream() throws IOException {
        return executeUnparsed().c();
    }

    protected HttpResponse executeMedia() throws IOException {
        set("alt", "media");
        return executeUnparsed();
    }

    protected void executeMediaAndDownloadTo(OutputStream r4) throws IOException {
        MediaHttpDownloader r3 = this.downloader;
        if (r3 != null) goto L6;
        executeMedia().b(r4);
        return;
    L6:
        r3.a(buildHttpRequestUrl(), this.requestHeaders, r4);
    }

    protected InputStream executeMediaAsInputStream() throws IOException {
        return executeMedia().c();
    }

    public HttpResponse executeUnparsed() throws IOException {
        return c(false);
    }

    protected HttpResponse executeUsingHead() throws IOException {
        if (this.uploader != null) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.a(r3);
        HttpResponse r4 = c(true);
        r4.k();
        return r4;
    L5:
        r3 = false;
        goto L6
    }

    public AbstractGoogleClient getAbstractGoogleClient() {
        return this.abstractGoogleClient;
    }

    public final boolean getDisableGZipContent() {
        return this.disableGZipContent;
    }

    public final HttpContent getHttpContent() {
        return this.httpContent;
    }

    public final HttpHeaders getLastResponseHeaders() {
        return this.lastResponseHeaders;
    }

    public final int getLastStatusCode() {
        return this.lastStatusCode;
    }

    public final String getLastStatusMessage() {
        return this.lastStatusMessage;
    }

    public final MediaHttpDownloader getMediaHttpDownloader() {
        return this.downloader;
    }

    public final MediaHttpUploader getMediaHttpUploader() {
        return this.uploader;
    }

    public final HttpHeaders getRequestHeaders() {
        return this.requestHeaders;
    }

    public final String getRequestMethod() {
        return this.requestMethod;
    }

    public final Class<T> getResponseClass() {
        return this.responseClass;
    }

    public final String getUriTemplate() {
        return this.uriTemplate;
    }

    protected final void initializeMediaDownload() {
        HttpRequestFactory r3 = this.abstractGoogleClient.getRequestFactory();
        this.downloader = new MediaHttpDownloader(r3.f(), r3.e());
    }

    protected final void initializeMediaUpload(AbstractInputStreamContent r4) {
        HttpRequestFactory r3 = this.abstractGoogleClient.getRequestFactory();
        MediaHttpUploader r5 = new MediaHttpUploader(r4, r3.f(), r3.e());
        this.uploader = r5;
        r5.m(this.requestMethod);
        HttpContent r6 = this.httpContent;
        if (r6 == null) goto L6;
        this.uploader.n(r6);
        return;
    }

    protected IOException newExceptionOnError(HttpResponse r3) {
        return new HttpResponseException(r3);
    }

    public final <E> void queue(BatchRequest r3, Class<E> r4, BatchCallback<T, E> r5) throws IOException {
        if (this.uploader != null) goto L5;
        boolean r6 = true;
    L6:
        Preconditions.b(r6, "Batching media requests is not supported");
        r3.a(buildHttpRequest(), getResponseClass(), r4, r5);
        return;
    L5:
        r6 = false;
        goto L6
    }

    @Override // com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return set(r3, r4);
    }

    public AbstractGoogleClientRequest setDisableGZipContent(boolean r3) {
        this.disableGZipContent = r3;
        return this;
    }

    public AbstractGoogleClientRequest setRequestHeaders(HttpHeaders r3) {
        this.requestHeaders = r3;
        return this;
    }

    @Override // com.google.api.client.util.GenericData
    public AbstractGoogleClientRequest set(String r3, Object r4) {
        return (AbstractGoogleClientRequest) super.set(r3, r4);
    }
}
