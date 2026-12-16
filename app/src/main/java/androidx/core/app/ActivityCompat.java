package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.LocusId;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.Display;
import android.view.DragEvent;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.content.LocusIdCompat;
import androidx.core.view.DragAndDropPermissionsCompat;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ActivityCompat extends ContextCompat {
    private static PermissionCompatDelegate sDelegate;

    /* JADX INFO: renamed from: androidx.core.app.ActivityCompat$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String[] val$permissionsArray;
        final /* synthetic */ int val$requestCode;

        AnonymousClass1(String[] r3, Activity r4, int r5) {
            this.val$permissionsArray = r3;
            this.val$activity = r4;
            this.val$requestCode = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] r3 = new int[this.val$permissionsArray.length];
            PackageManager r4 = this.val$activity.getPackageManager();
            String r5 = this.val$activity.getPackageName();
            int r6 = this.val$permissionsArray.length;
            int r7 = 0;
        L3:
            if (r7 >= r6) goto L5;
            r3[r7] = r4.checkPermission(this.val$permissionsArray[r7], r5);
            r7 = r7 + 1;
            goto L3
        L5:
            ((OnRequestPermissionsResultCallback) this.val$activity).onRequestPermissionsResult(this.val$requestCode, this.val$permissionsArray, r3);
        }
    }

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static void finishAfterTransition(Activity r3) {
            r3.finishAfterTransition();
        }

        static void postponeEnterTransition(Activity r3) {
            r3.postponeEnterTransition();
        }

        static void setEnterSharedElementCallback(Activity r3, android.app.SharedElementCallback r4) {
            r3.setEnterSharedElementCallback(r4);
        }

        static void setExitSharedElementCallback(Activity r3, android.app.SharedElementCallback r4) {
            r3.setExitSharedElementCallback(r4);
        }

        static void startPostponedEnterTransition(Activity r3) {
            r3.startPostponedEnterTransition();
        }
    }

    @RequiresApi(22)
    static class Api22Impl {
        private Api22Impl() {
        }

        static Uri getReferrer(Activity r3) {
            return r3.getReferrer();
        }
    }

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        static void onSharedElementsReady(Object r3) {
            ((android.app.SharedElementCallback.OnSharedElementsReadyListener) r3).onSharedElementsReady();
        }

        static void requestPermissions(Activity r3, String[] r4, int r5) {
            r3.requestPermissions(r4, r5);
        }

        static boolean shouldShowRequestPermissionRationale(Activity r3, String r4) {
            return r3.shouldShowRequestPermissionRationale(r4);
        }
    }

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static <T> T requireViewById(Activity r3, int r4) {
            return (T) r3.requireViewById(r4);
        }
    }

    @RequiresApi(30)
    static class Api30Impl {
        private Api30Impl() {
        }

        static Display getDisplay(ContextWrapper r3) {
            return r3.getDisplay();
        }

        static void setLocusContext(@NonNull Activity r3, @Nullable LocusIdCompat r4, @Nullable Bundle r5) {
            if (r4 != null) goto L4;
            LocusId r6 = null;
        L5:
            r3.setLocusContext(r6, r5);
            return;
        L4:
            r6 = r4.toLocusId();
            goto L5
        }
    }

    @RequiresApi(31)
    static class Api31Impl {
        private Api31Impl() {
        }

        static boolean isLaunchedFromBubble(@NonNull Activity r3) {
            return r3.isLaunchedFromBubble();
        }

        @SuppressLint({"BanUncheckedReflection"})
        static boolean shouldShowRequestPermissionRationale(Activity r4, String r5) {
            PackageManager r3 = r4.getApplication().getPackageManager();     // Catch: Throwable -> L4
            return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", new Class[]{String.class}).invoke(r3, new Object[]{r5})).booleanValue();
        L5:
            return r4.shouldShowRequestPermissionRationale(r5);
        }
    }

    @RequiresApi(32)
    static class Api32Impl {
        private Api32Impl() {
        }

        static boolean shouldShowRequestPermissionRationale(Activity r3, String r4) {
            return r3.shouldShowRequestPermissionRationale(r4);
        }
    }

    public interface OnRequestPermissionsResultCallback {
        void onRequestPermissionsResult(int r3, @NonNull String[] r4, @NonNull int[] r5);
    }

    public interface PermissionCompatDelegate {
        boolean onActivityResult(@NonNull Activity r3, @IntRange(from = 0) int r4, int r5, @Nullable Intent r6);

        boolean requestPermissions(@NonNull Activity r3, @NonNull String[] r4, @IntRange(from = 0) int r5);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface RequestPermissionsRequestCodeValidator {
        void validateRequestPermissionsRequestCode(int r3);
    }

    @RequiresApi(21)
    static class SharedElementCallback21Impl extends android.app.SharedElementCallback {
        private final SharedElementCallback mCallback;

        SharedElementCallback21Impl(SharedElementCallback r3) {
            this.mCallback = r3;
        }

        public static /* synthetic */ void a(android.app.SharedElementCallback.OnSharedElementsReadyListener r3) {
            Api23Impl.onSharedElementsReady(r3);
        }

        @Override // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View r3, Matrix r4, RectF r5) {
            return this.mCallback.onCaptureSharedElementSnapshot(r3, r4, r5);
        }

        @Override // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context r3, Parcelable r4) {
            return this.mCallback.onCreateSnapshotView(r3, r4);
        }

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> r3, Map<String, View> r4) {
            this.mCallback.onMapSharedElements(r3, r4);
        }

        @Override // android.app.SharedElementCallback
        public void onRejectSharedElements(List<View> r3) {
            this.mCallback.onRejectSharedElements(r3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementEnd(List<String> r3, List<View> r4, List<View> r5) {
            this.mCallback.onSharedElementEnd(r3, r4, r5);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List<String> r3, List<View> r4, List<View> r5) {
            this.mCallback.onSharedElementStart(r3, r4, r5);
        }

        @Override // android.app.SharedElementCallback
        @RequiresApi(23)
        public void onSharedElementsArrived(List<String> r3, List<View> r4, final android.app.SharedElementCallback.OnSharedElementsReadyListener r5) {
            this.mCallback.onSharedElementsArrived(r3, r4, new b(r5));
        }
    }

    protected ActivityCompat() {
    }

    public static /* synthetic */ void a(Activity r3) {
        if (r3.isFinishing() == false) goto L5;
        return;
    L5:
        if (ActivityRecreator.recreate(r3) == true) goto L9;
        r3.recreate();
        return;
    }

    public static void finishAffinity(@NonNull Activity r3) {
        r3.finishAffinity();
    }

    public static void finishAfterTransition(@NonNull Activity r3) {
        Api21Impl.finishAfterTransition(r3);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static PermissionCompatDelegate getPermissionCompatDelegate() {
        return sDelegate;
    }

    @Nullable
    public static Uri getReferrer(@NonNull Activity r3) {
        return Api22Impl.getReferrer(r3);
    }

    @Deprecated
    public static boolean invalidateOptionsMenu(Activity r3) {
        r3.invalidateOptionsMenu();
        return true;
    }

    public static boolean isLaunchedFromBubble(@NonNull Activity r4) {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 31) goto L7;
        return Api31Impl.isLaunchedFromBubble(r4);
    L7:
        if (r3 != 30) goto L15;
        if (Api30Impl.getDisplay(r4) != null) goto L11;
    L13:
        return false;
    L11:
        if (Api30Impl.getDisplay(r4).getDisplayId() == 0) goto L13;
        return true;
    L15:
        if (r3 == 29) goto L17;
    L21:
        return false;
    L17:
        if (r4.getWindowManager().getDefaultDisplay() == null) goto L21;
        if (r4.getWindowManager().getDefaultDisplay().getDisplayId() == 0) goto L21;
        return true;
    }

    public static void postponeEnterTransition(@NonNull Activity r3) {
        Api21Impl.postponeEnterTransition(r3);
    }

    public static void recreate(@NonNull final Activity r3) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        r3.recreate();
        return;
    L6:
        new Handler(r3.getMainLooper()).post(new a(r3));
    }

    @Nullable
    public static DragAndDropPermissionsCompat requestDragAndDropPermissions(@NonNull Activity r3, @NonNull DragEvent r4) {
        return DragAndDropPermissionsCompat.request(r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void requestPermissions(@NonNull Activity r6, @NonNull String[] r7, @IntRange(from = 0) int r8) {
        PermissionCompatDelegate r3 = sDelegate;
        if (r3 != null) goto L5;
    L7:
        HashSet r4 = new HashSet();
        int r5 = 0;
        int r9 = 0;
    L9:
        if (r9 >= r7.length) goto L20;
        if (TextUtils.isEmpty(r7[r9]) == true) goto L19;
        if (Build.VERSION.SDK_INT >= 33) goto L17;
        if (TextUtils.equals(r7[r9], "android.permission.POST_NOTIFICATIONS") == false) goto L17;
        r4.add(Integer.valueOf(r9));
    L17:
        r9 = r9 + 1;
        goto L9
    L19:
        throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(r7) + " must not contain null or empty values");
    L20:
        int r10 = r4.size();
        if (r10 <= 0) goto L23;
        String[] r11 = new String[r7.length - r10];
    L24:
        if (r10 <= 0) goto L36;
        if (r10 != r7.length) goto L28;
        return;
    L28:
        int r12 = 0;
    L30:
        if (r5 >= r7.length) goto L36;
        if (r4.contains(Integer.valueOf(r5)) == true) goto L34;
        r11[r12] = r7[r5];
        r12 = r12 + 1;
    L34:
        r5 = r5 + 1;
    L36:
        if ((r6 instanceof RequestPermissionsRequestCodeValidator) == false) goto L38;
        ((RequestPermissionsRequestCodeValidator) r6).validateRequestPermissionsRequestCode(r8);
    L38:
        Api23Impl.requestPermissions(r6, r7, r8);
        return;
    L23:
        r11 = r7;
        goto L24
    L5:
        if (r3.requestPermissions(r6, r7, r8) == false) goto L7;
    }

    @NonNull
    public static <T extends View> T requireViewById(@NonNull Activity r3, @IdRes int r4) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        T r5 = (T) r3.findViewById(r4);
        if (r5 == null) goto L10;
        return r5;
    L10:
        throw new IllegalArgumentException("ID does not reference a View inside this Activity");
    L5:
        return (T) Api28Impl.requireViewById(r3, r4);
    }

    public static void setEnterSharedElementCallback(@NonNull Activity r3, @Nullable SharedElementCallback r4) {
        if (r4 == null) goto L4;
        SharedElementCallback21Impl r5 = new SharedElementCallback21Impl(r4);
    L5:
        Api21Impl.setEnterSharedElementCallback(r3, r5);
        return;
    L4:
        r5 = null;
        goto L5
    }

    public static void setExitSharedElementCallback(@NonNull Activity r3, @Nullable SharedElementCallback r4) {
        if (r4 == null) goto L4;
        SharedElementCallback21Impl r5 = new SharedElementCallback21Impl(r4);
    L5:
        Api21Impl.setExitSharedElementCallback(r3, r5);
        return;
    L4:
        r5 = null;
        goto L5
    }

    public static void setLocusContext(@NonNull Activity r3, @Nullable LocusIdCompat r4, @Nullable Bundle r5) {
        if (Build.VERSION.SDK_INT < 30) goto L6;
        Api30Impl.setLocusContext(r3, r4, r5);
        return;
    }

    public static void setPermissionCompatDelegate(@Nullable PermissionCompatDelegate r3) {
        sDelegate = r3;
    }

    public static boolean shouldShowRequestPermissionRationale(@NonNull Activity r3, @NonNull String r4) {
        int r5 = Build.VERSION.SDK_INT;
        if (r5 >= 33) goto L9;
        if (TextUtils.equals("android.permission.POST_NOTIFICATIONS", r4) == false) goto L9;
        return false;
    L9:
        if (r5 < 32) goto L13;
        return Api32Impl.shouldShowRequestPermissionRationale(r3, r4);
    L13:
        if (r5 != 31) goto L17;
        return Api31Impl.shouldShowRequestPermissionRationale(r3, r4);
    L17:
        return Api23Impl.shouldShowRequestPermissionRationale(r3, r4);
    }

    public static void startActivityForResult(@NonNull Activity r3, @NonNull Intent r4, int r5, @Nullable Bundle r6) {
        r3.startActivityForResult(r4, r5, r6);
    }

    public static void startIntentSenderForResult(@NonNull Activity r3, @NonNull IntentSender r4, int r5, @Nullable Intent r6, int r7, int r8, int r9, @Nullable Bundle r10) throws IntentSender.SendIntentException {
        r3.startIntentSenderForResult(r4, r5, r6, r7, r8, r9, r10);
    }

    public static void startPostponedEnterTransition(@NonNull Activity r3) {
        Api21Impl.startPostponedEnterTransition(r3);
    }
}
