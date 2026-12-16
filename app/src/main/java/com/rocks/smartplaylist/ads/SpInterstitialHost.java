package com.rocks.smartplaylist.ads;

import j1.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/rocks/smartplaylist/ads/SpInterstitialHost;", "", "Lkotlin/Function0;", "", "onDone", "m0", "(Lkotlin/jvm/functions/Function0;)V", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SpInterstitialHost {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Unit a() {
            return c();
        }

        public static /* synthetic */ void b(SpInterstitialHost r3, Function0 r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 1) == 0) goto L6;
            r4 = new a();
        L6:
            r3.m0(r4);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showTransitionInterstitial");
        }

        private static Unit c() {
            return Unit.f86163a;
        }
    }

    void m0(Function0 r3);
}
