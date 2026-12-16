package ads_mobile_sdk;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class ta implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f15235a;

    public ta(ok1 r3) {
        this.f15235a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return (File) ou2.c(((Context) this.f15235a.get()).getDir("yqzdkcache", 0));
    }
}
