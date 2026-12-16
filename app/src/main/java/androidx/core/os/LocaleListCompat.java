package androidx.core.os;

import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.Size;
import androidx.core.text.ICUCompat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class LocaleListCompat {
    private static final LocaleListCompat sEmptyLocaleList = null;
    private final LocaleListInterface mImpl;

    @RequiresApi(21)
    static class Api21Impl {
        private static final Locale[] PSEUDO_LOCALE = null;

        static {
            PSEUDO_LOCALE = new Locale[]{new Locale("en", "XA"), new Locale("ar", "XB")};
        }

        private Api21Impl() {
        }

        static Locale forLanguageTag(String r3) {
            return Locale.forLanguageTag(r3);
        }

        private static boolean isPseudoLocale(Locale r5) {
            Locale[] r3 = PSEUDO_LOCALE;
            int r4 = r3.length;
            int r6 = 0;
        L3:
            if (r6 >= r4) goto L9;
            if (r3[r6].equals(r5) == true) goto L6;
            r6 = r6 + 1;
            goto L3
        L6:
            return true;
        L9:
            return false;
        }

        static boolean matchesLanguageAndScript(@NonNull Locale r4, @NonNull Locale r5) {
            if (r4.equals(r5) == false) goto L6;
            return true;
        L6:
            if (r4.getLanguage().equals(r5.getLanguage()) == true) goto L9;
            return false;
        L9:
            if (isPseudoLocale(r4) == false) goto L11;
        L24:
            return false;
        L11:
            if (isPseudoLocale(r5) == true) goto L24;
            String r3 = ICUCompat.maximizeAndGetScript(r4);
            if (r3.isEmpty() == false) goto L23;
            String r6 = r4.getCountry();
            if (r6.isEmpty() == false) goto L18;
        L21:
            return true;
        L18:
            if (r6.equals(r5.getCountry()) == true) goto L21;
            return false;
        L23:
            return r3.equals(ICUCompat.maximizeAndGetScript(r5));
        }
    }

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static LocaleList createLocaleList(Locale... r3) {
            return new LocaleList(r3);
        }

        static LocaleList getAdjustedDefault() {
            return LocaleList.getAdjustedDefault();
        }

        static LocaleList getDefault() {
            return LocaleList.getDefault();
        }
    }

    static {
        sEmptyLocaleList = create(new Locale[0]);
    }

    private LocaleListCompat(LocaleListInterface r3) {
        this.mImpl = r3;
    }

    @NonNull
    public static LocaleListCompat create(@NonNull Locale... r3) {
        return wrap(Api24Impl.createLocaleList(r3));
    }

    static Locale forLanguageTagCompat(String r6) {
        if (r6.contains("-") == false) goto L17;
        String[] r3 = r6.split("-", -1);
        if (r3.length <= 2) goto L9;
        return new Locale(r3[0], r3[1], r3[2]);
    L9:
        if (r3.length <= 1) goto L13;
        return new Locale(r3[0], r3[1]);
    L13:
        if (r3.length != 1) goto L31;
        return new Locale(r3[0]);
    L31:
        throw new IllegalArgumentException("Can not parse language tag: [" + r6 + "]");
    L17:
        if (r6.contains("_") == false) goto L33;
        String[] r4 = r6.split("_", -1);
        if (r4.length <= 2) goto L23;
        return new Locale(r4[0], r4[1], r4[2]);
    L23:
        if (r4.length <= 1) goto L27;
        return new Locale(r4[0], r4[1]);
    L27:
        if (r4.length != 1) goto L31;
        return new Locale(r4[0]);
    L33:
        return new Locale(r6);
    }

    @NonNull
    public static LocaleListCompat forLanguageTags(@Nullable String r4) {
        if (r4 == null) goto L12;
        if (r4.isEmpty() == true) goto L12;
        String[] r5 = r4.split(",", -1);
        int r3 = r5.length;
        Locale[] r6 = new Locale[r3];
        int r7 = 0;
    L7:
        if (r7 >= r3) goto L10;
        r6[r7] = Api21Impl.forLanguageTag(r5[r7]);
        r7 = r7 + 1;
        goto L7
    L10:
        return create(r6);
    L12:
        return getEmptyLocaleList();
    }

    @NonNull
    @Size(min = 1)
    public static LocaleListCompat getAdjustedDefault() {
        return wrap(Api24Impl.getAdjustedDefault());
    }

    @NonNull
    @Size(min = 1)
    public static LocaleListCompat getDefault() {
        return wrap(Api24Impl.getDefault());
    }

    @NonNull
    public static LocaleListCompat getEmptyLocaleList() {
        return sEmptyLocaleList;
    }

    @RequiresApi(21)
    public static boolean matchesLanguageAndScript(@NonNull Locale r3, @NonNull Locale r4) {
        if (Build.VERSION.SDK_INT < 33) goto L7;
        return a.a(r3, r4);
    L7:
        return Api21Impl.matchesLanguageAndScript(r3, r4);
    }

    @RequiresApi(24)
    @Deprecated
    public static LocaleListCompat wrap(Object r3) {
        return wrap((LocaleList) r3);
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof LocaleListCompat) == true) goto L5;
        return false;
    L5:
        if (this.mImpl.equals(((LocaleListCompat) r3).mImpl) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Nullable
    public Locale get(int r3) {
        return this.mImpl.get(r3);
    }

    @Nullable
    public Locale getFirstMatch(@NonNull String[] r3) {
        return this.mImpl.getFirstMatch(r3);
    }

    public int hashCode() {
        return this.mImpl.hashCode();
    }

    @IntRange(from = -1)
    public int indexOf(@Nullable Locale r3) {
        return this.mImpl.indexOf(r3);
    }

    public boolean isEmpty() {
        return this.mImpl.isEmpty();
    }

    @IntRange(from = 0)
    public int size() {
        return this.mImpl.size();
    }

    @NonNull
    public String toLanguageTags() {
        return this.mImpl.toLanguageTags();
    }

    @NonNull
    public String toString() {
        return this.mImpl.toString();
    }

    @Nullable
    public Object unwrap() {
        return this.mImpl.getLocaleList();
    }

    @NonNull
    @RequiresApi(24)
    public static LocaleListCompat wrap(@NonNull LocaleList r3) {
        return new LocaleListCompat(new LocaleListPlatformWrapper(r3));
    }
}
