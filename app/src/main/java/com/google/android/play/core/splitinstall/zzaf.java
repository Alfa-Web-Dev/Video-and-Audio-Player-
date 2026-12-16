package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.play.core.splitinstall.internal.zzcb;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaf implements zzcb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzcb f34858a;

    public zzaf(zzcb r3) {
        this.f34858a = r3;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzcb, com.google.android.play.core.splitinstall.internal.zzby
    public final /* bridge */ /* synthetic */ Object zza() {
        Context r3 = ((zzad) this.f34858a).a();
        Bundle r4 = r3.getPackageManager().getApplicationInfo(r3.getPackageName(), 128).metaData;     // Catch: PackageManager.NameNotFoundException -> L11
        if (r4 == null) goto L10;
        String r5 = r4.getString("local_testing_dir");
        if (r5 == null) goto L10;
        return new File(r3.getExternalFilesDir(null), r5);
    L10:
        return null;
    }
}
