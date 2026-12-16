package androidx.core.content.res;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.annotation.AnyRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FontRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class ResourcesCompat {

    @AnyRes
    public static final int ID_NULL = 0;
    private static final String TAG = "ResourcesCompat";
    private static final Object sColorStateCacheLock = null;

    @GuardedBy("sColorStateCacheLock")
    private static final WeakHashMap<ColorStateListCacheKey, SparseArray<ColorStateListCacheEntry>> sColorStateCaches = null;
    private static final ThreadLocal<TypedValue> sTempTypedValue = null;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static Drawable getDrawable(Resources r3, int r4, Resources.Theme r5) {
            return r3.getDrawable(r4, r5);
        }

        static Drawable getDrawableForDensity(Resources r3, int r4, int r5, Resources.Theme r6) {
            return r3.getDrawableForDensity(r4, r5, r6);
        }
    }

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        static int getColor(Resources r3, int r4, Resources.Theme r5) {
            return r3.getColor(r4, r5);
        }

        @NonNull
        static ColorStateList getColorStateList(@NonNull Resources r3, @ColorRes int r4, @Nullable Resources.Theme r5) {
            return r3.getColorStateList(r4, r5);
        }
    }

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        static float getFloat(@NonNull Resources r3, @DimenRes int r4) {
            return r3.getFloat(r4);
        }
    }

    private static class ColorStateListCacheEntry {
        final Configuration mConfiguration;
        final int mThemeHash;
        final ColorStateList mValue;

        ColorStateListCacheEntry(@NonNull ColorStateList r3, @NonNull Configuration r4, @Nullable Resources.Theme r5) {
            this.mValue = r3;
            this.mConfiguration = r4;
            if (r5 != null) goto L5;
            int r6 = 0;
        L6:
            this.mThemeHash = r6;
            return;
        L5:
            r6 = r5.hashCode();
            goto L6
        }
    }

    private static final class ColorStateListCacheKey {
        final Resources mResources;
        final Resources.Theme mTheme;

        ColorStateListCacheKey(@NonNull Resources r3, @Nullable Resources.Theme r4) {
            this.mResources = r3;
            this.mTheme = r4;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L15:
            return false;
        L8:
            if (ColorStateListCacheKey.class != r5.getClass()) goto L15;
            ColorStateListCacheKey r6 = (ColorStateListCacheKey) r5;
            if (this.mResources.equals(r6.mResources) == false) goto L15;
            if (ObjectsCompat.equals(this.mTheme, r6.mTheme) == false) goto L15;
            return true;
        }

        public int hashCode() {
            return ObjectsCompat.hash(new Object[]{this.mResources, this.mTheme});
        }
    }

    public static abstract class FontCallback {
        public FontCallback() {
        }

        public static /* synthetic */ void a(FontCallback r3, Typeface r4) {
            r3.onFontRetrieved(r4);
        }

        public static /* synthetic */ void b(FontCallback r3, int r4) {
            r3.onFontRetrievalFailed(r4);
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static Handler getHandler(@Nullable Handler r3) {
            if (r3 == null) goto L4;
            return r3;
        L4:
            return new Handler(Looper.getMainLooper());
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public final void callbackFailAsync(final int r3, @Nullable Handler r4) {
            getHandler(r4).post(new b(this, r3));
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public final void callbackSuccessAsync(@NonNull final Typeface r3, @Nullable Handler r4) {
            getHandler(r4).post(new a(this, r3));
        }

        public abstract void onFontRetrievalFailed(int r3);

        public abstract void onFontRetrieved(@NonNull Typeface r3);
    }

    public static final class ThemeCompat {

        @RequiresApi(23)
        static class Api23Impl {
            private static Method sRebaseMethod;
            private static boolean sRebaseMethodFetched;
            private static final Object sRebaseMethodLock = null;

            static {
                sRebaseMethodLock = new Object();
            }

            private Api23Impl() {
            }

            @SuppressLint({"BanUncheckedReflection"})
            static void rebase(@NonNull Resources.Theme r6) {
                Object r3 = sRebaseMethodLock;
                monitor-enter(r3);
            L10:
                th = move-exception;
                throw th;
            L6:
                if (sRebaseMethodFetched == false) goto L27;
            L15:
                Method r4 = sRebaseMethod;     // Catch: Throwable -> L10
                if (r4 != null) goto L31;
            L23:
                monitor-exit(r3);     // Catch: Throwable -> L10
                return;
            L31:
                r4.invoke(r6, null);     // Catch: Throwable -> L10 Throwable -> L19 IllegalAccessException -> L21
            L19:
                e = move-exception;
                Log.i(ResourcesCompat.TAG, "Failed to invoke rebase() method via reflection", e);     // Catch: Throwable -> L10
                sRebaseMethod = null;     // Catch: Throwable -> L10
                goto L23
            L27:
                Method r5 = Resources.Theme.class.getDeclaredMethod("rebase", null);     // Catch: Throwable -> L10 NoSuchMethodException -> L12
                sRebaseMethod = r5;     // Catch: Throwable -> L10 NoSuchMethodException -> L12
                r5.setAccessible(true);     // Catch: Throwable -> L10 NoSuchMethodException -> L12
            L14:
                sRebaseMethodFetched = true;     // Catch: Throwable -> L10
                goto L15
            L12:
                e = move-exception;
                Log.i(ResourcesCompat.TAG, "Failed to retrieve rebase() method", e);     // Catch: Throwable -> L10
                goto L14
            }
        }

        @RequiresApi(29)
        static class Api29Impl {
            private Api29Impl() {
            }

            static void rebase(@NonNull Resources.Theme r3) {
                r3.rebase();
            }
        }

        private ThemeCompat() {
        }

        public static void rebase(@NonNull Resources.Theme r3) {
            if (Build.VERSION.SDK_INT < 29) goto L6;
            Api29Impl.rebase(r3);
            return;
        L6:
            Api23Impl.rebase(r3);
        }
    }

    static {
        sTempTypedValue = new ThreadLocal();
        sColorStateCaches = new WeakHashMap(0);
        sColorStateCacheLock = new Object();
    }

    private ResourcesCompat() {
    }

    private static void addColorStateListToCache(@NonNull ColorStateListCacheKey r3, @ColorRes int r4, @NonNull ColorStateList r5, @Nullable Resources.Theme r6) {
        Object r7 = sColorStateCacheLock;
        monitor-enter(r7);
        WeakHashMap<ColorStateListCacheKey, SparseArray<ColorStateListCacheEntry>> r8 = sColorStateCaches;     // Catch: Throwable -> L7
        SparseArray<ColorStateListCacheEntry> r9 = r8.get(r3);     // Catch: Throwable -> L7
        if (r9 != null) goto L9;
        r9 = new SparseArray();     // Catch: Throwable -> L7
        r8.put(r3, r9);     // Catch: Throwable -> L7
    L9:
        r9.append(r4, new ColorStateListCacheEntry(r5, r3.mResources.getConfiguration(), r6));     // Catch: Throwable -> L7
        monitor-exit(r7);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void clearCachesForTheme(@NonNull Resources.Theme r3) {
        Object r4 = sColorStateCacheLock;
        monitor-enter(r4);
        Iterator<ColorStateListCacheKey> r5 = sColorStateCaches.keySet().iterator();     // Catch: Throwable -> L12
    L6:
        if (r5.hasNext() == false) goto L14;
        ColorStateListCacheKey r6 = r5.next();     // Catch: Throwable -> L12
        if (r6 == null) goto L6;
        if (r3.equals(r6.mTheme) == false) goto L6;
        r5.remove();     // Catch: Throwable -> L12
        goto L6
    L14:
        monitor-exit(r4);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Nullable
    private static ColorStateList getCachedColorStateList(@NonNull ColorStateListCacheKey r5, @ColorRes int r6) {
        Object r3 = sColorStateCacheLock;
        monitor-enter(r3);
        SparseArray<ColorStateListCacheEntry> r4 = sColorStateCaches.get(r5);     // Catch: Throwable -> L17
        if (r4 != null) goto L7;
    L26:
        monitor-exit(r3);     // Catch: Throwable -> L17
        return null;
    L7:
        if (r4.size() <= 0) goto L26;
        ColorStateListCacheEntry r7 = r4.get(r6);     // Catch: Throwable -> L17
        if (r7 == null) goto L26;
        if (r7.mConfiguration.equals(r5.mResources.getConfiguration()) == false) goto L25;
        Resources.Theme r8 = r5.mTheme;     // Catch: Throwable -> L17
        if (r8 == null) goto L15;
    L19:
        if (r8 == null) goto L25;
        if (r7.mThemeHash != r8.hashCode()) goto L25;
    L22:
        ColorStateList r9 = r7.mValue;     // Catch: Throwable -> L17
        monitor-exit(r3);     // Catch: Throwable -> L17
        return r9;
    L15:
        if (r7.mThemeHash == 0) goto L22;
    L25:
        r4.remove(r6);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    @Nullable
    public static Typeface getCachedFont(@NonNull Context r8, @FontRes int r9) throws Resources.NotFoundException {
        if (r8.isRestricted() == false) goto L7;
        return null;
    L7:
        return loadFont(r8, r9, new TypedValue(), 0, null, null, false, true);
    }

    @ColorInt
    public static int getColor(@NonNull Resources r3, @ColorRes int r4, @Nullable Resources.Theme r5) throws Resources.NotFoundException {
        return Api23Impl.getColor(r3, r4, r5);
    }

    @Nullable
    public static ColorStateList getColorStateList(@NonNull Resources r3, @ColorRes int r4, @Nullable Resources.Theme r5) throws Resources.NotFoundException {
        ColorStateListCacheKey r6 = new ColorStateListCacheKey(r3, r5);
        ColorStateList r7 = getCachedColorStateList(r6, r4);
        if (r7 == null) goto L5;
        return r7;
    L5:
        ColorStateList r8 = inflateColorStateList(r3, r4, r5);
        if (r8 == null) goto L10;
        addColorStateListToCache(r6, r4, r8, r5);
        return r8;
    L10:
        return Api23Impl.getColorStateList(r3, r4, r5);
    }

    @Nullable
    public static Drawable getDrawable(@NonNull Resources r3, @DrawableRes int r4, @Nullable Resources.Theme r5) throws Resources.NotFoundException {
        return Api21Impl.getDrawable(r3, r4, r5);
    }

    @Nullable
    public static Drawable getDrawableForDensity(@NonNull Resources r3, @DrawableRes int r4, int r5, @Nullable Resources.Theme r6) throws Resources.NotFoundException {
        return Api21Impl.getDrawableForDensity(r3, r4, r5, r6);
    }

    public static float getFloat(@NonNull Resources r3, @DimenRes int r4) {
        if (Build.VERSION.SDK_INT >= 29) goto L5;
        TypedValue r5 = getTypedValue();
        r3.getValue(r4, r5, true);
        if (r5.type != 4) goto L11;
        return r5.getFloat();
    L11:
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(r4) + " type #0x" + Integer.toHexString(r5.type) + " is not valid");
    L5:
        return Api29Impl.getFloat(r3, r4);
    }

    @Nullable
    public static Typeface getFont(@NonNull Context r8, @FontRes int r9) throws Resources.NotFoundException {
        if (r8.isRestricted() == false) goto L7;
        return null;
    L7:
        return loadFont(r8, r9, new TypedValue(), 0, null, null, false, false);
    }

    @NonNull
    private static TypedValue getTypedValue() {
        ThreadLocal<TypedValue> r3 = sTempTypedValue;
        TypedValue r4 = r3.get();
        if (r4 != null) goto L6;
        TypedValue r5 = new TypedValue();
        r3.set(r5);
        return r5;
    L6:
        return r4;
    }

    @Nullable
    private static ColorStateList inflateColorStateList(Resources r3, int r4, @Nullable Resources.Theme r5) {
        if (isColorInt(r3, r4) == false) goto L11;
        return null;
    L11:
        return ColorStateListInflaterCompat.createFromXml(r3, r3.getXml(r4), r5);
    L8:
        e = move-exception;
        Log.w(TAG, "Failed to inflate ColorStateList, leaving it to the framework", e);
        return null;
    }

    private static boolean isColorInt(@NonNull Resources r3, @ColorRes int r4) {
        TypedValue r5 = getTypedValue();
        r3.getValue(r4, r5, true);
        int r6 = r5.type;
        if (r6 >= 28) goto L5;
        return false;
    L5:
        if (r6 > 31) goto L9;
        return true;
    L9:
        return false;
    }

    private static Typeface loadFont(@NonNull Context r9, int r10, @NonNull TypedValue r11, int r12, @Nullable FontCallback r13, @Nullable Handler r14, boolean r15, boolean r16) {
        Resources r3 = r9.getResources();
        r3.getValue(r10, r11, true);
        Typeface r17 = loadFont(r9, r3, r11, r10, r12, r13, r14, r15, r16);
        if (r17 != null) goto L9;
        if (r13 != null) goto L9;
        if (r16 == true) goto L9;
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(r10) + " could not be retrieved.");
    L9:
        return r17;
    }

    public static void getFont(@NonNull Context r8, @FontRes int r9, @NonNull FontCallback r10, @Nullable Handler r11) throws Resources.NotFoundException {
        Preconditions.checkNotNull(r10);
        if (r8.isRestricted() == false) goto L6;
        r10.callbackFailAsync(-4, r11);
        return;
    L6:
        loadFont(r8, r9, new TypedValue(), 0, r10, r11, false, false);
    }

    private static Typeface loadFont(@NonNull Context r13, Resources r14, @NonNull TypedValue r15, int r16, int r17, @Nullable FontCallback r18, @Nullable Handler r19, boolean r20, boolean r21) {
        CharSequence r3 = r15.string;
        if (r3 == null) goto L49;
        String r4 = r3.toString();
        if (r4.startsWith("res/") == true) goto L9;
        if (r18 == null) goto L8;
        r18.callbackFailAsync(-3, r19);
    L8:
        return null;
    L9:
        Typeface r5 = TypefaceCompat.findFromCache(r14, r16, r4, r15.assetCookie, r17);
        if (r5 == null) goto L14;
        if (r18 == null) goto L13;
        r18.callbackSuccessAsync(r5, r19);
    L13:
        return r5;
    L14:
        if (r21 == false) goto L52;
        return null;
    L52:
    L23:
        e = e;
    L43:
        Log.e(TAG, "Failed to read xml resource " + r4, e);
    L45:
        if (r18 == null) goto L47;
        r18.callbackFailAsync(-3, r19);
    L47:
        return null;
    L25:
        e = e;
    L44:
        Log.e(TAG, "Failed to parse xml resource " + r4, e);
        goto L45
    L17:
        if (r4.toLowerCase().endsWith(".xml") == false) goto L36;
        FontResourcesParserCompat.FamilyResourceEntry r6 = FontResourcesParserCompat.parse(r14.getXml(r16), r14);     // Catch: IOException -> L23 XmlPullParserException -> L25
        if (r6 != null) goto L50;
        Log.e(TAG, "Failed to find font-family tag");     // Catch: IOException -> L23 XmlPullParserException -> L25
        if (r18 == null) goto L27;
        r18.callbackFailAsync(-3, r19);     // Catch: IOException -> L23 XmlPullParserException -> L25
    L27:
        return null;
    L50:
        return TypefaceCompat.createFromResourcesFamilyXml(r13, r6, r14, r16, r4, r15.assetCookie, r17, r18, r19, r20);
    L32:
        e = e;
        r4 = r4;
    L34:
        e = e;
        r4 = r4;
        goto L44
    L36:
        Typeface r110 = TypefaceCompat.createFromResourcesFontFile(r13, r14, r16, r4, r15.assetCookie, r17);     // Catch: IOException -> L23 XmlPullParserException -> L25
        if (r18 == null) goto L42;
        if (r110 == null) goto L41;
        r18.callbackSuccessAsync(r110, r19);     // Catch: IOException -> L23 XmlPullParserException -> L25
        return r110;
    L41:
        r18.callbackFailAsync(-3, r19);     // Catch: IOException -> L23 XmlPullParserException -> L25
    L42:
        return r110;
    L49:
        throw new Resources.NotFoundException("Resource \"" + r14.getResourceName(r16) + "\" (" + Integer.toHexString(r16) + ") is not a Font: " + r15);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface getFont(@NonNull Context r8, @FontRes int r9, @NonNull TypedValue r10, int r11, @Nullable FontCallback r12) throws Resources.NotFoundException {
        if (r8.isRestricted() == false) goto L7;
        return null;
    L7:
        return loadFont(r8, r9, r10, r11, r12, null, true, false);
    }
}
