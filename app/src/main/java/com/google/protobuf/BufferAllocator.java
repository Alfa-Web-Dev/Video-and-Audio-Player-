package com.google.protobuf;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
abstract class BufferAllocator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BufferAllocator f45131a = null;

    static {
        f45131a = new AnonymousClass1();
    }

    BufferAllocator() {
    }

    public abstract AllocatedBuffer a(int r3);

    public abstract AllocatedBuffer b(int r3);
}
