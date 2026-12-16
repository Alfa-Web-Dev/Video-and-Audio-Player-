package com.google.firebase.messaging.reporting;

import com.google.firebase.messaging.ProtoEncoderDoNotUse;

/* JADX INFO: loaded from: classes4.dex */
public final class MessagingClientEventExtension {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final MessagingClientEventExtension f44419b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MessagingClientEvent f44420a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MessagingClientEvent f44421a;

        Builder() {
            this.f44421a = null;
        }

        public MessagingClientEventExtension a() {
            return new MessagingClientEventExtension(this.f44421a);
        }

        public Builder b(MessagingClientEvent r3) {
            this.f44421a = r3;
            return this;
        }
    }

    static {
        f44419b = new Builder().a();
    }

    MessagingClientEventExtension(MessagingClientEvent r3) {
        this.f44420a = r3;
    }

    public static Builder b() {
        return new Builder();
    }

    public MessagingClientEvent a() {
        return this.f44420a;
    }

    public byte[] c() {
        return ProtoEncoderDoNotUse.a(this);
    }
}
