package org.jacoco.core.internal;

import java.io.FilterInputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class Pack200Streams {

    private static class NoCloseInput extends FilterInputStream {
        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
