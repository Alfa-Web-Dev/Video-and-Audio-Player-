package h;

import android.icu.number.LocalizedNumberFormatter;
import android.icu.number.NumberFormatterSettings;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class l {
    public static /* bridge */ /* synthetic */ NumberFormatterSettings a(LocalizedNumberFormatter r3, RoundingMode r4) {
        return r3.roundingMode(r4);
    }
}
