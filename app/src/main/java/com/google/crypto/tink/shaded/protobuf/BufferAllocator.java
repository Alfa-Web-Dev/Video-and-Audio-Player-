package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
abstract class BufferAllocator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BufferAllocator f40048a = null;

    static {
        f40048a = new AnonymousClass1();
    }

    BufferAllocator() {
    }

    public abstract AllocatedBuffer a(int r3);

    public abstract AllocatedBuffer b(int r3);
}
