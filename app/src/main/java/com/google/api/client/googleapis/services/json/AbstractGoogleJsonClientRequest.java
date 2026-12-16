package com.google.api.client.googleapis.services.json;

import com.google.api.client.googleapis.batch.BatchRequest;
import com.google.api.client.googleapis.batch.json.JsonBatchCallback;
import com.google.api.client.googleapis.json.GoogleJsonErrorContainer;
import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.client.googleapis.services.AbstractGoogleClient;
import com.google.api.client.googleapis.services.AbstractGoogleClientRequest;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.json.JsonHttpContent;
import com.google.api.client.util.GenericData;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractGoogleJsonClientRequest<T> extends AbstractGoogleClientRequest<T> {
    private final Object jsonContent;

    protected AbstractGoogleJsonClientRequest(AbstractGoogleJsonClient r8, String r9, String r10, Object r11, Class r12) {
        JsonHttpContent r3 = null;
        String r4 = null;
        if (r11 == null) goto L10;
        JsonHttpContent r5 = new JsonHttpContent(r8.getJsonFactory(), r11);
        if (r8.getObjectParser().c().isEmpty() == true) goto L9;
        r4 = "data";
    L9:
        r3 = r5.f(r4);
    L10:
        super(r8, r9, r10, r3, r12);
        this.jsonContent = r11;
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClientRequest
    public /* bridge */ /* synthetic */ AbstractGoogleClient getAbstractGoogleClient() {
        return getAbstractGoogleClient();
    }

    public Object getJsonContent() {
        return this.jsonContent;
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClientRequest
    protected /* bridge */ /* synthetic */ IOException newExceptionOnError(HttpResponse r3) {
        return newExceptionOnError(r3);
    }

    public final void queue(BatchRequest r3, JsonBatchCallback<T> r4) throws IOException {
        super.queue(r3, GoogleJsonErrorContainer.class, r4);
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClientRequest, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ AbstractGoogleClientRequest set(String r3, Object r4) {
        return set(r3, r4);
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClientRequest
    public AbstractGoogleJsonClientRequest setDisableGZipContent(boolean r3) {
        return (AbstractGoogleJsonClientRequest) super.setDisableGZipContent(r3);
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClientRequest
    public AbstractGoogleJsonClientRequest setRequestHeaders(HttpHeaders r3) {
        return (AbstractGoogleJsonClientRequest) super.setRequestHeaders(r3);
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClientRequest
    public AbstractGoogleJsonClient getAbstractGoogleClient() {
        return (AbstractGoogleJsonClient) super.getAbstractGoogleClient();
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClientRequest
    protected GoogleJsonResponseException newExceptionOnError(HttpResponse r3) {
        return GoogleJsonResponseException.f(getAbstractGoogleClient().getJsonFactory(), r3);
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClientRequest, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return set(r3, r4);
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClientRequest, com.google.api.client.util.GenericData
    public AbstractGoogleJsonClientRequest set(String r3, Object r4) {
        return (AbstractGoogleJsonClientRequest) super.set(r3, r4);
    }
}
