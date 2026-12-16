package org.jaudiotagger.tag.id3.reference;

/* JADX INFO: loaded from: classes5.dex */
public class MediaMonkeyPlayerRating extends ID3Rating {
    private static ID3Rating rating;

    static {
    }

    private MediaMonkeyPlayerRating() {
    }

    public static ID3Rating getInstance() {
        if (rating != null) goto L6;
        rating = new MediaMonkeyPlayerRating();
    L6:
        return rating;
    }

    @Override // org.jaudiotagger.tag.id3.reference.ID3Rating
    public int convertRatingFromFiveStarScale(int r4) {
        if (r4 < 0) goto L26;
        if (r4 > 5) goto L26;
        if (r4 != 1) goto L8;
        return 1;
    L8:
        if (r4 != 2) goto L10;
        return 64;
    L10:
        if (r4 != 3) goto L12;
        return 128;
    L12:
        if (r4 == 4) goto L18;
        if (r4 == 5) goto L16;
        return 0;
    L16:
        return 255;
    L18:
        return 196;
    L26:
        throw new IllegalArgumentException("convert Ratings from Five Star Scale accepts values from 0 to 5 not:" + r4);
    }

    @Override // org.jaudiotagger.tag.id3.reference.ID3Rating
    public int convertRatingToFiveStarScale(int r4) {
        if (r4 > 0) goto L6;
        return 0;
    L6:
        if (r4 > 1) goto L9;
        return 1;
    L9:
        if (r4 > 8) goto L12;
        return 0;
    L12:
        if (r4 > 18) goto L15;
        return 1;
    L15:
        if (r4 > 28) goto L17;
        return 1;
    L17:
        if (r4 > 28) goto L19;
        return 1;
    L19:
        if (r4 > 28) goto L21;
        return 1;
    L21:
        if (r4 > 28) goto L24;
        return 1;
    L24:
        if (r4 > 29) goto L27;
        return 2;
    L27:
        if (r4 > 39) goto L30;
        return 1;
    L30:
        if (r4 > 49) goto L33;
        return 1;
    L33:
        if (r4 > 113) goto L36;
        return 2;
    L36:
        if (r4 > 167) goto L40;
        return 3;
    L40:
        if (r4 > 218) goto L43;
        return 4;
    L43:
        return 5;
    }
}
