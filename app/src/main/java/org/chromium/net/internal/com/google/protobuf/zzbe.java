package org.chromium.net.internal.com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class zzbe extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f98401a;

    public zzbe(IOException r3) {
        super(r3.getMessage(), r3);
    }

    final void d() {
        this.f98401a = true;
    }

    final boolean g() {
        return this.f98401a;
    }

    public zzbe(String r3) {
        super(r3);
    }

    public zzbe(String r3, IOException r4) {
        super("Unable to parse map entry.", r4);
    }
}
