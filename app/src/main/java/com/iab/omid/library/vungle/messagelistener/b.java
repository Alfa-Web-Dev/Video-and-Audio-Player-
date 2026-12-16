package com.iab.omid.library.vungle.messagelistener;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public interface b {
    String getListenerName();

    void onMessageReceived(String r3, JSONObject r4);

    void onWebMessageListenerUnsupported();
}
