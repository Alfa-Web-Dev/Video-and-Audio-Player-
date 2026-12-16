package com.google.api.client.googleapis.services;

/* JADX INFO: loaded from: classes4.dex */
public class CommonGoogleClientRequestInitializer implements GoogleClientRequestInitializer {
    private final String key;
    private final String userIp;

    public CommonGoogleClientRequestInitializer() {
        this(null);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getUserIp() {
        return this.userIp;
    }

    @Override // com.google.api.client.googleapis.services.GoogleClientRequestInitializer
    public void initialize(AbstractGoogleClientRequest r3) {
        String r4 = this.key;
        if (r4 == null) goto L5;
        r3.put("key", r4);
    L5:
        String r5 = this.userIp;
        if (r5 == null) goto L9;
        r3.put("userIp", r5);
        return;
    }

    public CommonGoogleClientRequestInitializer(String r3) {
        this(r3, null);
    }

    public CommonGoogleClientRequestInitializer(String r3, String r4) {
        this.key = r3;
        this.userIp = r4;
    }
}
