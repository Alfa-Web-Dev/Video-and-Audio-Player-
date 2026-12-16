package marabillas.loremar.lmvideodownloader.extractKit.json;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class JSONPointer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f95418a;

    public static class Builder {
    }

    private static String a(String r3) {
        return r3.replace("~", "~0").replace("/", "~1");
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder("");
        Iterator r4 = this.f95418a.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        String r5 = (String) r4.next();
        r3.append('/');
        r3.append(a(r5));
        goto L4
    L7:
        return r3.toString();
    }
}
