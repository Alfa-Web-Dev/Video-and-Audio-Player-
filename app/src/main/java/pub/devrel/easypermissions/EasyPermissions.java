package pub.devrel.easypermissions;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import pub.devrel.easypermissions.helper.PermissionHelper;

/* JADX INFO: loaded from: classes5.dex */
public class EasyPermissions {

    public interface PermissionCallbacks extends ActivityCompat.OnRequestPermissionsResultCallback {
        void onPermissionsDenied(int r3, List r4);

        void onPermissionsGranted(int r3, List r4);
    }

    public interface RationaleCallbacks {
        void a(int r3);

        void b(int r3);
    }

    public static boolean a(Context r4, String... r5) {
        if (r4 == null) goto L12;
        int r3 = r5.length;
        int r6 = 0;
    L4:
        if (r6 >= r3) goto L9;
        if (ContextCompat.checkSelfPermission(r4, r5[r6]) != 0) goto L7;
        r6 = r6 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    L12:
        throw new IllegalArgumentException("Can't check permissions for null context");
    }

    private static boolean b(Object r3) {
        if (r3.getClass().getSimpleName().endsWith("_") == true) goto L8;
        return false;
    L8:
        return Class.forName("org.androidannotations.api.view.HasViews").isInstance(r3);
    L7:
        return false;
    }

    private static void c(Object r4, int r5, String[] r6) {
        int[] r3 = new int[r6.length];
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L6;
        r3[r7] = 0;
        r7 = r7 + 1;
        goto L4
    L6:
        d(r5, r6, r3, new Object[]{r4});
    }

    public static void d(int r6, String[] r7, int[] r8, Object... r9) {
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        int r5 = 0;
        int r10 = 0;
    L4:
        if (r10 >= r7.length) goto L10;
        String r11 = r7[r10];
        if (r8[r10] != 0) goto L8;
        r3.add(r11);
    L9:
        r10 = r10 + 1;
        goto L4
    L8:
        r4.add(r11);
        goto L9
    L10:
        int r12 = r9.length;
    L11:
        if (r5 >= r12) goto L28;
        Object r13 = r9[r5];
        if (r3.isEmpty() == true) goto L18;
        if ((r13 instanceof PermissionCallbacks) == false) goto L18;
        ((PermissionCallbacks) r13).onPermissionsGranted(r6, r3);
    L18:
        if (r4.isEmpty() == true) goto L23;
        if ((r13 instanceof PermissionCallbacks) == false) goto L23;
        ((PermissionCallbacks) r13).onPermissionsDenied(r6, r4);
    L23:
        if (r3.isEmpty() == true) goto L27;
        if (r4.isEmpty() == false) goto L27;
        g(r13, r6);
    L27:
        r5 = r5 + 1;
        goto L11
    }

    public static void e(Fragment r3, String r4, int r5, String... r6) {
        f(new PermissionRequest.Builder(r3, r5, r6).b(r4).a());
    }

    public static void f(PermissionRequest r9) {
        if (a(r9.a().b(), r9.c()) == false) goto L6;
        c(r9.a().c(), r9.f(), r9.c());
        return;
    L6:
        r9.a().h(r9.e(), r9.d(), r9.b(), r9.g(), r9.f(), r9.c());
    }

    private static void g(Object r7, int r8) {
        Class<?> r3 = r7.getClass();
        if (b(r7) == false) goto L5;
        r3 = r3.getSuperclass();
    L5:
        if (r3 == null) goto L29;
        Method[] r4 = r3.getDeclaredMethods();
        int r5 = r4.length;
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L28;
        Method r9 = r4[r6];
        AfterPermissionGranted r10 = (AfterPermissionGranted) r9.getAnnotation(AfterPermissionGranted.class);
        if (r10 == null) goto L27;
        if (r10.value() != r8) goto L27;
        if (r9.getParameterTypes().length > 0) goto L26;
        if (r9.isAccessible() == true) goto L21;
        r9.setAccessible(true);     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19
    L21:
        r9.invoke(r7, null);     // Catch: InvocationTargetException -> L17 IllegalAccessException -> L19
        goto L27
    L19:
        e = move-exception;
        Log.e("EasyPermissions", "runDefaultMethod:IllegalAccessException", e);
    L17:
        e = move-exception;
        Log.e("EasyPermissions", "runDefaultMethod:InvocationTargetException", e);
        goto L27
    L26:
        throw new RuntimeException("Cannot execute method " + r9.getName() + " because it is non-void method and/or has input parameters.");
    L27:
        r6 = r6 + 1;
        goto L7
    L28:
        r3 = r3.getSuperclass();
        goto L5
    }

    public static boolean h(Activity r3, List r4) {
        return PermissionHelper.d(r3).l(r4);
    }
}
