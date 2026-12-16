package com.google.firebase.database.core;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public interface TokenProvider {

    public interface GetTokenCompletionListener {
        void onError(String r3);

        void onSuccess(String r3);
    }

    public interface TokenChangeListener {
    }

    void a(ExecutorService r3, TokenChangeListener r4);

    void b(boolean r3, GetTokenCompletionListener r4);
}
