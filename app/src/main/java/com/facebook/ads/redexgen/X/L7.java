package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class L7 {
    public static String[] A02;
    public final int A00;
    public final int A01;

    static {
        A02 = new String[]{"SQo4RrLzF", "jPCz6PYNJUbTykU8CCW9dGszrDnifOAR", "KesQWu7GH", "ekyj6ghr92eupjgSNtsQJYpTWv5WbeKj", "QXJrQi1lVZYEXiLwDFv7zwiJMniia7MH", "eplt6KvTCtdOQ0wVtLKlLGCjMoiCj9el", "H", "svpDYXgEYoijXdrxWcelK3hNiLhAHVy7"};
    }

    public L7(int r3, int r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    public final int A00() {
        switch(this.A00) {
            case 2: goto L20;
            case 5: goto L18;
            case 22: goto L16;
            case 23: goto L14;
            case 29: goto L12;
            case 42: goto L7;
            default: goto L4;
        };
    L4:
        return 0;
    L12:
        return 12;
    L14:
        return 15;
    L16:
        return 1073741824;
    L18:
        return 11;
    L20:
        return 10;
    L7:
        if (A02[6].length() != 1) goto L9;
        A02[6] = DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B;
        return 16;
    L9:
        throw new RuntimeException();
    }
}
