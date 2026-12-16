package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(26)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {
    private static final String ABORT_CREATION_METHOD = "abortCreation";
    private static final String ADD_FONT_FROM_ASSET_MANAGER_METHOD = "addFontFromAssetManager";
    private static final String ADD_FONT_FROM_BUFFER_METHOD = "addFontFromBuffer";
    private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    private static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
    private static final String FREEZE_METHOD = "freeze";
    private static final int RESOLVE_BY_FONT_TABLE = -1;
    private static final String TAG = "TypefaceCompatApi26Impl";
    protected final Method mAbortCreation;
    protected final Method mAddFontFromAssetManager;
    protected final Method mAddFontFromBuffer;
    protected final Method mCreateFromFamiliesWithDefault;
    protected final Class<?> mFontFamily;
    protected final Constructor<?> mFontFamilyCtor;
    protected final Method mFreeze;

    public TypefaceCompatApi26Impl() {
        Class<?> r3 = obtainFontFamily();     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Constructor<?> r4 = obtainFontFamilyCtor(r3);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r5 = obtainAddFontFromAssetManagerMethod(r3);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r6 = obtainAddFontFromBufferMethod(r3);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r7 = obtainFreezeMethod(r3);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r8 = obtainAbortCreationMethod(r3);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r9 = obtainCreateFromFamiliesWithDefaultMethod(r3);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
    L9:
        this.mFontFamily = r3;
        this.mFontFamilyCtor = r4;
        this.mAddFontFromAssetManager = r5;
        this.mAddFontFromBuffer = r6;
        this.mFreeze = r7;
        this.mAbortCreation = r8;
        this.mCreateFromFamiliesWithDefault = r9;
        return;
    L7:
        e = move-exception;
        Log.e(TAG, "Unable to collect necessary methods for class " + e.getClass().getName(), e);
        r3 = null;
        r4 = null;
        r5 = null;
        r6 = null;
        r7 = null;
        r8 = null;
        r9 = null;
        goto L9
    }

    private void abortCreation(Object r3) {
        this.mAbortCreation.invoke(r3, null);     // Catch: Throwable -> L4
        return;
    }

    private boolean addFontFromAssetManager(Context r11, Object r12, String r13, int r14, int r15, int r16, @Nullable FontVariationAxis[] r17) {
        return ((Boolean) this.mAddFontFromAssetManager.invoke(r12, new Object[]{r11.getAssets(), r13, 0, Boolean.FALSE, Integer.valueOf(r14), Integer.valueOf(r15), Integer.valueOf(r16), r17})).booleanValue();
    L5:
        return false;
    }

    private boolean addFontFromBuffer(Object r3, ByteBuffer r4, int r5, int r6, int r7) {
        return ((Boolean) this.mAddFontFromBuffer.invoke(r3, new Object[]{r4, Integer.valueOf(r5), null, Integer.valueOf(r6), Integer.valueOf(r7)})).booleanValue();
    L4:
        return false;
    }

    private boolean freeze(Object r3) {
        return ((Boolean) this.mFreeze.invoke(r3, null)).booleanValue();
    L4:
        return false;
    }

    private boolean isFontFamilyPrivateAPIAvailable() {
        if (this.mAddFontFromAssetManager != null) goto L6;
        Log.w(TAG, "Unable to collect necessary private methods. Fallback to legacy implementation.");
    L6:
        if (this.mAddFontFromAssetManager == null) goto L9;
        return true;
    L9:
        return false;
    }

    @Nullable
    private Object newFamily() {
        return this.mFontFamilyCtor.newInstance(null);
    L8:
        return null;
    }

    @Nullable
    protected Typeface createFromFamiliesWithDefault(Object r5) {
        Object r3 = Array.newInstance(this.mFontFamily, 1);     // Catch: Throwable -> L5
        Array.set(r3, 0, r5);     // Catch: Throwable -> L5
        return (Typeface) this.mCreateFromFamiliesWithDefault.invoke(null, new Object[]{r3, -1, -1});
    L5:
        return null;
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    public Typeface createFromFontFamilyFilesResourceEntry(Context r10, FontResourcesParserCompat.FontFamilyFilesResourceEntry r11, Resources r12, int r13) {
        if (isFontFamilyPrivateAPIAvailable() == false) goto L5;
        Object r3 = newFamily();
        if (r3 != null) goto L9;
        return null;
    L9:
        FontResourcesParserCompat.FontFileResourceEntry[] r14 = r11.getEntries();
        int r15 = r14.length;
        int r8 = 0;
    L10:
        if (r8 >= r15) goto L17;
        FontResourcesParserCompat.FontFileResourceEntry r4 = r14[r8];
        String r5 = r4.getFileName();
        int r6 = r4.getTtcIndex();
        int r7 = r4.getWeight();
        boolean r9 = r4.isItalic();
        Context r16 = r10;
        if (addFontFromAssetManager(r16, r3, r5, r6, r7, r9 ? 1 : 0, FontVariationAxis.fromFontVariationSettings(r4.getVariationSettings())) == false) goto L13;
        r8 = r8 + 1;
        r10 = r16;
        goto L10
    L13:
        abortCreation(r3);
        return null;
    L17:
        if (freeze(r3) == true) goto L20;
        return null;
    L20:
        return createFromFamiliesWithDefault(r3);
    L5:
        return super.createFromFontFamilyFilesResourceEntry(r10, r11, r12, r13);
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    public Typeface createFromFontInfo(Context r10, @Nullable CancellationSignal r11, @NonNull FontsContractCompat.FontInfo[] r12, int r13) {
        if (r12.length >= 1) goto L6;
        return null;
    L6:
        if (isFontFamilyPrivateAPIAvailable() == true) goto L25;
        FontsContractCompat.FontInfo r14 = findBestInfo(r12, r13);
        ParcelFileDescriptor r15 = r10.getContentResolver().openFileDescriptor(r14.getUri(), "r", r11);     // Catch: IOException -> L24
        if (r15 != null) goto L52;
        if (r15 == null) goto L12;
        r15.close();     // Catch: IOException -> L24
    L12:
        return null;
    L52:
        Typeface r16 = new Typeface.Builder(r15.getFileDescriptor()).setWeight(r14.getWeight()).setItalic(r14.isItalic()).build();     // Catch: Throwable -> L16
        r15.close();     // Catch: IOException -> L24
        return r16;
    L16:
        th = move-exception;
        r15.close();     // Catch: Throwable -> L20
    L60:
        throw th;     // Catch: IOException -> L24
    L20:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L24
        throw th;     // Catch: IOException -> L24
    L24:
        return null;
    L25:
        Map<Uri, ByteBuffer> r17 = TypefaceCompatUtil.readFontInfoIntoByteBuffer(r10, r12, r11);
        Object r4 = newFamily();
        if (r4 != null) goto L28;
        return null;
    L28:
        int r18 = r12.length;
        int r3 = 0;
        boolean r5 = false;
    L29:
        if (r3 >= r18) goto L39;
        FontsContractCompat.FontInfo r6 = r12[r3];
        ByteBuffer r7 = r17.get(r6.getUri());
        if (r7 != null) goto L33;
        Object r8 = r4;
    L38:
        r3 = r3 + 1;
        r4 = r8;
        r5 = r5;
        goto L29
    L33:
        boolean r9 = addFontFromBuffer(r4, r7, r6.getTtcIndex(), r6.getWeight(), r6.isItalic() ? 1 : 0);
        r8 = r4;
        if (r9 == false) goto L35;
        r5 = true;
        goto L38
    L35:
        abortCreation(r8);
        return null;
    L39:
        Object r19 = r4;
        if (r5 == true) goto L44;
        abortCreation(r19);
        return null;
    L44:
        if (freeze(r19) == true) goto L46;
        return null;
    L46:
        Typeface r110 = createFromFamiliesWithDefault(r19);
        if (r110 != null) goto L50;
        return null;
    L50:
        return Typeface.create(r110, r13);
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    @RequiresApi(29)
    public /* bridge */ /* synthetic */ Typeface createFromFontInfoWithFallback(@NonNull Context r3, @Nullable CancellationSignal r4, @NonNull List r5, int r6) {
        return super.createFromFontInfoWithFallback(r3, r4, r5, r6);
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    public Typeface createFromResourcesFontFile(Context r10, Resources r11, int r12, String r13, int r14) {
        if (isFontFamilyPrivateAPIAvailable() == false) goto L5;
        Object r3 = newFamily();
        if (r3 != null) goto L10;
        return null;
    L10:
        if (addFontFromAssetManager(r10, r3, r13, 0, -1, -1, null) == true) goto L14;
        abortCreation(r3);
        return null;
    L14:
        if (freeze(r3) == true) goto L17;
        return null;
    L17:
        return createFromFamiliesWithDefault(r3);
    L5:
        return super.createFromResourcesFontFile(r10, r11, r12, r13, r14);
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    @NonNull
    Typeface createWeightStyle(@NonNull Context r3, @NonNull Typeface r4, int r5, boolean r6) {
        Typeface r7 = WeightTypefaceApi26.createWeightStyle(r4, r5, r6);     // Catch: RuntimeException -> L4
    L5:
        if (r7 == null) goto L7;
        return r7;
    L7:
        return super.createWeightStyle(r3, r4, r5, r6);
    L4:
        r7 = null;
        goto L5
    }

    protected Method obtainAbortCreationMethod(Class<?> r3) throws NoSuchMethodException {
        return r3.getMethod(ABORT_CREATION_METHOD, null);
    }

    protected Method obtainAddFontFromAssetManagerMethod(Class<?> r9) throws NoSuchMethodException {
        Class r3 = Boolean.TYPE;
        Class r4 = Integer.TYPE;
        return r9.getMethod(ADD_FONT_FROM_ASSET_MANAGER_METHOD, new Class[]{AssetManager.class, String.class, r4, r3, r4, r4, r4, FontVariationAxis[].class});
    }

    protected Method obtainAddFontFromBufferMethod(Class<?> r4) throws NoSuchMethodException {
        Class r3 = Integer.TYPE;
        return r4.getMethod(ADD_FONT_FROM_BUFFER_METHOD, new Class[]{ByteBuffer.class, r3, FontVariationAxis[].class, r3, r3});
    }

    protected Method obtainCreateFromFamiliesWithDefaultMethod(Class<?> r4) throws NoSuchMethodException {
        Class<?> r5 = Array.newInstance(r4, 1).getClass();
        Class r3 = Integer.TYPE;
        Method r6 = Typeface.class.getDeclaredMethod(CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD, new Class[]{r5, r3, r3});
        r6.setAccessible(true);
        return r6;
    }

    protected Class<?> obtainFontFamily() throws ClassNotFoundException {
        return Class.forName(FONT_FAMILY_CLASS);
    }

    protected Constructor<?> obtainFontFamilyCtor(Class<?> r3) throws NoSuchMethodException {
        return r3.getConstructor(null);
    }

    protected Method obtainFreezeMethod(Class<?> r3) throws NoSuchMethodException {
        return r3.getMethod(FREEZE_METHOD, null);
    }
}
