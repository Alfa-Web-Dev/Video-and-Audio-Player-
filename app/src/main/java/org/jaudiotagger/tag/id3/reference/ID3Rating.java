package org.jaudiotagger.tag.id3.reference;

import org.jaudiotagger.tag.reference.Tagger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ID3Rating {

    /* JADX INFO: renamed from: org.jaudiotagger.tag.id3.reference.ID3Rating$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jaudiotagger$tag$reference$Tagger = null;

        static {
            int[] r3 = new int[Tagger.values().length];
            $SwitchMap$org$jaudiotagger$tag$reference$Tagger = r3;
            r3[Tagger.ITUNES.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$org$jaudiotagger$tag$reference$Tagger[Tagger.MEDIA_MONKEY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$org$jaudiotagger$tag$reference$Tagger[Tagger.MEDIAPLAYER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public ID3Rating() {
    }

    public static ID3Rating getInstance(Tagger r3) {
        int r4 = AnonymousClass1.$SwitchMap$org$jaudiotagger$tag$reference$Tagger[r3.ordinal()];
        if (r4 == 1) goto L15;
        if (r4 == 2) goto L13;
        if (r4 == 3) goto L11;
        return MediaPlayerRating.getInstance();
    L11:
        return MediaPlayerRating.getInstance();
    L13:
        return MediaMonkeyPlayerRating.getInstance();
    L15:
        return ITunesRating.getInstance();
    }

    public abstract int convertRatingFromFiveStarScale(int r3);

    public abstract int convertRatingToFiveStarScale(int r3);
}
