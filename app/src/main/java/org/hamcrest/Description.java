package org.hamcrest;

/* JADX INFO: loaded from: classes7.dex */
public interface Description {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Description f98704a = null;

    public static final class NullDescription implements Description {
        public NullDescription() {
        }

        @Override // org.hamcrest.Description
        public Description a(String r3, String r4, String r5, Iterable r6) {
            return this;
        }

        @Override // org.hamcrest.Description
        public Description b(String r3) {
            return this;
        }

        @Override // org.hamcrest.Description
        public Description c(Object r3) {
            return this;
        }

        @Override // org.hamcrest.Description
        public Description d(SelfDescribing r3) {
            return this;
        }

        public String toString() {
            return "";
        }
    }

    static {
        f98704a = new NullDescription();
    }

    Description a(String r3, String r4, String r5, Iterable r6);

    Description b(String r3);

    Description c(Object r3);

    Description d(SelfDescribing r3);
}
