package com.google.android.play.core.hsdp.service;

import android.os.IBinder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
interface zzr {
    void a(List r3, HsdpDeepLinkService.HsdpPrewarmListener r4);

    void b(String r3, String r4, IBinder r5, int r6, int r7, boolean r8, boolean r9, long r10, HsdpDeepLinkService.HsdpDeepLinkServiceListener r11, byte[] r12);

    void zzc(String r3);

    boolean zzf();

    boolean zzg(String r3);
}
