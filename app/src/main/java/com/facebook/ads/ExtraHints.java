package com.facebook.ads;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;
import com.google.ads.mediation.inmobi.InMobiNetworkKeys;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
@Deprecated
public class ExtraHints {
    private static final String HINTS_JSON_KEY = "hints";
    private static final String KEYWORD_SEPARATOR = ";";
    private final String mHintsSerialized;

    @Nullable
    private final String mMediationData;

    /* JADX INFO: renamed from: com.facebook.ads.ExtraHints$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @Keep
    @Deprecated
    public static class Builder {
        private HashMap<HintType, String> mHints;

        @Nullable
        private String mMediationData;

        public Builder() {
            this.mHints = new HashMap();
        }

        public ExtraHints build() {
            return new ExtraHints(this.mHints, this.mMediationData, null);
        }

        public Builder contentUrl(@Nullable String r3) {
            if (r3 != null) goto L4;
            return this;
        L4:
            this.mHints.put(HintType.CONTENT_URL, r3);
            return this;
        }

        public Builder extraData(@Nullable String r3) {
            if (r3 != null) goto L4;
            return this;
        L4:
            this.mHints.put(HintType.EXTRA_DATA, r3);
            return this;
        }

        @Deprecated
        public Builder keywords(List<Keyword> r3) {
            return this;
        }

        public Builder mediationData(@Nullable String r3) {
            if (TextUtils.isEmpty(r3) == false) goto L5;
            return this;
        L5:
            this.mMediationData = r3;
            return this;
        }
    }

    public static final enum HintType extends Enum<HintType> {
        private static final /* synthetic */ HintType[] $VALUES = null;
        public static final HintType CONTENT_URL = null;
        public static final HintType EXTRA_DATA = null;

        @Deprecated
        public static final HintType KEYWORDS = null;
        private String mKey;

        private static /* synthetic */ HintType[] $values() {
            return new HintType[]{KEYWORDS, CONTENT_URL, EXTRA_DATA};
        }

        static {
            KEYWORDS = new HintType("KEYWORDS", 0, "keywords");
            CONTENT_URL = new HintType("CONTENT_URL", 1, "content_url");
            EXTRA_DATA = new HintType("EXTRA_DATA", 2, "extra_data");
            $VALUES = $values();
        }

        private HintType(String r3, int r4, String r5) {
            super(r3, r4);
            this.mKey = r5;
        }

        static /* synthetic */ String access$000(HintType r3) {
            return r3.mKey;
        }

        public static HintType valueOf(String r3) {
            return (HintType) Enum.valueOf(HintType.class, r3);
        }

        public static HintType[] values() {
            return (HintType[]) $VALUES.clone();
        }
    }

    @Keep
    @Deprecated
    public static final enum Keyword extends Enum<Keyword> {
        private static final /* synthetic */ Keyword[] $VALUES = null;
        public static final Keyword ACCESSORIES = null;
        public static final Keyword ART_HISTORY = null;
        public static final Keyword AUTOMOTIVE = null;
        public static final Keyword BEAUTY = null;
        public static final Keyword BIOLOGY = null;
        public static final Keyword BOARD_GAMES = null;
        public static final Keyword BUSINESS_SOFTWARE = null;
        public static final Keyword BUYING_SELLING_HOMES = null;
        public static final Keyword CATS = null;
        public static final Keyword CELEBRITIES = null;
        public static final Keyword CLOTHING = null;
        public static final Keyword COMIC_BOOKS = null;
        public static final Keyword DESKTOP_VIDEO = null;
        public static final Keyword DOGS = null;
        public static final Keyword EDUCATION = null;
        public static final Keyword EMAIL = null;
        public static final Keyword ENTERTAINMENT = null;
        public static final Keyword FAMILY_PARENTING = null;
        public static final Keyword FASHION = null;
        public static final Keyword FINE_ART = null;
        public static final Keyword FOOD_DRINK = null;
        public static final Keyword FRENCH_CUISINE = null;
        public static final Keyword GOVERNMENT = null;
        public static final Keyword HEALTH_FITNESS = null;
        public static final Keyword HOBBIES = null;
        public static final Keyword HOME_GARDEN = null;
        public static final Keyword HUMOR = null;
        public static final Keyword INTERNET_TECHNOLOGY = null;
        public static final Keyword LARGE_ANIMALS = null;
        public static final Keyword LAW = null;
        public static final Keyword LEGAL_ISSUES = null;
        public static final Keyword LITERATURE = null;
        public static final Keyword MARKETING = null;
        public static final Keyword MOVIES = null;
        public static final Keyword MUSIC = null;
        public static final Keyword NEWS = null;
        public static final Keyword PERSONAL_FINANCE = null;
        public static final Keyword PETS = null;
        public static final Keyword PHOTOGRAPHY = null;
        public static final Keyword POLITICS = null;
        public static final Keyword REAL_ESTATE = null;
        public static final Keyword ROLEPLAYING_GAMES = null;
        public static final Keyword SCIENCE = null;
        public static final Keyword SHOPPING = null;
        public static final Keyword SOCIETY = null;
        public static final Keyword SPORTS = null;
        public static final Keyword TECHNOLOGY = null;
        public static final Keyword TELEVISION = null;
        public static final Keyword TRAVEL = null;
        public static final Keyword VIDEO_COMPUTER_GAMES = null;

        private static /* synthetic */ Keyword[] $values() {
            return new Keyword[]{ACCESSORIES, ART_HISTORY, AUTOMOTIVE, BEAUTY, BIOLOGY, BOARD_GAMES, BUSINESS_SOFTWARE, BUYING_SELLING_HOMES, CATS, CELEBRITIES, CLOTHING, COMIC_BOOKS, DESKTOP_VIDEO, DOGS, EDUCATION, EMAIL, ENTERTAINMENT, FAMILY_PARENTING, FASHION, FINE_ART, FOOD_DRINK, FRENCH_CUISINE, GOVERNMENT, HEALTH_FITNESS, HOBBIES, HOME_GARDEN, HUMOR, INTERNET_TECHNOLOGY, LARGE_ANIMALS, LAW, LEGAL_ISSUES, LITERATURE, MARKETING, MOVIES, MUSIC, NEWS, PERSONAL_FINANCE, PETS, PHOTOGRAPHY, POLITICS, REAL_ESTATE, ROLEPLAYING_GAMES, SCIENCE, SHOPPING, SOCIETY, SPORTS, TECHNOLOGY, TELEVISION, TRAVEL, VIDEO_COMPUTER_GAMES};
        }

        static {
            ACCESSORIES = new Keyword("ACCESSORIES", 0);
            ART_HISTORY = new Keyword("ART_HISTORY", 1);
            AUTOMOTIVE = new Keyword("AUTOMOTIVE", 2);
            BEAUTY = new Keyword("BEAUTY", 3);
            BIOLOGY = new Keyword("BIOLOGY", 4);
            BOARD_GAMES = new Keyword("BOARD_GAMES", 5);
            BUSINESS_SOFTWARE = new Keyword("BUSINESS_SOFTWARE", 6);
            BUYING_SELLING_HOMES = new Keyword("BUYING_SELLING_HOMES", 7);
            CATS = new Keyword("CATS", 8);
            CELEBRITIES = new Keyword("CELEBRITIES", 9);
            CLOTHING = new Keyword("CLOTHING", 10);
            COMIC_BOOKS = new Keyword("COMIC_BOOKS", 11);
            DESKTOP_VIDEO = new Keyword("DESKTOP_VIDEO", 12);
            DOGS = new Keyword("DOGS", 13);
            EDUCATION = new Keyword(InMobiNetworkKeys.EDUCATION, 14);
            EMAIL = new Keyword("EMAIL", 15);
            ENTERTAINMENT = new Keyword("ENTERTAINMENT", 16);
            FAMILY_PARENTING = new Keyword("FAMILY_PARENTING", 17);
            FASHION = new Keyword("FASHION", 18);
            FINE_ART = new Keyword("FINE_ART", 19);
            FOOD_DRINK = new Keyword("FOOD_DRINK", 20);
            FRENCH_CUISINE = new Keyword("FRENCH_CUISINE", 21);
            GOVERNMENT = new Keyword("GOVERNMENT", 22);
            HEALTH_FITNESS = new Keyword("HEALTH_FITNESS", 23);
            HOBBIES = new Keyword("HOBBIES", 24);
            HOME_GARDEN = new Keyword("HOME_GARDEN", 25);
            HUMOR = new Keyword("HUMOR", 26);
            INTERNET_TECHNOLOGY = new Keyword("INTERNET_TECHNOLOGY", 27);
            LARGE_ANIMALS = new Keyword("LARGE_ANIMALS", 28);
            LAW = new Keyword("LAW", 29);
            LEGAL_ISSUES = new Keyword("LEGAL_ISSUES", 30);
            LITERATURE = new Keyword("LITERATURE", 31);
            MARKETING = new Keyword("MARKETING", 32);
            MOVIES = new Keyword("MOVIES", 33);
            MUSIC = new Keyword(SmartPlaylistEntity.FIXED_TYPE_MUSIC, 34);
            NEWS = new Keyword("NEWS", 35);
            PERSONAL_FINANCE = new Keyword("PERSONAL_FINANCE", 36);
            PETS = new Keyword("PETS", 37);
            PHOTOGRAPHY = new Keyword("PHOTOGRAPHY", 38);
            POLITICS = new Keyword("POLITICS", 39);
            REAL_ESTATE = new Keyword("REAL_ESTATE", 40);
            ROLEPLAYING_GAMES = new Keyword("ROLEPLAYING_GAMES", 41);
            SCIENCE = new Keyword("SCIENCE", 42);
            SHOPPING = new Keyword("SHOPPING", 43);
            SOCIETY = new Keyword("SOCIETY", 44);
            SPORTS = new Keyword("SPORTS", 45);
            TECHNOLOGY = new Keyword("TECHNOLOGY", 46);
            TELEVISION = new Keyword("TELEVISION", 47);
            TRAVEL = new Keyword("TRAVEL", 48);
            VIDEO_COMPUTER_GAMES = new Keyword("VIDEO_COMPUTER_GAMES", 49);
            $VALUES = $values();
        }

        private Keyword(String r3, int r4) {
            super(r3, r4);
        }

        public static Keyword valueOf(String r3) {
            return (Keyword) Enum.valueOf(Keyword.class, r3);
        }

        public static Keyword[] values() {
            return (Keyword[]) $VALUES.clone();
        }
    }

    /* synthetic */ ExtraHints(HashMap r3, String r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    private static String join(List<String> r3) {
        StringBuilder r4 = new StringBuilder();
        Iterator<String> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        r4.append(r5.next());
        r4.append(KEYWORD_SEPARATOR);
        goto L4
    L7:
        return r4.toString();
    }

    public String getHints() {
        return this.mHintsSerialized;
    }

    @Nullable
    public String getMediationData() {
        return this.mMediationData;
    }

    private ExtraHints(HashMap<HintType, String> r4, @Nullable String r5) {
        this.mMediationData = r5;
        JSONObject r6 = new JSONObject();
        JSONObject r3 = new JSONObject();
        Iterator<Map.Entry<HintType, String>> r7 = r4.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L15;
        Map.Entry<HintType, String> r8 = r7.next();
        r3.put(HintType.access$000(r8.getKey()), r8.getValue());     // Catch: JSONException -> L11
        goto L4
    L15:
        r6.put(HINTS_JSON_KEY, r3);     // Catch: JSONException -> L12
    L9:
        this.mHintsSerialized = r6.toString();
    }
}
