package com.google.firebase.iid.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public interface FirebaseInstanceIdInternal {

    @KeepForSdk
    public interface NewTokenListener {
        void a(String r3);
    }

    Task a();

    void b(NewTokenListener r3);

    String getToken();
}
