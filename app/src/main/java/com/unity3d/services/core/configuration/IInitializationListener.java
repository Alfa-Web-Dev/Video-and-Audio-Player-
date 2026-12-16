package com.unity3d.services.core.configuration;

/* JADX INFO: loaded from: classes6.dex */
public interface IInitializationListener {
    void onSdkInitializationFailed(String r3, ErrorState r4, int r5);

    void onSdkInitialized();
}
