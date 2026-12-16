package com.bykv.vk.openvk.preload.geckox.e.a;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f25769a;

    public a(File r3) {
        this.f25769a = r3;
    }

    protected abstract InputStream a(File r3, String r4) throws IOException;

    public final InputStream a(String r3) throws IOException {
        return a(this.f25769a, r3);
    }

    protected abstract boolean b(File r3, String r4) throws IOException;

    public final boolean b(String r3) throws IOException {
        return b(this.f25769a, r3);
    }
}
