package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.browser.customtabs.g;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.graphics.TypefaceCompatUtil;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class FontsContractCompat {

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static final String PARCEL_FONT_RESULTS = "font_results";

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    static final int RESULT_CODE_PROVIDER_NOT_FOUND = -1;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    static final int RESULT_CODE_WRONG_CERTIFICATES = -2;

    public static final class Columns implements BaseColumns {
        public static final String FILE_ID = "file_id";
        public static final String ITALIC = "font_italic";
        public static final String RESULT_CODE = "result_code";
        public static final int RESULT_CODE_FONT_NOT_FOUND = 1;
        public static final int RESULT_CODE_FONT_UNAVAILABLE = 2;
        public static final int RESULT_CODE_MALFORMED_QUERY = 3;
        public static final int RESULT_CODE_OK = 0;
        public static final String TTC_INDEX = "font_ttc_index";
        public static final String VARIATION_SETTINGS = "font_variation_settings";
        public static final String WEIGHT = "font_weight";

        public Columns() {
        }
    }

    public static class FontFamilyResult {
        public static final int STATUS_OK = 0;
        public static final int STATUS_UNEXPECTED_DATA_PROVIDED = 2;
        public static final int STATUS_WRONG_CERTIFICATES = 1;
        private final List<FontInfo[]> mFonts;
        private final int mStatusCode;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public FontFamilyResult(int r3, @Nullable FontInfo[] r4) {
            this.mStatusCode = r3;
            this.mFonts = Collections.singletonList(r4);
        }

        static FontFamilyResult create(int r3, @Nullable FontInfo[] r4) {
            return new FontFamilyResult(r3, r4);
        }

        public FontInfo[] getFonts() {
            return this.mFonts.get(0);
        }

        @NonNull
        public List<FontInfo[]> getFontsWithFallbacks() {
            return this.mFonts;
        }

        public int getStatusCode() {
            return this.mStatusCode;
        }

        boolean hasFallback() {
            if (this.mFonts.size() <= 1) goto L5;
            return true;
        L5:
            return false;
        }

        static FontFamilyResult create(int r3, @Nullable List<FontInfo[]> r4) {
            return new FontFamilyResult(r3, r4);
        }

        FontFamilyResult(int r3, @NonNull List<FontInfo[]> r4) {
            this.mStatusCode = r3;
            this.mFonts = r4;
        }
    }

    public static class FontInfo {
        private final boolean mItalic;
        private final int mResultCode;
        private final int mTtcIndex;
        private final Uri mUri;
        private final int mWeight;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public FontInfo(@NonNull Uri r3, @IntRange(from = 0) int r4, @IntRange(from = 1, to = 1000) int r5, boolean r6, int r7) {
            this.mUri = (Uri) Preconditions.checkNotNull(r3);
            this.mTtcIndex = r4;
            this.mWeight = r5;
            this.mItalic = r6;
            this.mResultCode = r7;
        }

        static FontInfo create(@NonNull Uri r6, @IntRange(from = 0) int r7, @IntRange(from = 1, to = 1000) int r8, boolean r9, int r10) {
            return new FontInfo(r6, r7, r8, r9, r10);
        }

        public int getResultCode() {
            return this.mResultCode;
        }

        @IntRange(from = 0)
        public int getTtcIndex() {
            return this.mTtcIndex;
        }

        @NonNull
        public Uri getUri() {
            return this.mUri;
        }

        @IntRange(from = 1, to = 1000)
        public int getWeight() {
            return this.mWeight;
        }

        public boolean isItalic() {
            return this.mItalic;
        }
    }

    public static class FontRequestCallback {
        public static final int FAIL_REASON_FONT_LOAD_ERROR = -3;
        public static final int FAIL_REASON_FONT_NOT_FOUND = 1;
        public static final int FAIL_REASON_FONT_UNAVAILABLE = 2;
        public static final int FAIL_REASON_MALFORMED_QUERY = 3;
        public static final int FAIL_REASON_PROVIDER_NOT_FOUND = -1;
        public static final int FAIL_REASON_SECURITY_VIOLATION = -4;
        public static final int FAIL_REASON_WRONG_CERTIFICATES = -2;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public static final int RESULT_OK = 0;
        static final int RESULT_SUCCESS = 0;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public @interface FontRequestFailReason {
        }

        public FontRequestCallback() {
        }

        public void onTypefaceRequestFailed(int r3) {
        }

        public void onTypefaceRetrieved(Typeface r3) {
        }
    }

    private FontsContractCompat() {
    }

    @Nullable
    public static Typeface buildTypeface(@NonNull Context r3, @Nullable CancellationSignal r4, @NonNull FontInfo[] r5) {
        return TypefaceCompat.createFromFontInfo(r3, r4, r5, 0);
    }

    @NonNull
    public static FontFamilyResult fetchFonts(@NonNull Context r3, @Nullable CancellationSignal r4, @NonNull FontRequest r5) throws PackageManager.NameNotFoundException {
        return FontProvider.getFontFamilyResult(r3, g.a(r5), r4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Typeface getFontSync(Context r3, FontRequest r4, @Nullable ResourcesCompat.FontCallback r5, @Nullable Handler r6, boolean r7, int r8, int r9) {
        TypefaceCompat.ResourcesCallbackAdapter r10 = new TypefaceCompat.ResourcesCallbackAdapter(r5);
        Handler r11 = ResourcesCompat.FontCallback.getHandler(r6);
        return requestFont(r3, g.a(r4), r9, r7, r8, r11, r10);
    }

    @VisibleForTesting
    @Deprecated
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static ProviderInfo getProvider(@NonNull PackageManager r3, @NonNull FontRequest r4, @Nullable Resources r5) throws PackageManager.NameNotFoundException {
        return FontProvider.getProvider(r3, r4, r5);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Map<Uri, ByteBuffer> prepareFontData(Context r3, FontInfo[] r4, CancellationSignal r5) {
        return TypefaceCompatUtil.readFontInfoIntoByteBuffer(r3, r4, r5);
    }

    @Deprecated
    public static void requestFont(@NonNull Context r3, @NonNull FontRequest r4, @NonNull FontRequestCallback r5, @NonNull Handler r6) {
        CallbackWrapper r7 = new CallbackWrapper(r5);
        Executor r8 = RequestExecutor.createHandlerExecutor(r6);
        FontRequestWorker.requestFontAsync(r3.getApplicationContext(), g.a(r4), 0, r8, r7);
    }

    public static void requestFontWithFallbackChain(@NonNull Context r3, @NonNull List<FontRequest> r4, int r5, @Nullable Executor r6, @NonNull Executor r7, @NonNull FontRequestCallback r8) {
        CallbackWrapper r9 = new CallbackWrapper(r8, r7);
        FontRequestWorker.requestFontAsync(r3.getApplicationContext(), r4, r5, r6, r9);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static void resetCache() {
        FontRequestWorker.resetTypefaceCache();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public static void resetTypefaceCache() {
        FontRequestWorker.resetTypefaceCache();
    }

    public static void requestFont(@NonNull Context r3, @NonNull FontRequest r4, int r5, @Nullable Executor r6, @NonNull Executor r7, @NonNull FontRequestCallback r8) {
        CallbackWrapper r9 = new CallbackWrapper(r8, r7);
        FontRequestWorker.requestFontAsync(r3.getApplicationContext(), g.a(r4), r5, r6, r9);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Typeface requestFont(@NonNull Context r3, @NonNull List<FontRequest> r4, int r5, boolean r6, @IntRange(from = 0) int r7, @NonNull Handler r8, @NonNull FontRequestCallback r9) {
        CallbackWrapper r10 = new CallbackWrapper(r9, RequestExecutor.createHandlerExecutor(r8));
        if (r6 == false) goto L11;
        if (r4.size() > 1) goto L9;
        return FontRequestWorker.requestFontSync(r3, r4.get(0), r10, r5, r7);
    L9:
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    L11:
        return FontRequestWorker.requestFontAsync(r3, r4, r5, null, r10);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface requestFont(@NonNull Context r3, @NonNull FontRequest r4, int r5, boolean r6, @IntRange(from = 0) int r7, @NonNull Handler r8, @NonNull FontRequestCallback r9) {
        return requestFont(r3, g.a(r4), r5, r6, r7, r8, r9);
    }
}
