package org.chromium.net.apihelpers;

import java.io.File;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes7.dex */
final class zzf implements zzi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ File f97706a;

    zzf(File r3) {
        this.f97706a = r3;
    }

    @Override // org.chromium.net.apihelpers.zzi
    public final FileChannel zza() {
        return new FileInputStream(this.f97706a).getChannel();
    }
}
