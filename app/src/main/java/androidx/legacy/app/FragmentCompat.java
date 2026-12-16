package androidx.legacy.app;

import android.app.Fragment;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class FragmentCompat {
    static final FragmentCompatImpl IMPL = null;
    private static PermissionCompatDelegate sDelegate;

    @RequiresApi(15)
    static class FragmentCompatApi15Impl extends FragmentCompatBaseImpl {
        FragmentCompatApi15Impl() {
        }

        @Override // androidx.legacy.app.FragmentCompat.FragmentCompatBaseImpl, androidx.legacy.app.FragmentCompat.FragmentCompatImpl
        public void setUserVisibleHint(Fragment r3, boolean r4) {
            r3.setUserVisibleHint(r4);
        }
    }

    @RequiresApi(23)
    static class FragmentCompatApi23Impl extends FragmentCompatApi15Impl {
        FragmentCompatApi23Impl() {
        }

        @Override // androidx.legacy.app.FragmentCompat.FragmentCompatBaseImpl, androidx.legacy.app.FragmentCompat.FragmentCompatImpl
        public void requestPermissions(Fragment r3, String[] r4, int r5) {
            r3.requestPermissions(r4, r5);
        }

        @Override // androidx.legacy.app.FragmentCompat.FragmentCompatBaseImpl, androidx.legacy.app.FragmentCompat.FragmentCompatImpl
        public boolean shouldShowRequestPermissionRationale(Fragment r3, String r4) {
            return r3.shouldShowRequestPermissionRationale(r4);
        }
    }

    @RequiresApi(24)
    static class FragmentCompatApi24Impl extends FragmentCompatApi23Impl {
        FragmentCompatApi24Impl() {
        }

        @Override // androidx.legacy.app.FragmentCompat.FragmentCompatApi15Impl, androidx.legacy.app.FragmentCompat.FragmentCompatBaseImpl, androidx.legacy.app.FragmentCompat.FragmentCompatImpl
        public void setUserVisibleHint(Fragment r3, boolean r4) {
            r3.setUserVisibleHint(r4);
        }
    }

    static class FragmentCompatBaseImpl implements FragmentCompatImpl {
        FragmentCompatBaseImpl() {
        }

        @Override // androidx.legacy.app.FragmentCompat.FragmentCompatImpl
        public void requestPermissions(final Fragment r3, final String[] r4, final int r5) {
            new Handler(Looper.getMainLooper()).post(new AnonymousClass1(this, r4, r3, r5));
        }

        @Override // androidx.legacy.app.FragmentCompat.FragmentCompatImpl
        public void setUserVisibleHint(Fragment r3, boolean r4) {
        }

        @Override // androidx.legacy.app.FragmentCompat.FragmentCompatImpl
        public boolean shouldShowRequestPermissionRationale(Fragment r3, String r4) {
            return false;
        }
    }

    interface FragmentCompatImpl {
        void requestPermissions(Fragment r3, String[] r4, int r5);

        void setUserVisibleHint(Fragment r3, boolean r4);

        boolean shouldShowRequestPermissionRationale(Fragment r3, String r4);
    }

    @Deprecated
    public interface OnRequestPermissionsResultCallback {
        @Deprecated
        void onRequestPermissionsResult(int r3, @NonNull String[] r4, @NonNull int[] r5);
    }

    @Deprecated
    public interface PermissionCompatDelegate {
        @Deprecated
        boolean requestPermissions(Fragment r3, String[] r4, int r5);
    }

    static {
        IMPL = new FragmentCompatApi24Impl();
    }

    @Deprecated
    public FragmentCompat() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Deprecated
    public static PermissionCompatDelegate getPermissionCompatDelegate() {
        return sDelegate;
    }

    @Deprecated
    public static void requestPermissions(@NonNull Fragment r3, @NonNull String[] r4, int r5) {
        PermissionCompatDelegate r6 = sDelegate;
        if (r6 != null) goto L5;
    L7:
        IMPL.requestPermissions(r3, r4, r5);
        return;
    L5:
        if (r6.requestPermissions(r3, r4, r5) == false) goto L7;
    }

    @Deprecated
    public static void setMenuVisibility(Fragment r3, boolean r4) {
        r3.setMenuVisibility(r4);
    }

    @Deprecated
    public static void setPermissionCompatDelegate(PermissionCompatDelegate r3) {
        sDelegate = r3;
    }

    @Deprecated
    public static void setUserVisibleHint(Fragment r3, boolean r4) {
        IMPL.setUserVisibleHint(r3, r4);
    }

    @Deprecated
    public static boolean shouldShowRequestPermissionRationale(@NonNull Fragment r3, @NonNull String r4) {
        return IMPL.shouldShowRequestPermissionRationale(r3, r4);
    }
}
