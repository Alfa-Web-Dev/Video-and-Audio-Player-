package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.ChildKey;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;

/* JADX INFO: loaded from: classes4.dex */
public class Constants {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ChildKey f43155a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ChildKey f43156b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ChildKey f43157c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ChildKey f43158d = null;

    static {
        f43155a = ChildKey.f(".info");
        f43156b = ChildKey.f("serverTimeOffset");
        f43157c = ChildKey.f("authenticated");
        f43158d = ChildKey.f(AndroidDynamicDeviceInfoDataSource.USB_EXTRA_CONNECTED);
    }
}
