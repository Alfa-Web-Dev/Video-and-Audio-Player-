package org.jaudiotagger.tag.id3.reference;

/* JADX INFO: loaded from: classes5.dex */
public class ITunesRating extends ID3Rating {
    private static ID3Rating rating;

    static {
    }

    private ITunesRating() {
    }

    public static ID3Rating getInstance() {
        if (rating != null) goto L6;
        rating = new ITunesRating();
    L6:
        return rating;
    }

    @Override // org.jaudiotagger.tag.id3.reference.ID3Rating
    public int convertRatingFromFiveStarScale(int r4) {
        if (r4 < 0) goto L27;
        if (r4 > 5) goto L27;
        if (r4 != 1) goto L8;
        return 20;
    L8:
        if (r4 != 2) goto L10;
        return 40;
    L10:
        if (r4 != 3) goto L12;
        return 60;
    L12:
        if (r4 == 4) goto L18;
        if (r4 == 5) goto L16;
        return 0;
    L16:
        return 100;
    L18:
        return 80;
    L27:
        throw new IllegalArgumentException("convert Ratings from Five Star Scale accepts values from 0 to 5 not:" + r4);
    }

    @Override // org.jaudiotagger.tag.id3.reference.ID3Rating
    public int convertRatingToFiveStarScale(int r3) {
        if (r3 > 0) goto L6;
        return 0;
    L6:
        if (r3 > 20) goto L10;
        return 1;
    L10:
        if (r3 > 40) goto L14;
        return 2;
    L14:
        if (r3 > 60) goto L18;
        return 3;
    L18:
        if (r3 > 80) goto L21;
        return 4;
    L21:
        return 5;
    }
}
