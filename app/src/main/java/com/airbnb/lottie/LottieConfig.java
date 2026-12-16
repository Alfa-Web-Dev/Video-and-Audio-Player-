package com.airbnb.lottie;

import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class LottieConfig {

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieConfig$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {

        /* JADX INFO: renamed from: com.airbnb.lottie.LottieConfig$Builder$1, reason: invalid class name */
        class AnonymousClass1 implements LottieNetworkCacheProvider {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ File f22438a;

            @Override // com.airbnb.lottie.network.LottieNetworkCacheProvider
            public File a() {
                if (this.f22438a.isDirectory() == false) goto L7;
                return this.f22438a;
            L7:
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        /* JADX INFO: renamed from: com.airbnb.lottie.LottieConfig$Builder$2, reason: invalid class name */
        class AnonymousClass2 implements LottieNetworkCacheProvider {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ LottieNetworkCacheProvider f22439a;

            @Override // com.airbnb.lottie.network.LottieNetworkCacheProvider
            public File a() {
                File r3 = this.f22439a.a();
                if (r3.isDirectory() == false) goto L6;
                return r3;
            L6:
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }
    }
}
