package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {
    private static final float ADAPTIVE_ICON_INSET_FACTOR = 0.25f;
    private static final int AMBIENT_SHADOW_ALPHA = 30;
    private static final float BLUR_FACTOR = 0.010416667f;
    static final PorterDuff.Mode DEFAULT_TINT_MODE = null;
    private static final float DEFAULT_VIEW_PORT_SCALE = 0.6666667f;

    @VisibleForTesting
    static final String EXTRA_INT1 = "int1";

    @VisibleForTesting
    static final String EXTRA_INT2 = "int2";

    @VisibleForTesting
    static final String EXTRA_OBJ = "obj";

    @VisibleForTesting
    static final String EXTRA_STRING1 = "string1";

    @VisibleForTesting
    static final String EXTRA_TINT_LIST = "tint_list";

    @VisibleForTesting
    static final String EXTRA_TINT_MODE = "tint_mode";

    @VisibleForTesting
    static final String EXTRA_TYPE = "type";
    private static final float ICON_DIAMETER_FACTOR = 0.9166667f;
    private static final int KEY_SHADOW_ALPHA = 61;
    private static final float KEY_SHADOW_OFFSET_FACTOR = 0.020833334f;
    private static final String TAG = "IconCompat";
    public static final int TYPE_ADAPTIVE_BITMAP = 5;
    public static final int TYPE_BITMAP = 1;
    public static final int TYPE_DATA = 3;
    public static final int TYPE_RESOURCE = 2;
    public static final int TYPE_UNKNOWN = -1;
    public static final int TYPE_URI = 4;
    public static final int TYPE_URI_ADAPTIVE_BITMAP = 6;

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public byte[] mData;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int mInt1;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int mInt2;
    Object mObj1;

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Parcelable mParcelable;

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String mString1;

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ColorStateList mTintList;
    PorterDuff.Mode mTintMode;

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String mTintModeStr;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int mType;

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        @Nullable
        static IconCompat createFromIcon(@NonNull Context r3, @NonNull Icon r4) {
            int r5 = getType(r4);
            if (r5 != 2) goto L5;
            String r6 = getResPackage(r4);
            return IconCompat.createWithResource(IconCompat.getResources(r3, r6), r6, getResId(r4));
        L18:
            throw new IllegalArgumentException("Icon resource cannot be found");
        L5:
            if (r5 == 4) goto L13;
            if (r5 == 6) goto L11;
            IconCompat r7 = new IconCompat(-1);
            r7.mObj1 = r4;
            return r7;
        L11:
            return IconCompat.createWithAdaptiveBitmapContentUri(getUri(r4));
        L13:
            return IconCompat.createWithContentUri(getUri(r4));
        }

        static IconCompat createFromIconInner(@NonNull Object r3) {
            Preconditions.checkNotNull(r3);
            int r4 = getType(r3);
            if (r4 == 2) goto L15;
            if (r4 == 4) goto L13;
            if (r4 == 6) goto L11;
            IconCompat r5 = new IconCompat(-1);
            r5.mObj1 = r3;
            return r5;
        L11:
            return IconCompat.createWithAdaptiveBitmapContentUri(getUri(r3));
        L13:
            return IconCompat.createWithContentUri(getUri(r3));
        L15:
            return IconCompat.createWithResource(null, getResPackage(r3), getResId(r3));
        }

        @DrawableRes
        @IdRes
        static int getResId(@NonNull Object r6) {
            if (Build.VERSION.SDK_INT < 28) goto L21;
            return Api28Impl.getResId(r6);
        L21:
            return ((Integer) r6.getClass().getMethod("getResId", null).invoke(r6, null)).intValue();
        L13:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon resource", e);
            return 0;
        L9:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon resource", e);
            return 0;
        L11:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon resource", e);
            return 0;
        }

        @Nullable
        static String getResPackage(@NonNull Object r5) {
            if (Build.VERSION.SDK_INT < 28) goto L21;
            return Api28Impl.getResPackage(r5);
        L21:
            return (String) r5.getClass().getMethod("getResPackage", null).invoke(r5, null);
        L13:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon package", e);
            return null;
        L9:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon package", e);
            return null;
        L11:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon package", e);
            return null;
        }

        static int getType(@NonNull Object r6) {
            if (Build.VERSION.SDK_INT < 28) goto L21;
            return Api28Impl.getType(r6);
        L21:
            return ((Integer) r6.getClass().getMethod("getType", null).invoke(r6, null)).intValue();
        L13:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon type " + r6, e);
            return -1;
        L9:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon type " + r6, e);
            return -1;
        L11:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon type " + r6, e);
            return -1;
        }

        @Nullable
        static Uri getUri(@NonNull Object r5) {
            if (Build.VERSION.SDK_INT < 28) goto L21;
            return Api28Impl.getUri(r5);
        L21:
            return (Uri) r5.getClass().getMethod("getUri", null).invoke(r5, null);
        L13:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon uri", e);
            return null;
        L9:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon uri", e);
            return null;
        L11:
            e = move-exception;
            Log.e(IconCompat.TAG, "Unable to get icon uri", e);
            return null;
        }

        static Drawable loadDrawable(Icon r3, Context r4) {
            return r3.loadDrawable(r4);
        }

        static Icon toIcon(IconCompat r4, Context r5) {
            switch(r4.mType) {
                case -1: goto L35;
                case 0: goto L5;
                case 1: goto L26;
                case 2: goto L25;
                case 3: goto L24;
                case 4: goto L23;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            int r3 = Build.VERSION.SDK_INT;
            if (r3 < 30) goto L9;
            Icon r6 = Api30Impl.createWithAdaptiveBitmapContentUri(r4.getUri());
        L27:
            ColorStateList r7 = r4.mTintList;
            if (r7 == null) goto L30;
            r6.setTintList(r7);
        L30:
            PorterDuff.Mode r8 = r4.mTintMode;
            if (r8 == IconCompat.DEFAULT_TINT_MODE) goto L33;
            r6.setTintMode(r8);
        L33:
            return r6;
        L9:
            if (r5 == null) goto L18;
            InputStream r9 = r4.getUriInputStream(r5);
            if (r9 == null) goto L16;
            if (r3 < 26) goto L14;
            r6 = Api26Impl.createWithAdaptiveBitmap(BitmapFactory.decodeStream(r9));
            goto L27
        L14:
            r6 = Icon.createWithBitmap(IconCompat.createLegacyIconFromAdaptiveIcon(BitmapFactory.decodeStream(r9), false));
            goto L27
        L16:
            throw new IllegalStateException("Cannot load adaptive icon from uri: " + r4.getUri());
        L18:
            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + r4.getUri());
        L23:
            r6 = Icon.createWithContentUri((String) r4.mObj1);
            goto L27
        L24:
            r6 = Icon.createWithData((byte[]) r4.mObj1, r4.mInt1, r4.mInt2);
            goto L27
        L25:
            r6 = Icon.createWithResource(r4.getResPackage(), r4.mInt1);
            goto L27
        L26:
            r6 = Icon.createWithBitmap((Bitmap) r4.mObj1);
            goto L27
        L5:
            throw new IllegalArgumentException("Unknown type");
        L20:
            if (Build.VERSION.SDK_INT < 26) goto L22;
            r6 = Api26Impl.createWithAdaptiveBitmap((Bitmap) r4.mObj1);
            goto L27
        L22:
            r6 = Icon.createWithBitmap(IconCompat.createLegacyIconFromAdaptiveIcon((Bitmap) r4.mObj1, false));
            goto L27
        L35:
            return (Icon) r4.mObj1;
        }
    }

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static Drawable createAdaptiveIconDrawable(Drawable r3, Drawable r4) {
            return new AdaptiveIconDrawable(r3, r4);
        }

        static Icon createWithAdaptiveBitmap(Bitmap r3) {
            return Icon.createWithAdaptiveBitmap(r3);
        }
    }

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static int getResId(Object r3) {
            return ((Icon) r3).getResId();
        }

        static String getResPackage(Object r3) {
            return ((Icon) r3).getResPackage();
        }

        static int getType(Object r3) {
            return ((Icon) r3).getType();
        }

        static Uri getUri(Object r3) {
            return ((Icon) r3).getUri();
        }
    }

    @RequiresApi(30)
    static class Api30Impl {
        private Api30Impl() {
        }

        static Icon createWithAdaptiveBitmapContentUri(Uri r3) {
            return Icon.createWithAdaptiveBitmapContentUri(r3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface IconType {
    }

    static {
        DEFAULT_TINT_MODE = PorterDuff.Mode.SRC_IN;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public IconCompat() {
        this.mType = -1;
        this.mData = null;
        this.mParcelable = null;
        this.mInt1 = 0;
        this.mInt2 = 0;
        this.mTintList = null;
        this.mTintMode = DEFAULT_TINT_MODE;
        this.mTintModeStr = null;
    }

    @Nullable
    public static IconCompat createFromBundle(@NonNull Bundle r4) {
        int r3 = r4.getInt("type");
        IconCompat r5 = new IconCompat(r3);
        r5.mInt1 = r4.getInt(EXTRA_INT1);
        r5.mInt2 = r4.getInt(EXTRA_INT2);
        r5.mString1 = r4.getString(EXTRA_STRING1);
        if (r4.containsKey(EXTRA_TINT_LIST) == false) goto L6;
        r5.mTintList = (ColorStateList) r4.getParcelable(EXTRA_TINT_LIST);
    L6:
        if (r4.containsKey(EXTRA_TINT_MODE) == false) goto L9;
        r5.mTintMode = PorterDuff.Mode.valueOf(r4.getString(EXTRA_TINT_MODE));
    L9:
        switch(r3) {
            case -1: goto L16;
            case 0: goto L10;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L14;
            case 5: goto L16;
            case 6: goto L14;
            default: goto L10;
        };
    L10:
        Log.w(TAG, "Unknown type " + r3);
        return null;
    L12:
        r5.mObj1 = r4.getByteArray(EXTRA_OBJ);
        return r5;
    L14:
        r5.mObj1 = r4.getString(EXTRA_OBJ);
        return r5;
    L16:
        r5.mObj1 = r4.getParcelable(EXTRA_OBJ);
        return r5;
    }

    @Nullable
    @RequiresApi(23)
    public static IconCompat createFromIcon(@NonNull Context r3, @NonNull Icon r4) {
        Preconditions.checkNotNull(r4);
        return Api23Impl.createFromIcon(r3, r4);
    }

    @Nullable
    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat createFromIconOrNullIfZeroResId(@NonNull Icon r3) {
        if (Api23Impl.getType(r3) != 2) goto L9;
        if (Api23Impl.getResId(r3) != 0) goto L9;
        return null;
    L9:
        return Api23Impl.createFromIconInner(r3);
    }

    @VisibleForTesting
    static Bitmap createLegacyIconFromAdaptiveIcon(Bitmap r9, boolean r10) {
        int r3 = (int) (Math.min(r9.getWidth(), r9.getHeight()) * DEFAULT_VIEW_PORT_SCALE);
        Bitmap r4 = Bitmap.createBitmap(r3, r3, Bitmap.Config.ARGB_8888);
        Canvas r5 = new Canvas(r4);
        Paint r6 = new Paint(3);
        float r7 = r3;
        float r8 = 0.5f * r7;
        float r11 = ICON_DIAMETER_FACTOR * r8;
        if (r10 == false) goto L5;
        float r12 = BLUR_FACTOR * r7;
        r6.setColor(0);
        r6.setShadowLayer(r12, 0.0f, r7 * KEY_SHADOW_OFFSET_FACTOR, 1023410176);
        r5.drawCircle(r8, r8, r11, r6);
        r6.setShadowLayer(r12, 0.0f, 0.0f, 503316480);
        r5.drawCircle(r8, r8, r11, r6);
        r6.clearShadowLayer();
    L5:
        r6.setColor(ViewCompat.MEASURED_STATE_MASK);
        Shader.TileMode r13 = Shader.TileMode.CLAMP;
        BitmapShader r14 = new BitmapShader(r9, r13, r13);
        Matrix r15 = new Matrix();
        r15.setTranslate((-(r9.getWidth() - r3)) / 2.0f, (-(r9.getHeight() - r3)) / 2.0f);
        r14.setLocalMatrix(r15);
        r6.setShader(r14);
        r5.drawCircle(r8, r8, r11, r6);
        r5.setBitmap(null);
        return r4;
    }

    @NonNull
    public static IconCompat createWithAdaptiveBitmap(@NonNull Bitmap r3) {
        ObjectsCompat.requireNonNull(r3);
        IconCompat r4 = new IconCompat(5);
        r4.mObj1 = r3;
        return r4;
    }

    @NonNull
    public static IconCompat createWithAdaptiveBitmapContentUri(@NonNull String r3) {
        ObjectsCompat.requireNonNull(r3);
        IconCompat r4 = new IconCompat(6);
        r4.mObj1 = r3;
        return r4;
    }

    @NonNull
    public static IconCompat createWithBitmap(@NonNull Bitmap r3) {
        ObjectsCompat.requireNonNull(r3);
        IconCompat r4 = new IconCompat(1);
        r4.mObj1 = r3;
        return r4;
    }

    @NonNull
    public static IconCompat createWithContentUri(@NonNull String r3) {
        ObjectsCompat.requireNonNull(r3);
        IconCompat r4 = new IconCompat(4);
        r4.mObj1 = r3;
        return r4;
    }

    @NonNull
    public static IconCompat createWithData(@NonNull byte[] r3, int r4, int r5) {
        ObjectsCompat.requireNonNull(r3);
        IconCompat r6 = new IconCompat(3);
        r6.mObj1 = r3;
        r6.mInt1 = r4;
        r6.mInt2 = r5;
        return r6;
    }

    @NonNull
    public static IconCompat createWithResource(@NonNull Context r3, @DrawableRes int r4) {
        ObjectsCompat.requireNonNull(r3);
        return createWithResource(r3.getResources(), r3.getPackageName(), r4);
    }

    static Resources getResources(Context r3, String r4) {
        if ("android".equals(r4) == true) goto L5;
        PackageManager r5 = r3.getPackageManager();
        ApplicationInfo r6 = r5.getApplicationInfo(r4, 8192);     // Catch: PackageManager.NameNotFoundException -> L11
        if (r6 == null) goto L13;
        return r5.getResourcesForApplication(r6);
    L13:
        return null;
    L11:
        e = move-exception;
        Log.e(TAG, String.format("Unable to find pkg=%s for icon", new Object[]{r4}), e);
        return null;
    L5:
        return Resources.getSystem();
    }

    private Drawable loadDrawableInner(Context r6) {
        switch(this.mType) {
            case 1: goto L31;
            case 2: goto L21;
            case 3: goto L20;
            case 4: goto L15;
            case 5: goto L14;
            case 6: goto L5;
            default: goto L29;
        };
    L5:
        InputStream r3 = getUriInputStream(r6);
        if (r3 == null) goto L29;
        if (Build.VERSION.SDK_INT < 26) goto L12;
        return Api26Impl.createAdaptiveIconDrawable(null, new BitmapDrawable(r6.getResources(), BitmapFactory.decodeStream(r3)));
    L12:
        return new BitmapDrawable(r6.getResources(), createLegacyIconFromAdaptiveIcon(BitmapFactory.decodeStream(r3), false));
    L15:
        InputStream r4 = getUriInputStream(r6);
        if (r4 == null) goto L29;
        return new BitmapDrawable(r6.getResources(), BitmapFactory.decodeStream(r4));
    L21:
        String r5 = getResPackage();
        if (TextUtils.isEmpty(r5) == false) goto L24;
        r5 = r6.getPackageName();
    L24:
        Resources r7 = getResources(r6, r5);
        return ResourcesCompat.getDrawable(r7, this.mInt1, r6.getTheme());
    L27:
        e = move-exception;
        Log.e(TAG, String.format("Unable to load resource 0x%08x from pkg=%s", new Object[]{Integer.valueOf(this.mInt1), this.mObj1}), e);
    L29:
        return null;
    L14:
        return new BitmapDrawable(r6.getResources(), createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1, false));
    L20:
        return new BitmapDrawable(r6.getResources(), BitmapFactory.decodeByteArray((byte[]) this.mObj1, this.mInt1, this.mInt2));
    L31:
        return new BitmapDrawable(r6.getResources(), (Bitmap) this.mObj1);
    }

    private static String typeToString(int r3) {
        switch(r3) {
            case 1: goto L15;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L9;
            case 5: goto L7;
            case 6: goto L5;
            default: goto L3;
        };
    L3:
        return "UNKNOWN";
    L5:
        return "URI_MASKABLE";
    L7:
        return "BITMAP_MASKABLE";
    L9:
        return "URI";
    L11:
        return "DATA";
    L13:
        return "RESOURCE";
    L15:
        return "BITMAP";
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void addToShortcutIntent(@NonNull Intent r5, @Nullable Drawable r6, @NonNull Context r7) {
        checkResource(r7);
        int r3 = this.mType;
        if (r3 != 1) goto L5;
        Bitmap r8 = (Bitmap) this.mObj1;
        if (r6 == null) goto L31;
        r8 = r8.copy(r8.getConfig(), true);
    L31:
        if (r6 == null) goto L33;
        int r4 = r8.getWidth();
        int r9 = r8.getHeight();
        r6.setBounds(r4 / 2, r9 / 2, r4, r9);
        r6.draw(new Canvas(r8));
    L33:
        r5.putExtra("android.intent.extra.shortcut.ICON", r8);
        return;
    L5:
        if (r3 != 2) goto L7;
        Context r10 = r7.createPackageContext(getResPackage(), 0);     // Catch: PackageManager.NameNotFoundException -> L15
        if (r6 != null) goto L17;
        r5.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(r10, this.mInt1));     // Catch: PackageManager.NameNotFoundException -> L15
        return;
    L17:
        Drawable r11 = ContextCompat.getDrawable(r10, this.mInt1);     // Catch: PackageManager.NameNotFoundException -> L15
        if (r11.getIntrinsicWidth() > 0) goto L20;
    L23:
        int r12 = ((ActivityManager) r10.getSystemService("activity")).getLauncherLargeIconSize();     // Catch: PackageManager.NameNotFoundException -> L15
        r8 = Bitmap.createBitmap(r12, r12, Bitmap.Config.ARGB_8888);     // Catch: PackageManager.NameNotFoundException -> L15
    L24:
        r11.setBounds(0, 0, r8.getWidth(), r8.getHeight());     // Catch: PackageManager.NameNotFoundException -> L15
        r11.draw(new Canvas(r8));     // Catch: PackageManager.NameNotFoundException -> L15
        goto L31
    L20:
        if (r11.getIntrinsicHeight() <= 0) goto L23;
        r8 = Bitmap.createBitmap(r11.getIntrinsicWidth(), r11.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);     // Catch: PackageManager.NameNotFoundException -> L15
    L15:
        e = move-exception;
        throw new IllegalArgumentException("Can't find package " + this.mObj1, e);
    L7:
        if (r3 != 5) goto L10;
        r8 = createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1, true);
        goto L31
    L10:
        throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void checkResource(@NonNull Context r9) {
        if (this.mType != 2) goto L17;
        Object r3 = this.mObj1;
        if (r3 == null) goto L18;
        String r4 = (String) r3;
        if (r4.contains(":") == false) goto L20;
        String r5 = r4.split(":", -1)[1];
        String r6 = r5.split("/", -1)[0];
        String r7 = r5.split("/", -1)[1];
        String r8 = r4.split(":", -1)[0];
        if ("0_resource_name_obfuscated".equals(r7) == false) goto L13;
        Log.i(TAG, "Found obfuscated resource, not trying to update resource id for it");
        return;
    L13:
        String r10 = getResPackage();
        int r11 = getResources(r9, r10).getIdentifier(r7, r6, r8);
        if (this.mInt1 == r11) goto L19;
        Log.i(TAG, "Id has changed for " + r10 + " " + r4);
        this.mInt1 = r11;
        return;
    L19:
        return;
    L20:
        return;
    L18:
        return;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public Bitmap getBitmap() {
        int r3 = this.mType;
        if (r3 != (-1)) goto L11;
        Object r4 = this.mObj1;
        if ((r4 instanceof Bitmap) == true) goto L7;
        return null;
    L7:
        return (Bitmap) r4;
    L11:
        if (r3 != 1) goto L15;
        return (Bitmap) this.mObj1;
    L15:
        if (r3 != 5) goto L19;
        return createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1, true);
    L19:
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    @DrawableRes
    public int getResId() {
        int r3 = this.mType;
        if (r3 != (-1)) goto L7;
        return Api23Impl.getResId(this.mObj1);
    L7:
        if (r3 != 2) goto L11;
        return this.mInt1;
    L11:
        throw new IllegalStateException("called getResId() on " + this);
    }

    @NonNull
    public String getResPackage() {
        int r3 = this.mType;
        if (r3 != (-1)) goto L7;
        return Api23Impl.getResPackage(this.mObj1);
    L7:
        if (r3 != 2) goto L18;
        String r4 = this.mString1;
        if (r4 == null) goto L16;
        if (TextUtils.isEmpty(r4) == true) goto L16;
        return this.mString1;
    L16:
        return ((String) this.mObj1).split(":", -1)[0];
    L18:
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int getType() {
        int r3 = this.mType;
        if (r3 == (-1)) goto L5;
        return r3;
    L5:
        return Api23Impl.getType(this.mObj1);
    }

    @NonNull
    public Uri getUri() {
        int r3 = this.mType;
        if (r3 != (-1)) goto L7;
        return Api23Impl.getUri(this.mObj1);
    L7:
        if (r3 == 4) goto L14;
        if (r3 == 6) goto L14;
        throw new IllegalStateException("called getUri() on " + this);
    L14:
        return Uri.parse((String) this.mObj1);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public InputStream getUriInputStream(@NonNull Context r5) {
        Uri r3 = getUri();
        String r4 = r3.getScheme();
        if (HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT.equals(r4) == false) goto L5;
    L17:
        return r5.getContentResolver().openInputStream(r3);
    L13:
        e = move-exception;
        Log.w(TAG, "Unable to load image from URI: " + r3, e);
        return null;
    L5:
        if ("file".equals(r4) == true) goto L17;
        return new FileInputStream(new File((String) this.mObj1));
    L9:
        e = move-exception;
        Log.w(TAG, "Unable to load image from path: " + r3, e);
        return null;
    }

    @Nullable
    public Drawable loadDrawable(@NonNull Context r3) {
        checkResource(r3);
        return Api23Impl.loadDrawable(toIcon(r3), r3);
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void onPostParceling() {
        this.mTintMode = PorterDuff.Mode.valueOf(this.mTintModeStr);
        switch(this.mType) {
            case -1: goto L19;
            case 0: goto L27;
            case 1: goto L13;
            case 2: goto L7;
            case 3: goto L5;
            case 4: goto L7;
            case 5: goto L13;
            case 6: goto L7;
            default: goto L27;
        };
    L5:
        this.mObj1 = this.mData;
        return;
    L7:
        String r3 = new String(this.mData, Charset.forName("UTF-16"));
        this.mObj1 = r3;
        if (this.mType == 2) goto L10;
        return;
    L10:
        if (this.mString1 != null) goto L26;
        this.mString1 = r3.split(":", -1)[0];
        return;
    L26:
        return;
    L13:
        Parcelable r4 = this.mParcelable;
        if (r4 == null) goto L17;
        this.mObj1 = r4;
        return;
    L17:
        byte[] r5 = this.mData;
        this.mObj1 = r5;
        this.mType = 3;
        this.mInt1 = 0;
        this.mInt2 = r5.length;
        return;
    L19:
        Parcelable r6 = this.mParcelable;
        if (r6 == null) goto L24;
        this.mObj1 = r6;
        return;
    L24:
        throw new IllegalArgumentException("Invalid icon");
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void onPreParceling(boolean r4) {
        this.mTintModeStr = this.mTintMode.name();
        switch(this.mType) {
            case -1: goto L16;
            case 0: goto L4;
            case 1: goto L11;
            case 2: goto L9;
            case 3: goto L7;
            case 4: goto L5;
            case 5: goto L11;
            case 6: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        this.mData = this.mObj1.toString().getBytes(Charset.forName("UTF-16"));
        return;
    L7:
        this.mData = (byte[]) this.mObj1;
        return;
    L9:
        this.mData = ((String) this.mObj1).getBytes(Charset.forName("UTF-16"));
        return;
    L11:
        if (r4 == false) goto L14;
        Bitmap r5 = (Bitmap) this.mObj1;
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        r5.compress(Bitmap.CompressFormat.PNG, 90, r3);
        this.mData = r3.toByteArray();
        return;
    L14:
        this.mParcelable = (Parcelable) this.mObj1;
        return;
    L16:
        if (r4 == true) goto L20;
        this.mParcelable = (Parcelable) this.mObj1;
        return;
    L20:
        throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
    }

    @NonNull
    public IconCompat setTint(@ColorInt int r3) {
        return setTintList(ColorStateList.valueOf(r3));
    }

    @NonNull
    public IconCompat setTintList(@Nullable ColorStateList r3) {
        this.mTintList = r3;
        return this;
    }

    @NonNull
    public IconCompat setTintMode(@Nullable PorterDuff.Mode r3) {
        this.mTintMode = r3;
        return this;
    }

    @NonNull
    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        switch(this.mType) {
            case -1: goto L9;
            case 0: goto L5;
            case 1: goto L8;
            case 2: goto L7;
            case 3: goto L6;
            case 4: goto L7;
            case 5: goto L8;
            case 6: goto L7;
            default: goto L5;
        };
    L6:
        r3.putByteArray(EXTRA_OBJ, (byte[]) this.mObj1);
    L10:
        r3.putInt("type", this.mType);
        r3.putInt(EXTRA_INT1, this.mInt1);
        r3.putInt(EXTRA_INT2, this.mInt2);
        r3.putString(EXTRA_STRING1, this.mString1);
        ColorStateList r4 = this.mTintList;
        if (r4 == null) goto L13;
        r3.putParcelable(EXTRA_TINT_LIST, r4);
    L13:
        PorterDuff.Mode r5 = this.mTintMode;
        if (r5 == DEFAULT_TINT_MODE) goto L16;
        r3.putString(EXTRA_TINT_MODE, r5.name());
    L16:
        return r3;
    L7:
        r3.putString(EXTRA_OBJ, (String) this.mObj1);
        goto L10
    L8:
        r3.putParcelable(EXTRA_OBJ, (Bitmap) this.mObj1);
        goto L10
    L9:
        r3.putParcelable(EXTRA_OBJ, (Parcelable) this.mObj1);
        goto L10
    L5:
        throw new IllegalArgumentException("Invalid icon");
    }

    @NonNull
    @RequiresApi(23)
    @Deprecated
    public Icon toIcon() {
        return toIcon(null);
    }

    @NonNull
    public String toString() {
        if (this.mType == (-1)) goto L5;
        StringBuilder r3 = new StringBuilder("Icon(typ=");
        r3.append(typeToString(this.mType));
        switch(this.mType) {
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L14;
            case 6: goto L9;
            default: goto L16;
        };
    L9:
        r3.append(" uri=");
        r3.append(this.mObj1);
        goto L16
    L10:
        r3.append(" len=");
        r3.append(this.mInt1);
        if (this.mInt2 == 0) goto L16;
        r3.append(" off=");
        r3.append(this.mInt2);
        goto L16
    L13:
        r3.append(" pkg=");
        r3.append(this.mString1);
        r3.append(" id=");
        r3.append(String.format("0x%08x", new Object[]{Integer.valueOf(getResId())}));
        goto L16
    L14:
        r3.append(" size=");
        r3.append(((Bitmap) this.mObj1).getWidth());
        r3.append("x");
        r3.append(((Bitmap) this.mObj1).getHeight());
    L16:
        if (this.mTintList == null) goto L19;
        r3.append(" tint=");
        r3.append(this.mTintList);
    L19:
        if (this.mTintMode == DEFAULT_TINT_MODE) goto L21;
        r3.append(" mode=");
        r3.append(this.mTintMode);
    L21:
        r3.append(")");
        return r3.toString();
    L5:
        return String.valueOf(this.mObj1);
    }

    @NonNull
    @RequiresApi(23)
    public Icon toIcon(@Nullable Context r3) {
        return Api23Impl.toIcon(this, r3);
    }

    @Nullable
    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat createFromIcon(@NonNull Icon r3) {
        return Api23Impl.createFromIconInner(r3);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat createWithResource(@Nullable Resources r3, @NonNull String r4, @DrawableRes int r5) {
        ObjectsCompat.requireNonNull(r4);
        if (r5 == 0) goto L14;
        IconCompat r6 = new IconCompat(2);
        r6.mInt1 = r5;
        if (r3 != null) goto L15;
        r6.mObj1 = r4;
    L11:
        r6.mString1 = r4;
        return r6;
    L15:
        r6.mObj1 = r3.getResourceName(r5);     // Catch: Resources.NotFoundException -> L8
    L9:
        throw new IllegalArgumentException("Icon resource cannot be found");
    L14:
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    @NonNull
    public static IconCompat createWithAdaptiveBitmapContentUri(@NonNull Uri r3) {
        ObjectsCompat.requireNonNull(r3);
        return createWithAdaptiveBitmapContentUri(r3.toString());
    }

    @NonNull
    public static IconCompat createWithContentUri(@NonNull Uri r3) {
        ObjectsCompat.requireNonNull(r3);
        return createWithContentUri(r3.toString());
    }

    IconCompat(int r3) {
        this.mData = null;
        this.mParcelable = null;
        this.mInt1 = 0;
        this.mInt2 = 0;
        this.mTintList = null;
        this.mTintMode = DEFAULT_TINT_MODE;
        this.mTintModeStr = null;
        this.mType = r3;
    }
}
