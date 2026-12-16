package org.jsoup.select;

/* JADX INFO: loaded from: classes6.dex */
public interface NodeFilter {

    public static final enum FilterResult extends Enum<FilterResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final FilterResult f99246a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final FilterResult f99247b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final FilterResult f99248c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final FilterResult f99249d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final FilterResult f99250e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ FilterResult[] f99251f = null;

        static {
            FilterResult r3 = new FilterResult("CONTINUE", 0);
            f99246a = r3;
            FilterResult r4 = new FilterResult("SKIP_CHILDREN", 1);
            f99247b = r4;
            FilterResult r5 = new FilterResult("SKIP_ENTIRELY", 2);
            f99248c = r5;
            FilterResult r6 = new FilterResult("REMOVE", 3);
            f99249d = r6;
            FilterResult r7 = new FilterResult("STOP", 4);
            f99250e = r7;
            f99251f = new FilterResult[]{r3, r4, r5, r6, r7};
        }

        private FilterResult(String r3, int r4) {
            super(r3, r4);
        }

        public static FilterResult valueOf(String r3) {
            return (FilterResult) Enum.valueOf(FilterResult.class, r3);
        }

        public static FilterResult[] values() {
            return (FilterResult[]) f99251f.clone();
        }
    }
}
