package com.google.api.client.googleapis.services.json;

import com.google.api.client.googleapis.services.AbstractGoogleClient;
import com.google.api.client.googleapis.services.GoogleClientRequestInitializer;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.util.ObjectParser;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractGoogleJsonClient extends AbstractGoogleClient {

    public static abstract class Builder extends AbstractGoogleClient.Builder {
        protected Builder(HttpTransport r7, JsonFactory r8, String r9, String r10, HttpRequestInitializer r11, boolean r12) {
            JsonObjectParser.Builder r3 = new JsonObjectParser.Builder(r8);
            if (r12 == false) goto L5;
            Collection r13 = Arrays.asList(new String[]{"data", "error"});
        L6:
            super(r7, r9, r10, r3.b(r13).a(), r11);
            return;
        L5:
            r13 = Collections.EMPTY_SET;
            goto L6
        }

        public final JsonFactory getJsonFactory() {
            return getObjectParser().b();
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public /* bridge */ /* synthetic */ ObjectParser getObjectParser() {
            return getObjectParser();
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public Builder setApplicationName(String r3) {
            return (Builder) super.setApplicationName(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public Builder setGoogleClientRequestInitializer(GoogleClientRequestInitializer r3) {
            return (Builder) super.setGoogleClientRequestInitializer(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public Builder setHttpRequestInitializer(HttpRequestInitializer r3) {
            return (Builder) super.setHttpRequestInitializer(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public /* bridge */ /* synthetic */ AbstractGoogleClient.Builder setRootUrl(String r3) {
            return setRootUrl(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public /* bridge */ /* synthetic */ AbstractGoogleClient.Builder setServicePath(String r3) {
            return setServicePath(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public Builder setSuppressAllChecks(boolean r3) {
            return (Builder) super.setSuppressAllChecks(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public /* bridge */ /* synthetic */ AbstractGoogleClient.Builder setSuppressPatternChecks(boolean r3) {
            return setSuppressPatternChecks(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public /* bridge */ /* synthetic */ AbstractGoogleClient.Builder setSuppressRequiredParameterChecks(boolean r3) {
            return setSuppressRequiredParameterChecks(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public final JsonObjectParser getObjectParser() {
            return (JsonObjectParser) super.getObjectParser();
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public Builder setRootUrl(String r3) {
            return (Builder) super.setRootUrl(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public Builder setServicePath(String r3) {
            return (Builder) super.setServicePath(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public Builder setSuppressPatternChecks(boolean r3) {
            return (Builder) super.setSuppressPatternChecks(r3);
        }

        @Override // com.google.api.client.googleapis.services.AbstractGoogleClient.Builder
        public Builder setSuppressRequiredParameterChecks(boolean r3) {
            return (Builder) super.setSuppressRequiredParameterChecks(r3);
        }
    }

    protected AbstractGoogleJsonClient(Builder r3) {
        super(r3);
    }

    public final JsonFactory getJsonFactory() {
        return getObjectParser().b();
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClient
    public /* bridge */ /* synthetic */ ObjectParser getObjectParser() {
        return getObjectParser();
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClient
    public JsonObjectParser getObjectParser() {
        return (JsonObjectParser) super.getObjectParser();
    }
}
