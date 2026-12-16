package org.hamcrest.core;

import org.hamcrest.Description;

/* JADX INFO: loaded from: classes7.dex */
public class AnyOf<T> extends ShortcutCombination<T> {
    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        d(r3, "or");
    }

    @Override // org.hamcrest.Matcher
    public boolean c(Object r3) {
        return f(r3, true);
    }

    @Override // org.hamcrest.core.ShortcutCombination
    public /* bridge */ /* synthetic */ void d(Description r3, String r4) {
        super.d(r3, r4);
    }
}
