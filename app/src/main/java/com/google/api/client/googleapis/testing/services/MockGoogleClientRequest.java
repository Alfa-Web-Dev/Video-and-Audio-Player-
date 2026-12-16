package com.google.api.client.googleapis.testing.services;

import com.google.api.client.googleapis.services.AbstractGoogleClientRequest;
import com.google.api.client.util.Beta;
import com.google.api.client.util.GenericData;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class MockGoogleClientRequest<T> extends AbstractGoogleClientRequest<T> {
    public MockGoogleClientRequest e(String r3, Object r4) {
        return (MockGoogleClientRequest) super.set(r3, r4);
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClientRequest, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ AbstractGoogleClientRequest set(String r3, Object r4) {
        return e(r3, r4);
    }

    @Override // com.google.api.client.googleapis.services.AbstractGoogleClientRequest, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return e(r3, r4);
    }
}
