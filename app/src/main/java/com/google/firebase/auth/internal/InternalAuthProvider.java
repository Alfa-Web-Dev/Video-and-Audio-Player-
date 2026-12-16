package com.google.firebase.auth.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.firebase.internal.InternalTokenProvider;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public interface InternalAuthProvider extends InternalTokenProvider {
    Task a(boolean r3);

    void b(IdTokenListener r3);
}
