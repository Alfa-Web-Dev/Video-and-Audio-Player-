package com.airbnb.lottie.network;

import androidx.annotation.RestrictTo;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DefaultLottieNetworkFetcher implements LottieNetworkFetcher {
    public DefaultLottieNetworkFetcher() {
    }

    @Override // com.airbnb.lottie.network.LottieNetworkFetcher
    public LottieFetchResult a(String r3) {
        HttpURLConnection r4 = (HttpURLConnection) new URL(r3).openConnection();
        r4.setRequestMethod("GET");
        r4.connect();
        return new DefaultLottieFetchResult(r4);
    }
}
