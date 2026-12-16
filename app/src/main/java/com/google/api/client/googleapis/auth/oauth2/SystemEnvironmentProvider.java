package com.google.api.client.googleapis.auth.oauth2;

/* JADX INFO: loaded from: classes4.dex */
class SystemEnvironmentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final SystemEnvironmentProvider f35051a = null;

    static {
        f35051a = new SystemEnvironmentProvider();
    }

    SystemEnvironmentProvider() {
    }

    String a(String r3) {
        return System.getenv(r3);
    }
}
