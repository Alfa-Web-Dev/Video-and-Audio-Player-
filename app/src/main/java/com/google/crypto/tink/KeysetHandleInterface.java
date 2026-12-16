package com.google.crypto.tink;

/* JADX INFO: loaded from: classes4.dex */
public interface KeysetHandleInterface {

    public interface Entry {
        int getId();

        Key getKey();

        KeyStatus getStatus();

        boolean r();
    }

    Entry a(int r3);

    Entry b();

    Annotations c(Class r3);

    int size();
}
