package org.junit.experimental.theories;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PotentialAssignment {

    public static class CouldNotGenerateValueException extends Exception {
        private static final long serialVersionUID = 1;

        public CouldNotGenerateValueException() {
        }

        public CouldNotGenerateValueException(Throwable r3) {
            super(r3);
        }
    }

    public PotentialAssignment() {
    }

    public static PotentialAssignment a(final String r3, final Object r4) {
        return new AnonymousClass1(r4, r3);
    }

    public abstract String b();

    public abstract Object c();
}
