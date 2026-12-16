package androidx.core.content;

import android.content.UriMatcher;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.core.util.Predicate;

/* JADX INFO: loaded from: classes.dex */
public class UriMatcherCompat {
    private UriMatcherCompat() {
    }

    public static /* synthetic */ boolean a(UriMatcher r3, Uri r4) {
        if (r3.match(r4) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @NonNull
    public static Predicate<Uri> asPredicate(@NonNull final UriMatcher r3) {
        return new w(r3);
    }
}
