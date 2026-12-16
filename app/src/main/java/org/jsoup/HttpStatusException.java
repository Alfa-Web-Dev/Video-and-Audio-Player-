package org.jsoup;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class HttpStatusException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f98973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f98974b;

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ". Status=" + this.f98973a + ", URL=" + this.f98974b;
    }
}
