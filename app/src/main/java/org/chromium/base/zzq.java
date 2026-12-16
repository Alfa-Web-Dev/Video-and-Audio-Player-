package org.chromium.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public final class zzq<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List f97675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f97676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f97677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f97678d;

    public zzq() {
    }

    static /* bridge */ /* synthetic */ Object a(zzq r3, int r4) {
        return r3.f97675a.get(r4);
    }

    static /* bridge */ /* synthetic */ void d(zzq r3) {
        int r4 = r3.f97676b - 1;
        r3.f97676b = r4;
        if (r4 <= 0) goto L6;
        return;
    L6:
        if (r3.f97678d == false) goto L15;
        r3.f97678d = false;
        List r5 = r3.f97675a;
        if (r5 != null) goto L10;
        return;
    L10:
        if (r3.f97677c != 0) goto L13;
        r3.f97675a = null;
        return;
    L13:
        r5.removeAll(Collections.singleton(null));
        return;
    }

    static /* bridge */ /* synthetic */ void e(zzq r3) {
        r3.f97676b++;
    }

    public final boolean f(Object r3) {
        if (r3 == null) goto L13;
        List r4 = this.f97675a;
        if (r4 != null) goto L8;
        this.f97675a = new ArrayList(4);
    L11:
        this.f97675a.add(r3);
        this.f97677c++;
        return true;
    L8:
        if (r4.contains(r3) == false) goto L11;
        return false;
    L13:
        return false;
    }

    public final boolean g() {
        if (this.f97677c != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean h(Object r5) {
        if (r5 == null) goto L20;
        List r3 = this.f97675a;
        if (r3 == null) goto L20;
        int r6 = r3.indexOf(r5);
        if (r6 != (-1)) goto L11;
        return false;
    L11:
        if (this.f97676b != 0) goto L13;
        this.f97675a.remove(r6);
    L14:
        int r7 = this.f97677c - 1;
        this.f97677c = r7;
        if (r7 == 0) goto L17;
    L19:
        return true;
    L17:
        if (this.f97676b != 0) goto L19;
        this.f97675a = null;
        goto L19
    L13:
        this.f97678d = true;
        this.f97675a.set(r6, null);
    L20:
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzo(this, null);
    }
}
