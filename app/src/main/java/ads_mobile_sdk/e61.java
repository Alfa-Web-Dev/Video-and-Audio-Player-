package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class e61 {
    public e61() {
    }

    public static WebResourceResponse a(List r7) {
        if (r7.isEmpty() == true) goto L5;
        StringBuilder r3 = new StringBuilder("<!DOCTYPE html><html><head></head><body><p>Warmup page</p>");
        Iterator r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L18;
        String r4 = (String) r8.next();
        String r5 = Uri.parse(r4).getPath();
        if (r5 != null) goto L12;
        r5 = "";
    L12:
        Intrinsics.e(r5);
        if (StringsKt.J(r5, ".js", true) == true) goto L14;
        if (StringsKt.J(r5, ".css", true) == false) goto L8;
        r3.append("<link rel=\"stylesheet\" href=\"" + r4 + "\">");
        goto L8
    L14:
        r3.append("<script src=\"" + r4 + "\"></script>");
        goto L8
    L18:
        r3.append("</body></html>");
        String r9 = r3.toString();
        Intrinsics.g(r9, "toString(...)");
        Charset r6 = Charset.forName("UTF-8");
        Intrinsics.g(r6, "forName(...)");
        byte[] r10 = r9.getBytes(r6);
        Intrinsics.g(r10, "getBytes(...)");
        return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(r10));
    L5:
        return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(new byte[0]));
    }

    public static boolean b(Uri r3) {
        Intrinsics.h(r3, "<this>");
        if (StringsKt.L("gmsg", r3.getScheme(), true) == true) goto L5;
        return false;
    L5:
        if (StringsKt.L("mobileads.google.com", r3.getHost(), true) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean c(Uri r3) {
        Intrinsics.h(r3, "<this>");
        if (StringsKt.L(r3.getScheme(), "http", true) == false) goto L5;
    L9:
        return true;
    L5:
        if (StringsKt.L(r3.getScheme(), "https", true) == true) goto L9;
        return false;
    }
}
