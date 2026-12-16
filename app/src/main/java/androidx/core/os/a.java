package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ boolean a(Locale r3, Locale r4) {
        return LocaleList.matchesLanguageAndScript(r3, r4);
    }
}
