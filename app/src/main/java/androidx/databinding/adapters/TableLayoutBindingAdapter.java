package androidx.databinding.adapters;

import android.util.SparseBooleanArray;
import android.widget.TableLayout;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class TableLayoutBindingAdapter {
    private static final int MAX_COLUMNS = 20;
    private static Pattern sColumnPattern;

    static {
        sColumnPattern = Pattern.compile("\\s*,\\s*");
    }

    public TableLayoutBindingAdapter() {
    }

    private static SparseBooleanArray parseColumns(CharSequence r5) {
        SparseBooleanArray r3 = new SparseBooleanArray();
        if (r5 == null) goto L12;
        String[] r6 = sColumnPattern.split(r5);
        int r4 = r6.length;
        int r7 = 0;
    L6:
        if (r7 >= r4) goto L12;
        int r8 = Integer.parseInt(r6[r7]);     // Catch: NumberFormatException -> L13
        if (r8 < 0) goto L11;
        r3.put(r8, true);     // Catch: NumberFormatException -> L13
    L11:
        r7 = r7 + 1;
    L12:
        return r3;
    }

    @BindingAdapter({"android:collapseColumns"})
    public static void setCollapseColumns(TableLayout r4, CharSequence r5) {
        SparseBooleanArray r6 = parseColumns(r5);
        int r3 = 0;
    L4:
        if (r3 >= 20) goto L9;
        boolean r7 = r6.get(r3, false);
        if (r7 == r4.isColumnCollapsed(r3)) goto L8;
        r4.setColumnCollapsed(r3, r7);
    L8:
        r3 = r3 + 1;
        goto L4
    }

    @BindingAdapter({"android:shrinkColumns"})
    public static void setShrinkColumns(TableLayout r4, CharSequence r5) {
        int r3 = 0;
        if (r5 != null) goto L5;
    L10:
        r4.setShrinkAllColumns(false);
        SparseBooleanArray r6 = parseColumns(r5);
        int r7 = r6.size();
    L11:
        if (r3 >= r7) goto L16;
        int r8 = r6.keyAt(r3);
        boolean r9 = r6.valueAt(r3);
        if (r9 == false) goto L15;
        r4.setColumnShrinkable(r8, r9);
    L15:
        r3 = r3 + 1;
        goto L11
    L16:
        return;
    L5:
        if (r5.length() <= 0) goto L10;
        if (r5.charAt(0) != '*') goto L10;
        r4.setShrinkAllColumns(true);
    }

    @BindingAdapter({"android:stretchColumns"})
    public static void setStretchColumns(TableLayout r4, CharSequence r5) {
        int r3 = 0;
        if (r5 != null) goto L5;
    L10:
        r4.setStretchAllColumns(false);
        SparseBooleanArray r6 = parseColumns(r5);
        int r7 = r6.size();
    L11:
        if (r3 >= r7) goto L16;
        int r8 = r6.keyAt(r3);
        boolean r9 = r6.valueAt(r3);
        if (r9 == false) goto L15;
        r4.setColumnStretchable(r8, r9);
    L15:
        r3 = r3 + 1;
        goto L11
    L16:
        return;
    L5:
        if (r5.length() <= 0) goto L10;
        if (r5.charAt(0) != '*') goto L10;
        r4.setStretchAllColumns(true);
    }
}
