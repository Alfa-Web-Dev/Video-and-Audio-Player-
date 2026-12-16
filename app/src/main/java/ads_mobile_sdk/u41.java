package ads_mobile_sdk;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class u41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f15822a = null;

    static {
        f15822a = SetsKt.j(new String[]{".mp4", ".webm", ".mkv", ".3gp", ".m4v", ".ts", ".flv", ".ogv", ".avi", ".mov", ".qt", ".wmv", ".mp3", ".aac", ".wav", ".flac", ".ogg", ".m4a", ".mid", ".xmf", ".mxmf", ".rtttl", ".rtx", ".ota", ".imy"});
    }

    public static final boolean a(Uri r4) {
        Intrinsics.h(r4, "<this>");
        String r5 = r4.getPath();
        if (r5 != null) goto L5;
        return false;
    L5:
        Set r3 = f15822a;
        if ((r3 instanceof Collection) == true) goto L8;
    L10:
        Iterator r6 = r3.iterator();
    L12:
        if (r6.hasNext() == false) goto L16;
        if (StringsKt.J(r5, (String) r6.next(), true) == false) goto L12;
        return true;
    L16:
        return false;
    L8:
        if (r3.isEmpty() == false) goto L10;
        goto L10
    }
}
