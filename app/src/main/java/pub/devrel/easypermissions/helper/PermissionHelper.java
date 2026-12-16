package pub.devrel.easypermissions.helper;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PermissionHelper<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f99786a;

    public PermissionHelper(Object r3) {
        this.f99786a = r3;
    }

    public static PermissionHelper d(Activity r3) {
        if ((r3 instanceof AppCompatActivity) == false) goto L7;
        return new AppCompatActivityPermissionHelper((AppCompatActivity) r3);
    L7:
        return new ActivityPermissionHelper(r3);
    }

    public static PermissionHelper e(Fragment r3) {
        return new FrameworkFragmentPermissionHelper(r3);
    }

    public static PermissionHelper f(androidx.fragment.app.Fragment r3) {
        return new SupportFragmentPermissionHelper(r3);
    }

    private boolean i(String... r5) {
        int r3 = r5.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        if (j(r5[r4]) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public abstract void a(int r3, String... r4);

    public abstract Context b();

    public Object c() {
        return this.f99786a;
    }

    public boolean g(String r3) {
        return !j(r3);
    }

    public void h(String r3, String r4, String r5, int r6, int r7, String... r8) {
        if (i(r8) == false) goto L6;
        k(r3, r4, r5, r6, r7, r8);
        return;
    L6:
        a(r7, r8);
    }

    public abstract boolean j(String r3);

    public abstract void k(String r3, String r4, String r5, int r6, int r7, String... r8);

    public boolean l(List r3) {
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (g((String) r4.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }
}
