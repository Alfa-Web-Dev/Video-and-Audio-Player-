package org.jsoup;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class UnsupportedMimeTypeException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f98975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f98976b;

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ". Mimetype=" + this.f98975a + ", URL=" + this.f98976b;
    }
}
