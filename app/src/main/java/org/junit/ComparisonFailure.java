package org.junit;

/* JADX INFO: loaded from: classes6.dex */
public class ComparisonFailure extends AssertionError {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f99257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f99258b;

    /* JADX INFO: renamed from: org.junit.ComparisonFailure$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class ComparisonCompactor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f99259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f99260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f99261c;

        private class DiffExtractor {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f99262a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f99263b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ComparisonCompactor f99264c;

            /* synthetic */ DiffExtractor(ComparisonCompactor r3, AnonymousClass1 r4) {
                this(r3);
            }

            private String e(String r5) {
                return "[" + r5.substring(this.f99262a.length(), r5.length() - this.f99263b.length()) + "]";
            }

            public String a() {
                return e(ComparisonCompactor.d(this.f99264c));
            }

            public String b() {
                if (this.f99262a.length() <= ComparisonCompactor.e(this.f99264c)) goto L5;
                StringBuilder r3 = new StringBuilder();
                r3.append("...");
                String r4 = this.f99262a;
                r3.append(r4.substring(r4.length() - ComparisonCompactor.e(this.f99264c)));
                return r3.toString();
            L5:
                return this.f99262a;
            }

            public String c() {
                if (this.f99263b.length() > ComparisonCompactor.e(this.f99264c)) goto L7;
                return this.f99263b;
            L7:
                return this.f99263b.substring(0, ComparisonCompactor.e(this.f99264c)) + "...";
            }

            public String d() {
                return e(ComparisonCompactor.c(this.f99264c));
            }

            private DiffExtractor(ComparisonCompactor r3) {
                this.f99264c = r3;
                String r4 = ComparisonCompactor.a(r3);
                this.f99262a = r4;
                this.f99263b = ComparisonCompactor.b(r3, r4);
            }
        }

        public ComparisonCompactor(int r3, String r4, String r5) {
            this.f99259a = r3;
            this.f99260b = r4;
            this.f99261c = r5;
        }

        static /* synthetic */ String a(ComparisonCompactor r3) {
            return r3.g();
        }

        static /* synthetic */ String b(ComparisonCompactor r3, String r4) {
            return r3.h(r4);
        }

        static /* synthetic */ String c(ComparisonCompactor r3) {
            return r3.f99260b;
        }

        static /* synthetic */ String d(ComparisonCompactor r3) {
            return r3.f99261c;
        }

        static /* synthetic */ int e(ComparisonCompactor r3) {
            return r3.f99259a;
        }

        private String g() {
            int r3 = Math.min(this.f99260b.length(), this.f99261c.length());
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L10;
            if (this.f99260b.charAt(r4) != this.f99261c.charAt(r4)) goto L7;
            r4 = r4 + 1;
            goto L3
        L7:
            return this.f99260b.substring(0, r4);
        L10:
            return this.f99260b.substring(0, r3);
        }

        private String h(String r5) {
            int r6 = Math.min(this.f99260b.length() - r5.length(), this.f99261c.length() - r5.length()) - 1;
            int r3 = 0;
        L3:
            if (r3 > r6) goto L8;
            String r4 = this.f99260b;
            char r7 = r4.charAt((r4.length() - 1) - r3);
            String r8 = this.f99261c;
            if (r7 != r8.charAt((r8.length() - 1) - r3)) goto L8;
            r3 = r3 + 1;
        L8:
            String r9 = this.f99260b;
            return r9.substring(r9.length() - r3);
        }

        public String f(String r6) {
            String r3 = this.f99260b;
            if (r3 == null) goto L12;
            String r4 = this.f99261c;
            if (r4 == null) goto L12;
            if (r3.equals(r4) == true) goto L12;
            DiffExtractor r5 = new DiffExtractor(this, null);
            String r7 = r5.b();
            String r8 = r5.c();
            return Assert.h(r6, r7 + r5.d() + r8, r7 + r5.a() + r8);
        L12:
            return Assert.h(r6, this.f99260b, this.f99261c);
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return new ComparisonCompactor(20, this.f99257a, this.f99258b).f(super.getMessage());
    }
}
