package android.support.v4.media;

import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = null;
    public static final int RATING_3_STARS = 3;
    public static final int RATING_4_STARS = 4;
    public static final int RATING_5_STARS = 5;
    public static final int RATING_HEART = 1;
    public static final int RATING_NONE = 0;
    private static final float RATING_NOT_RATED = -1.0f;
    public static final int RATING_PERCENTAGE = 6;
    public static final int RATING_THUMB_UP_DOWN = 2;
    private static final String TAG = "Rating";
    private Object mRatingObj;
    private final int mRatingStyle;
    private final float mRatingValue;

    @RequiresApi(19)
    private static class Api19Impl {
        private Api19Impl() {
        }

        @DoNotInline
        static float getPercentRating(Rating r3) {
            return r3.getPercentRating();
        }

        @DoNotInline
        static int getRatingStyle(Rating r3) {
            return r3.getRatingStyle();
        }

        @DoNotInline
        static float getStarRating(Rating r3) {
            return r3.getStarRating();
        }

        @DoNotInline
        static boolean hasHeart(Rating r3) {
            return r3.hasHeart();
        }

        @DoNotInline
        static boolean isRated(Rating r3) {
            return r3.isRated();
        }

        @DoNotInline
        static boolean isThumbUp(Rating r3) {
            return r3.isThumbUp();
        }

        @DoNotInline
        static Rating newHeartRating(boolean r3) {
            return Rating.newHeartRating(r3);
        }

        @DoNotInline
        static Rating newPercentageRating(float r3) {
            return Rating.newPercentageRating(r3);
        }

        @DoNotInline
        static Rating newStarRating(int r3, float r4) {
            return Rating.newStarRating(r3, r4);
        }

        @DoNotInline
        static Rating newThumbRating(boolean r3) {
            return Rating.newThumbRating(r3);
        }

        @DoNotInline
        static Rating newUnratedRating(int r3) {
            return Rating.newUnratedRating(r3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface StarStyle {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface Style {
    }

    static {
        CREATOR = new AnonymousClass1();
    }

    RatingCompat(int r3, float r4) {
        this.mRatingStyle = r3;
        this.mRatingValue = r4;
    }

    public static RatingCompat fromRating(Object r4) {
        RatingCompat r3 = null;
        if (r4 == null) goto L14;
        Rating r5 = (Rating) r4;
        int r6 = Api19Impl.getRatingStyle(r5);
        if (Api19Impl.isRated(r5) == false) goto L12;
        switch(r6) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L9;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L7;
        };
    L7:
        return null;
    L8:
        r3 = newPercentageRating(Api19Impl.getPercentRating(r5));
    L13:
        r3.mRatingObj = r4;
        goto L14
    L9:
        r3 = newStarRating(r6, Api19Impl.getStarRating(r5));
        goto L13
    L10:
        r3 = newThumbRating(Api19Impl.isThumbUp(r5));
        goto L13
    L11:
        r3 = newHeartRating(Api19Impl.hasHeart(r5));
        goto L13
    L12:
        r3 = newUnratedRating(r6);
    L14:
        return r3;
    }

    public static RatingCompat newHeartRating(boolean r3) {
        if (r3 == false) goto L5;
        float r4 = 1.0f;
    L7:
        return new RatingCompat(1, r4);
    L5:
        r4 = 0.0f;
        goto L7
    }

    public static RatingCompat newPercentageRating(float r3) {
        if (r3 >= 0.0f) goto L5;
    L9:
        Log.e("Rating", "Invalid percentage-based rating value");
        return null;
    L5:
        if (r3 > 100.0f) goto L9;
        return new RatingCompat(6, r3);
    }

    public static RatingCompat newStarRating(int r4, float r5) {
        if (r4 != 3) goto L5;
        float r3 = 3.0f;
    L14:
        if (r5 >= 0.0f) goto L16;
    L20:
        Log.e("Rating", "Trying to set out of range star-based rating");
        return null;
    L16:
        if (r5 > r3) goto L20;
        return new RatingCompat(r4, r5);
    L5:
        if (r4 != 4) goto L7;
        r3 = 4.0f;
        goto L14
    L7:
        if (r4 == 5) goto L10;
        Log.e("Rating", "Invalid rating style (" + r4 + ") for a star rating");
        return null;
    L10:
        r3 = 5.0f;
        goto L14
    }

    public static RatingCompat newThumbRating(boolean r3) {
        if (r3 == false) goto L5;
        float r4 = 1.0f;
    L7:
        return new RatingCompat(2, r4);
    L5:
        r4 = 0.0f;
        goto L7
    }

    public static RatingCompat newUnratedRating(int r3) {
        switch(r3) {
            case 1: goto L6;
            case 2: goto L6;
            case 3: goto L6;
            case 4: goto L6;
            case 5: goto L6;
            case 6: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return new RatingCompat(r3, RATING_NOT_RATED);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.mRatingStyle;
    }

    public float getPercentRating() {
        if (this.mRatingStyle == 6) goto L5;
        return RATING_NOT_RATED;
    L5:
        if (isRated() == true) goto L8;
        return RATING_NOT_RATED;
    L8:
        return this.mRatingValue;
    }

    public Object getRating() {
        if (this.mRatingObj != null) goto L16;
        if (isRated() == false) goto L14;
        int r3 = this.mRatingStyle;
        switch(r3) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L11;
            case 5: goto L11;
            case 6: goto L10;
            default: goto L8;
        };
    L8:
        return null;
    L10:
        this.mRatingObj = Api19Impl.newPercentageRating(getPercentRating());
        goto L16
    L11:
        this.mRatingObj = Api19Impl.newStarRating(r3, getStarRating());
        goto L16
    L12:
        this.mRatingObj = Api19Impl.newThumbRating(isThumbUp());
        goto L16
    L13:
        this.mRatingObj = Api19Impl.newHeartRating(hasHeart());
        goto L16
    L14:
        this.mRatingObj = Api19Impl.newUnratedRating(this.mRatingStyle);
    L16:
        return this.mRatingObj;
    }

    public int getRatingStyle() {
        return this.mRatingStyle;
    }

    public float getStarRating() {
        int r3 = this.mRatingStyle;
        if (r3 == 3) goto L10;
        if (r3 == 4) goto L10;
        if (r3 == 5) goto L10;
        return RATING_NOT_RATED;
    L10:
        if (isRated() == true) goto L12;
        return RATING_NOT_RATED;
    L12:
        return this.mRatingValue;
    }

    public boolean hasHeart() {
        if (this.mRatingStyle == 1) goto L6;
        return false;
    L6:
        if (this.mRatingValue != 1.0f) goto L8;
        return true;
    L8:
        return false;
    }

    public boolean isRated() {
        if (this.mRatingValue < 0.0f) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isThumbUp() {
        if (this.mRatingStyle == 2) goto L6;
        return false;
    L6:
        if (this.mRatingValue != 1.0f) goto L9;
        return true;
    L9:
        return false;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("Rating:style=");
        r3.append(this.mRatingStyle);
        r3.append(" rating=");
        float r4 = this.mRatingValue;
        if (r4 >= 0.0f) goto L5;
        String r5 = "unrated";
    L6:
        r3.append(r5);
        return r3.toString();
    L5:
        r5 = String.valueOf(r4);
        goto L6
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.mRatingStyle);
        r3.writeFloat(this.mRatingValue);
    }
}
