package ads_mobile_sdk;

import java.util.Locale;
import java.util.Optional;

/* JADX INFO: loaded from: classes.dex */
public final class s84 extends Exception {
    public s84(q84 r5, gz2 r6, long r7) {
        int r3 = g50.a(((~30387226) & 1173447944) | 304523573, (30387226 & 1171344488) | 35694692, 2069301473, 854121980) ^ (1541417540 % 1245036421);
        Locale r4 = Locale.US;
        Object[] r8 = new Object[r3];
        r8[0] = Long.valueOf(r5.d());
        r8[1] = Long.valueOf(r6.e());
        Long r9 = Long.valueOf(r7);
        r8[2] = r9;
        super(String.format(r4, pe4.a("bk3t6gFTc30="), r8));
        Optional.of(r6);
        Optional.of(r9);
    }

    public s84(q84 r4, Exception r5) {
        Locale r3 = Locale.US;
        Object[] r6 = {Long.valueOf(r4.d())};
        super(String.format(r3, pe4.a("bk0="), r6), r5);
        Optional.empty();
        Optional.empty();
    }
}
