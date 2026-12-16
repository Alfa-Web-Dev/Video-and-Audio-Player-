package ads_mobile_sdk;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class yz0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f19554b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f19555a;

    static {
        f19554b = Pattern.compile("^[a-zA-Z0-9 ]+$");
    }

    public yz0() {
        this.f19555a = new ArrayList();
    }

    public final void a(View r4, xz0 r5, String r6) {
        if (r4 == null) goto L24;
        if (r6 != null) goto L5;
    L13:
        Iterator r3 = this.f19555a.iterator();
    L15:
        if (r3.hasNext() == false) goto L19;
        wz0 r7 = (wz0) r3.next();
        if (r7.f17973a.get() != r4) goto L15;
    L20:
        if (r7 != null) goto L28;
        this.f19555a.add(new wz0(r4, r5, r6));
        return;
    L28:
        return;
    L19:
        r7 = null;
        goto L20
    L5:
        if (r6.length() > 50) goto L12;
        if (f19554b.matcher(r6).matches() == true) goto L13;
        throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
    L12:
        throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
    L24:
        throw new IllegalArgumentException("FriendlyObstruction is null");
    }
}
