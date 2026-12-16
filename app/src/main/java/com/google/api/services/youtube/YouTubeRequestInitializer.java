package com.google.api.services.youtube;

import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest;
import com.google.api.client.googleapis.services.json.CommonGoogleJsonClientRequestInitializer;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class YouTubeRequestInitializer extends CommonGoogleJsonClientRequestInitializer {
    public YouTubeRequestInitializer() {
    }

    @Override // com.google.api.client.googleapis.services.json.CommonGoogleJsonClientRequestInitializer
    public final void initializeJsonRequest(AbstractGoogleJsonClientRequest<?> r3) throws IOException {
        super.initializeJsonRequest(r3);
        initializeYouTubeRequest((YouTubeRequest) r3);
    }

    protected void initializeYouTubeRequest(YouTubeRequest<?> r3) throws IOException {
    }

    public YouTubeRequestInitializer(String r3) {
        super(r3);
    }

    public YouTubeRequestInitializer(String r3, String r4) {
        super(r3, r4);
    }
}
