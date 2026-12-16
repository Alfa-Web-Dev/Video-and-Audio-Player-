package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.util.AndroidBundleTypeAdapterFactory;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l71 implements gt0 {
    public l71() {
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        Gson r3 = new GsonBuilder().registerTypeAdapterFactory(new AndroidBundleTypeAdapterFactory()).create();
        Intrinsics.g(r3, "create(...)");
        return (Gson) ou2.c(r3);
    }
}
