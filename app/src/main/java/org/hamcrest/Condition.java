package org.hamcrest;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Condition<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NotMatched f98701a = null;

    /* JADX INFO: renamed from: org.hamcrest.Condition$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class Matched<T> extends Condition<T> {
    }

    private static final class NotMatched<T> extends Condition<T> {
        private NotMatched() {
            super(null);
        }

        /* synthetic */ NotMatched(AnonymousClass1 r3) {
            this();
        }
    }

    public interface Step<I, O> {
    }

    static {
        f98701a = new NotMatched(null);
    }

    /* synthetic */ Condition(AnonymousClass1 r3) {
        this();
    }

    private Condition() {
    }
}
