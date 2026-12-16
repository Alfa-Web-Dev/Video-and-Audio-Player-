package com.google.firebase.iid;

/* JADX INFO: loaded from: classes4.dex */
final class InstanceIdResultImpl implements InstanceIdResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44032b;

    InstanceIdResultImpl(String r3, String r4) {
        this.f44031a = r3;
        this.f44032b = r4;
    }

    @Override // com.google.firebase.iid.InstanceIdResult
    public String getToken() {
        return this.f44032b;
    }
}
