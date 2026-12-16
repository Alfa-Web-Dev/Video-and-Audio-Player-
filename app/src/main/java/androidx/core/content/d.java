package androidx.core.content;

import androidx.core.util.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f20405a;

    public /* synthetic */ d(String r3) {
        this.f20405a = r3;
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object r3) {
        return this.f20405a.equals((String) r3);
    }
}
