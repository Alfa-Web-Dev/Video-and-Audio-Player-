package com.google.firebase.database.connection;

/* JADX INFO: loaded from: classes4.dex */
public interface ConnectionTokenProvider {

    public interface GetTokenCallback {
        void onError(String r3);

        void onSuccess(String r3);
    }

    void a(boolean r3, GetTokenCallback r4);
}
