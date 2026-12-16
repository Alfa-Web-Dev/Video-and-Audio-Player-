package com.unity3d.services.core.configuration;

/* JADX INFO: loaded from: classes6.dex */
public interface IInitializationNotificationCenter {
    void addListener(IInitializationListener r3);

    void removeListener(IInitializationListener r3);

    void triggerOnSdkInitializationFailed(String r3, ErrorState r4, int r5);

    void triggerOnSdkInitialized();
}
