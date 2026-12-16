package com.bytedance.sdk.component.nf.qam;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cd implements Closeable {
    public cd() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract String jdl() throws IOException;

    public abstract int lej();

    public abstract long nf();

    public abstract Map<String, List<String>> nih();

    public abstract wc no();

    public abstract long qam();

    public abstract nih qgq();

    public abstract boolean sh();

    public abstract qi wc();

    public abstract String xi();
}
