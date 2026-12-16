package h;

import android.icu.number.LocalizedNumberFormatter;
import android.icu.number.NumberFormatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class e {
    public static /* bridge */ /* synthetic */ LocalizedNumberFormatter a(Locale r3) {
        return NumberFormatter.withLocale(r3);
    }
}
