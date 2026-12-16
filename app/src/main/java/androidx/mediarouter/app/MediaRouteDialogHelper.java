package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.mediarouter.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class MediaRouteDialogHelper {
    private MediaRouteDialogHelper() {
    }

    public static int getDialogHeight(Context r3) {
        if (r3.getResources().getBoolean(R.bool.is_tablet) == true) goto L6;
        return -1;
    L6:
        return -2;
    }

    public static int getDialogWidth(Context r4) {
        DisplayMetrics r3 = r4.getResources().getDisplayMetrics();
        if (r3.widthPixels >= r3.heightPixels) goto L5;
        boolean r5 = true;
    L6:
        TypedValue r6 = new TypedValue();
        Resources r7 = r4.getResources();
        if (r5 == false) goto L9;
        int r8 = R.dimen.mr_dialog_fixed_width_minor;
    L10:
        r7.getValue(r8, r6, true);
        int r9 = r6.type;
        if (r9 != 5) goto L16;
        float r10 = r6.getDimension(r3);
    L14:
        return (int) r10;
    L16:
        if (r9 != 6) goto L18;
        int r11 = r3.widthPixels;
        r10 = r6.getFraction(r11, r11);
        goto L14
    L18:
        return -2;
    L9:
        r8 = R.dimen.mr_dialog_fixed_width_major;
        goto L10
    L5:
        r5 = false;
        goto L6
    }

    public static int getDialogWidthForDynamicGroup(Context r3) {
        if (r3.getResources().getBoolean(R.bool.is_tablet) == true) goto L7;
        return -1;
    L7:
        return getDialogWidth(r3);
    }

    public static <E> HashMap<E, BitmapDrawable> getItemBitmapMap(Context r5, ListView r6, ArrayAdapter<E> r7) {
        HashMap<E, BitmapDrawable> r3 = new HashMap();
        int r4 = r6.getFirstVisiblePosition();
        int r8 = 0;
    L4:
        if (r8 >= r6.getChildCount()) goto L6;
        r3.put(r7.getItem(r4 + r8), getViewBitmap(r5, r6.getChildAt(r8)));
        r8 = r8 + 1;
        goto L4
    L6:
        return r3;
    }

    public static <E> HashMap<E, Rect> getItemBoundMap(ListView r9, ArrayAdapter<E> r10) {
        HashMap<E, Rect> r3 = new HashMap();
        int r4 = r9.getFirstVisiblePosition();
        int r5 = 0;
    L4:
        if (r5 >= r9.getChildCount()) goto L6;
        E r6 = r10.getItem(r4 + r5);
        View r7 = r9.getChildAt(r5);
        r3.put(r6, new Rect(r7.getLeft(), r7.getTop(), r7.getRight(), r7.getBottom()));
        r5 = r5 + 1;
        goto L4
    L6:
        return r3;
    }

    public static <E> Set<E> getItemsAdded(List<E> r3, List<E> r4) {
        HashSet r5 = new HashSet(r4);
        r5.removeAll(r3);
        return r5;
    }

    public static <E> Set<E> getItemsRemoved(List<E> r3, List<E> r4) {
        HashSet r5 = new HashSet(r3);
        r5.removeAll(r4);
        return r5;
    }

    private static BitmapDrawable getViewBitmap(Context r3, View r4) {
        Bitmap r5 = Bitmap.createBitmap(r4.getWidth(), r4.getHeight(), Bitmap.Config.ARGB_8888);
        r4.draw(new Canvas(r5));
        return new BitmapDrawable(r3.getResources(), r5);
    }

    public static <E> boolean listUnorderedEquals(List<E> r3, List<E> r4) {
        return new HashSet(r3).equals(new HashSet(r4));
    }
}
