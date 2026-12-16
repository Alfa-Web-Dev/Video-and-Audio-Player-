package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.annotation.ArrayRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.R;
import androidx.core.provider.FontRequest;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class FontResourcesParserCompat {
    private static final int DEFAULT_TIMEOUT_MILLIS = 500;
    public static final int FETCH_STRATEGY_ASYNC = 1;
    public static final int FETCH_STRATEGY_BLOCKING = 0;
    public static final int INFINITE_TIMEOUT_VALUE = -1;
    private static final int ITALIC = 1;
    private static final int NORMAL_WEIGHT = 400;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static int getType(TypedArray r3, int r4) {
            return r3.getType(r4);
        }
    }

    public interface FamilyResourceEntry {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FetchStrategy {
    }

    public static final class FontFamilyFilesResourceEntry implements FamilyResourceEntry {

        @NonNull
        private final FontFileResourceEntry[] mEntries;

        public FontFamilyFilesResourceEntry(@NonNull FontFileResourceEntry[] r3) {
            this.mEntries = r3;
        }

        @NonNull
        public FontFileResourceEntry[] getEntries() {
            return this.mEntries;
        }
    }

    public static final class FontFileResourceEntry {

        @NonNull
        private final String mFileName;
        private final boolean mItalic;
        private final int mResourceId;
        private final int mTtcIndex;
        private final String mVariationSettings;
        private final int mWeight;

        public FontFileResourceEntry(@NonNull String r3, int r4, boolean r5, @Nullable String r6, int r7, int r8) {
            this.mFileName = r3;
            this.mWeight = r4;
            this.mItalic = r5;
            this.mVariationSettings = r6;
            this.mTtcIndex = r7;
            this.mResourceId = r8;
        }

        @NonNull
        public String getFileName() {
            return this.mFileName;
        }

        public int getResourceId() {
            return this.mResourceId;
        }

        public int getTtcIndex() {
            return this.mTtcIndex;
        }

        @Nullable
        public String getVariationSettings() {
            return this.mVariationSettings;
        }

        public int getWeight() {
            return this.mWeight;
        }

        public boolean isItalic() {
            return this.mItalic;
        }
    }

    public static final class ProviderResourceEntry implements FamilyResourceEntry {

        @Nullable
        private final FontRequest mFallbackRequest;

        @NonNull
        private final FontRequest mRequest;
        private final int mStrategy;

        @Nullable
        private final String mSystemFontFamilyName;
        private final int mTimeoutMs;

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public ProviderResourceEntry(@NonNull FontRequest r3, @Nullable FontRequest r4, int r5, int r6, @Nullable String r7) {
            this.mRequest = r3;
            this.mFallbackRequest = r4;
            this.mStrategy = r5;
            this.mTimeoutMs = r6;
            this.mSystemFontFamilyName = r7;
        }

        @Nullable
        public FontRequest getFallbackRequest() {
            return this.mFallbackRequest;
        }

        public int getFetchStrategy() {
            return this.mStrategy;
        }

        @NonNull
        public FontRequest getRequest() {
            return this.mRequest;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public String getSystemFontFamilyName() {
            return this.mSystemFontFamilyName;
        }

        public int getTimeout() {
            return this.mTimeoutMs;
        }

        public ProviderResourceEntry(@NonNull FontRequest r7, int r8, int r9) {
            this(r7, null, r8, r9, null);
        }
    }

    private FontResourcesParserCompat() {
    }

    private static int getType(TypedArray r3, int r4) {
        return Api21Impl.getType(r3, r4);
    }

    @Nullable
    public static FamilyResourceEntry parse(@NonNull XmlPullParser r3, @NonNull Resources r4) throws XmlPullParserException, IOException {
    L2:
        int r5 = r3.next();
        if (r5 == 2) goto L7;
        if (r5 != 1) goto L2;
    L7:
        if (r5 != 2) goto L11;
        return readFamilies(r3, r4);
    L11:
        throw new XmlPullParserException("No start tag found");
    }

    @NonNull
    public static List<List<byte[]>> readCerts(@NonNull Resources r5, @ArrayRes int r6) {
        if (r6 == 0) goto L4;
        TypedArray r3 = r5.obtainTypedArray(r6);
    L11:
        th = move-exception;
        r3.recycle();
        throw th;
    L7:
        if (r3.length() != 0) goto L13;
        List<List<byte[]>> r7 = Collections.EMPTY_LIST;     // Catch: Throwable -> L11
        r3.recycle();
        return r7;
    L13:
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L11
        if (getType(r3, 0) != 1) goto L22;
        int r8 = 0;
    L17:
        if (r8 >= r3.length()) goto L23;
        int r9 = r3.getResourceId(r8, 0);     // Catch: Throwable -> L11
        if (r9 == 0) goto L21;
        r4.add(toByteArrayList(r5.getStringArray(r9)));     // Catch: Throwable -> L11
    L21:
        r8 = r8 + 1;     // Catch: Throwable -> L11
    L23:
        r3.recycle();
        return r4;
    L22:
        r4.add(toByteArrayList(r5.getStringArray(r6)));     // Catch: Throwable -> L11
        goto L23
    L4:
        return Collections.EMPTY_LIST;
    }

    @Nullable
    private static FamilyResourceEntry readFamilies(XmlPullParser r3, Resources r4) throws XmlPullParserException, IOException {
        r3.require(2, null, "font-family");
        if (r3.getName().equals("font-family") == true) goto L5;
        skip(r3);
        return null;
    L5:
        return readFamily(r3, r4);
    }

    @Nullable
    private static FamilyResourceEntry readFamily(XmlPullParser r16, Resources r17) throws XmlPullParserException, IOException {
        TypedArray r3 = r17.obtainAttributes(Xml.asAttributeSet(r16), R.styleable.FontFamily);
        String r4 = r3.getString(R.styleable.FontFamily_fontProviderAuthority);
        String r5 = r3.getString(R.styleable.FontFamily_fontProviderPackage);
        String r6 = r3.getString(R.styleable.FontFamily_fontProviderQuery);
        String r7 = r3.getString(R.styleable.FontFamily_fontProviderFallbackQuery);
        int r8 = r3.getResourceId(R.styleable.FontFamily_fontProviderCerts, 0);
        int r13 = r3.getInteger(R.styleable.FontFamily_fontProviderFetchStrategy, 1);
        int r14 = r3.getInteger(R.styleable.FontFamily_fontProviderFetchTimeout, 500);
        String r15 = r3.getString(R.styleable.FontFamily_fontProviderSystemFontFamily);
        r3.recycle();
        FontRequest r9 = null;
        if (r4 == null) goto L14;
        if (r5 == null) goto L14;
        if (r6 == null) goto L14;
    L7:
        if (r16.next() == 3) goto L9;
        skip(r16);
        goto L7
    L9:
        List<List<byte[]>> r10 = readCerts(r17, r8);
        if (r7 == null) goto L12;
        r9 = new FontRequest(r4, r5, r7, r10);
    L12:
        FontRequest r11 = new FontRequest(r4, r5, r6, r10);
        return new ProviderResourceEntry(r11, r9, r13, r14, r15);
    L14:
        ArrayList r12 = new ArrayList();
    L16:
        if (r16.next() == 3) goto L25;
        if (r16.getEventType() != 2) goto L16;
        if (r16.getName().equals("font") == true) goto L22;
        skip(r16);
        goto L16
    L22:
        r12.add(readFont(r16, r17));
        goto L16
    L25:
        if (r12.isEmpty() == false) goto L28;
        return null;
    L28:
        return new FontFamilyFilesResourceEntry((FontFileResourceEntry[]) r12.toArray(new FontFileResourceEntry[0]));
    }

    private static FontFileResourceEntry readFont(XmlPullParser r9, Resources r10) throws XmlPullParserException, IOException {
        TypedArray r11 = r10.obtainAttributes(Xml.asAttributeSet(r9), R.styleable.FontFamilyFont);
        if (r11.hasValue(R.styleable.FontFamilyFont_fontWeight) == false) goto L5;
        int r3 = R.styleable.FontFamilyFont_fontWeight;
    L6:
        int r4 = r11.getInt(r3, 400);
        if (r11.hasValue(R.styleable.FontFamilyFont_fontStyle) == false) goto L9;
        int r5 = R.styleable.FontFamilyFont_fontStyle;
    L11:
        if (1 != r11.getInt(r5, 0)) goto L13;
        boolean r6 = true;
    L15:
        if (r11.hasValue(R.styleable.FontFamilyFont_ttcIndex) == false) goto L17;
        int r7 = R.styleable.FontFamilyFont_ttcIndex;
    L19:
        if (r11.hasValue(R.styleable.FontFamilyFont_fontVariationSettings) == false) goto L21;
        int r8 = R.styleable.FontFamilyFont_fontVariationSettings;
    L22:
        String r12 = r11.getString(r8);
        int r13 = r11.getInt(r7, 0);
        if (r11.hasValue(R.styleable.FontFamilyFont_font) == false) goto L25;
        int r14 = R.styleable.FontFamilyFont_font;
    L26:
        int r15 = r11.getResourceId(r14, 0);
        String r16 = r11.getString(r14);
        r11.recycle();
    L28:
        if (r9.next() == 3) goto L31;
        skip(r9);
        goto L28
    L31:
        return new FontFileResourceEntry(r16, r4, r6, r12, r13, r15);
    L25:
        r14 = R.styleable.FontFamilyFont_android_font;
        goto L26
    L21:
        r8 = R.styleable.FontFamilyFont_android_fontVariationSettings;
        goto L22
    L17:
        r7 = R.styleable.FontFamilyFont_android_ttcIndex;
        goto L19
    L13:
        r6 = false;
        goto L15
    L9:
        r5 = R.styleable.FontFamilyFont_android_fontStyle;
        goto L11
    L5:
        r3 = R.styleable.FontFamilyFont_android_fontWeight;
        goto L6
    }

    private static void skip(XmlPullParser r3) throws XmlPullParserException, IOException {
        int r4 = 1;
    L3:
        if (r4 <= 0) goto L11;
        int r5 = r3.next();
        if (r5 != 2) goto L7;
        r4 = r4 + 1;
        goto L3
    L7:
        if (r5 != 3) goto L3;
        r4 = r4 - 1;
        goto L3
    }

    private static List<byte[]> toByteArrayList(String[] r5) {
        ArrayList r3 = new ArrayList();
        int r4 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3.add(Base64.decode(r5[r6], 0));
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }
}
