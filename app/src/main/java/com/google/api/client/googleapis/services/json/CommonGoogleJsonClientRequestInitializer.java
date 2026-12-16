package com.google.api.client.googleapis.services.json;

import com.google.api.client.googleapis.services.AbstractGoogleClientRequest;
import com.google.api.client.googleapis.services.CommonGoogleClientRequestInitializer;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class CommonGoogleJsonClientRequestInitializer extends CommonGoogleClientRequestInitializer {
    public CommonGoogleJsonClientRequestInitializer() {
    }

    @Override // com.google.api.client.googleapis.services.CommonGoogleClientRequestInitializer, com.google.api.client.googleapis.services.GoogleClientRequestInitializer
    public final void initialize(AbstractGoogleClientRequest<?> r3) throws IOException {
        super.initialize(r3);
        initializeJsonRequest((AbstractGoogleJsonClientRequest) r3);
    }

    protected void initializeJsonRequest(AbstractGoogleJsonClientRequest r3) {
    }

    public CommonGoogleJsonClientRequestInitializer(String r3) {
        super(r3);
    }

    public CommonGoogleJsonClientRequestInitializer(String r3, String r4) {
        super(r3, r4);
    }
}
