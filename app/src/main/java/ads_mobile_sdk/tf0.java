package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class tf0 {
    public static LinkedHashMap a(int r3) {
        if (r3 >= 3) goto L6;
        int r4 = r3 + 1;
    L10:
        return new LinkedHashMap(r4);
    L6:
        if (r3 >= 1073741824) goto L8;
        r4 = (int) ((r3 / 0.75f) + 1.0f);
        goto L10
    L8:
        r4 = Integer.MAX_VALUE;
        goto L10
    }

    public static boolean b(List r3) {
        if (r3.size() >= 2) goto L5;
        return false;
    L5:
        HashSet r4 = new HashSet(r3);
        if (r3.size() == r4.size()) goto L9;
        return true;
    L9:
        return false;
    }

    public static List c(int r3) {
        if (r3 != 0) goto L6;
        return Collections.EMPTY_LIST;
    L6:
        return new ArrayList(r3);
    }
}
