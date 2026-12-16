package com.facebook.ads.redexgen.X;

import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class A3 implements WC {
    public final /* synthetic */ A6 A00;

    public A3(final A6 val$separatorMatcher) {
        this.A00 = val$separatorMatcher;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.4k] */
    private final C06404k A00(final WA splitter, final CharSequence toSplit) {
        return new C06404k(this, splitter, toSplit);
    }

    @Override // com.facebook.ads.redexgen.X.WC
    public final /* bridge */ /* synthetic */ Iterator ABT(WA splitter, final CharSequence toSplit) {
        return A00(splitter, toSplit);
    }
}
