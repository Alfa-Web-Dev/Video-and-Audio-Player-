package com.google.api.client.testing.util;

import com.google.api.client.util.Beta;
import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class TestableByteArrayInputStream extends ByteArrayInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f35504a;

    public TestableByteArrayInputStream(byte[] r3) {
        super(r3);
    }

    @Override // java.io.ByteArrayInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f35504a = true;
    }
}
