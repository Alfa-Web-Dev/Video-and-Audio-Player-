package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface HsdpDeepLinkService {

    public interface AffordanceListener {
        void onError(String r3);

        void onStop();
    }

    public interface HsdpDeepLinkServiceListener {
        void onAffordanceEnded();

        void onAffordanceStarted();

        void onDeepLinkStarted();

        void onDismissed(Bundle r3);

        void onError(Bundle r3);

        void onShown(Bundle r3);
    }

    public interface HsdpPrewarmListener {
        void onCompleted(Bundle r3);

        void onError(Bundle r3);
    }

    void a(String r3, String r4, HsdpDeepLinkServiceListener r5, Map r6, boolean r7);

    void b(String r3);

    void c(List r3, HsdpPrewarmListener r4);
}
