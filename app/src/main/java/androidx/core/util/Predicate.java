package androidx.core.util;

import android.annotation.SuppressLint;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public interface Predicate<T> {
    static /* synthetic */ boolean a(Predicate r3, Object r4) {
        return !r3.test(r4);
    }

    static /* synthetic */ boolean b(Predicate r3, Predicate r4, Object r5) {
        if (r3.test(r5) == true) goto L5;
        return false;
    L5:
        if (r4.test(r5) == false) goto L10;
        return true;
    L10:
        return false;
    }

    static /* synthetic */ boolean c(Object r3, Object r4) {
        return r3.equals(r4);
    }

    static /* synthetic */ boolean d(Predicate r3, Predicate r4, Object r5) {
        if (r3.test(r5) == false) goto L5;
        return true;
    L5:
        if (r4.test(r5) == true) goto L11;
        return false;
    L11:
        return true;
    }

    static /* synthetic */ boolean e(Object r3) {
        return Objects.isNull(r3);
    }

    @SuppressLint({"MissingNullability"})
    static <T> Predicate<T> isEqual(@SuppressLint({"MissingNullability"}) final Object r3) {
        if (r3 != null) goto L6;
        return new e();
    L6:
        return new f(r3);
    }

    @SuppressLint({"MissingNullability"})
    static <T> Predicate<T> not(@SuppressLint({"MissingNullability"}) Predicate<? super T> r3) {
        Objects.requireNonNull(r3);
        return r3.negate();
    }

    @SuppressLint({"MissingNullability"})
    default Predicate<T> and(@SuppressLint({"MissingNullability"}) final Predicate<? super T> r3) {
        Objects.requireNonNull(r3);
        return new g(this, r3);
    }

    @SuppressLint({"MissingNullability"})
    default Predicate<T> negate() {
        return new h(this);
    }

    @SuppressLint({"MissingNullability"})
    default Predicate<T> or(@SuppressLint({"MissingNullability"}) final Predicate<? super T> r3) {
        Objects.requireNonNull(r3);
        return new d(this, r3);
    }

    boolean test(T r3);
}
