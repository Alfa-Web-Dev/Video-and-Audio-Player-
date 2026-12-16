package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class IntentCompat {

    @SuppressLint({"ActionValue"})
    public static final String ACTION_CREATE_REMINDER = "android.intent.action.CREATE_REMINDER";
    public static final String CATEGORY_LEANBACK_LAUNCHER = "android.intent.category.LEANBACK_LAUNCHER";
    public static final String EXTRA_HTML_TEXT = "android.intent.extra.HTML_TEXT";
    public static final String EXTRA_START_PLAYBACK = "android.intent.extra.START_PLAYBACK";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TIME = "android.intent.extra.TIME";

    @RequiresApi(33)
    static class Api33Impl {
        private Api33Impl() {
        }

        static <T> T[] getParcelableArrayExtra(@NonNull Intent r3, @Nullable String r4, @NonNull Class<T> r5) {
            return (T[]) r3.getParcelableArrayExtra(r4, r5);
        }

        static <T> ArrayList<T> getParcelableArrayListExtra(@NonNull Intent r3, @Nullable String r4, @NonNull Class<? extends T> r5) {
            return r3.getParcelableArrayListExtra(r4, r5);
        }

        static <T> T getParcelableExtra(@NonNull Intent r3, @Nullable String r4, @NonNull Class<T> r5) {
            return (T) r3.getParcelableExtra(r4, r5);
        }

        static <T extends Serializable> T getSerializableExtra(@NonNull Intent r3, @Nullable String r4, @NonNull Class<T> r5) {
            return (T) r3.getSerializableExtra(r4, r5);
        }
    }

    private IntentCompat() {
    }

    @NonNull
    public static Intent createManageUnusedAppRestrictionsIntent(@NonNull Context r5, @NonNull String r6) {
        if (PackageManagerCompat.areUnusedAppRestrictionsAvailable(r5.getPackageManager()) == false) goto L14;
        int r3 = Build.VERSION.SDK_INT;
        if (r3 >= 31) goto L7;
        Intent r7 = new Intent(PackageManagerCompat.ACTION_PERMISSION_REVOCATION_SETTINGS).setData(Uri.fromParts("package", r6, null));
        if (r3 < 30) goto L12;
        return r7;
    L12:
        return r7.setPackage((String) Preconditions.checkNotNull(PackageManagerCompat.getPermissionRevocationVerifierApp(r5.getPackageManager())));
    L7:
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", r6, null));
    L14:
        throw new UnsupportedOperationException("Unused App Restriction features are not available on this device");
    }

    @Nullable
    @SuppressLint({"ArrayReturn", "NullableCollection"})
    public static Parcelable[] getParcelableArrayExtra(@NonNull Intent r3, @Nullable String r4, @NonNull Class<? extends Parcelable> r5) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return (Parcelable[]) Api33Impl.getParcelableArrayExtra(r3, r4, r5);
    L7:
        return r3.getParcelableArrayExtra(r4);
    }

    @Nullable
    @SuppressLint({"ConcreteCollection", "NullableCollection"})
    public static <T> ArrayList<T> getParcelableArrayListExtra(@NonNull Intent r3, @Nullable String r4, @NonNull Class<? extends T> r5) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api33Impl.getParcelableArrayListExtra(r3, r4, r5);
    L7:
        return r3.getParcelableArrayListExtra(r4);
    }

    @Nullable
    public static <T> T getParcelableExtra(@NonNull Intent r3, @Nullable String r4, @NonNull Class<T> r5) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        T r6 = (T) r3.getParcelableExtra(r4);
        if (r5.isInstance(r6) == false) goto L9;
        return r6;
    L9:
        return null;
    L5:
        return (T) Api33Impl.getParcelableExtra(r3, r4, r5);
    }

    @Nullable
    public static <T extends Serializable> T getSerializableExtra(@NonNull Intent r3, @Nullable String r4, @NonNull Class<T> r5) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        T r6 = (T) r3.getSerializableExtra(r4);
        if (r5.isInstance(r6) == false) goto L9;
        return r6;
    L9:
        return null;
    L5:
        return (T) Api33Impl.getSerializableExtra(r3, r4, r5);
    }

    @NonNull
    public static Intent makeMainSelectorActivity(@NonNull String r3, @NonNull String r4) {
        return Intent.makeMainSelectorActivity(r3, r4);
    }
}
