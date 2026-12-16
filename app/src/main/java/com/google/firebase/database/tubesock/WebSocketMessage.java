package com.google.firebase.database.tubesock;

/* JADX INFO: loaded from: classes4.dex */
public class WebSocketMessage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f43714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f43715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f43716c;

    public WebSocketMessage(byte[] r3) {
        this.f43714a = r3;
        this.f43716c = 2;
    }

    public String a() {
        return this.f43715b;
    }

    public WebSocketMessage(String r3) {
        this.f43715b = r3;
        this.f43716c = 1;
    }
}
