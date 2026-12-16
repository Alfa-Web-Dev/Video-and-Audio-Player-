package org.jaudiotagger.tag.id3.reference;

/* JADX INFO: loaded from: classes5.dex */
public class MediaPlayerRating extends ID3Rating {
    private static ID3Rating rating;

    static {
    }

    private MediaPlayerRating() {
    }

    public static ID3Rating getInstance() {
        if (rating != null) goto L6;
        rating = new MediaPlayerRating();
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
    public int convertRatingToFiveStarScale(int r3) {
        if (r3 > 0) goto L6;
        return 0;
    L6:
        if (r3 > 1) goto L9;
        return 1;
    L9:
        if (r3 > 64) goto L13;
        return 2;
    L13:
        if (r3 > 128) goto L17;
        return 3;
    L17:
        if (r3 > 196) goto L20;
        return 4;
    L20:
        return 5;
    }
}
