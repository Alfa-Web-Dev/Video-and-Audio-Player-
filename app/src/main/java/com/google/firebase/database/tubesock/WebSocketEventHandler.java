package com.google.firebase.database.tubesock;

/* JADX INFO: loaded from: classes4.dex */
public interface WebSocketEventHandler {
    void a(WebSocketMessage r3);

    void c(WebSocketException r3);

    void d();

    void onClose();
}
