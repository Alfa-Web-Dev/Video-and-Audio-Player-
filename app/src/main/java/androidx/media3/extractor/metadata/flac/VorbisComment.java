package androidx.media3.extractor.metadata.flac;

import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Ascii;
import com.google.common.primitives.Ints;
import org.jaudiotagger.audio.asf.data.ContentDescription;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public final String key;
    public final String value;

    public VorbisComment(String r3, String r4) {
        this.key = Ascii.h(r3);
        this.value = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L15;
        VorbisComment r6 = (VorbisComment) r5;
        if (this.key.equals(r6.key) == false) goto L15;
        if (this.value.equals(r6.value) == false) goto L15;
        return true;
    }

    public int hashCode() {
        return ((527 + this.key.hashCode()) * 31) + this.value.hashCode();
    }

    @Override // androidx.media3.common.Metadata.Entry
    public void populateMediaMetadata(MediaMetadata.Builder r4) {
        String r3 = this.key;
        r3.getClass();
        byte r5 = -1;
        switch(r3.hashCode()) {
            case -1935137620: goto L42;
            case -215998278: goto L38;
            case -113312716: goto L34;
            case 62359119: goto L30;
            case 67703139: goto L26;
            case 79833656: goto L22;
            case 428414940: goto L18;
            case 993300766: goto L14;
            case 1746739798: goto L10;
            case 1939198791: goto L6;
            default: goto L45;
        };
    L45:
        switch(r5) {
            case 0: goto L71;
            case 1: goto L67;
            case 2: goto L63;
            case 3: goto L61;
            case 4: goto L59;
            case 5: goto L57;
            case 6: goto L55;
            case 7: goto L51;
            case 8: goto L49;
            case 9: goto L47;
            default: goto L79;
        };
    L47:
        r4.setArtist(this.value);
        return;
    L49:
        r4.setAlbumArtist(this.value);
        return;
    L51:
        Integer r6 = Ints.r(this.value);
        if (r6 == null) goto L75;
        r4.setDiscNumber(r6);
        return;
    L75:
        return;
    L55:
        r4.setDescription(this.value);
        return;
    L57:
        r4.setTitle(this.value);
        return;
    L59:
        r4.setGenre(this.value);
        return;
    L61:
        r4.setAlbumTitle(this.value);
        return;
    L63:
        Integer r7 = Ints.r(this.value);
        if (r7 == null) goto L76;
        r4.setTrackNumber(r7);
        return;
    L76:
        return;
    L67:
        Integer r8 = Ints.r(this.value);
        if (r8 == null) goto L77;
        r4.setTotalDiscCount(r8);
        return;
    L77:
        return;
    L71:
        Integer r9 = Ints.r(this.value);
        if (r9 == null) goto L78;
        r4.setTotalTrackCount(r9);
        return;
    L78:
        return;
    L79:
        return;
    L6:
        if (r3.equals("ARTIST") == false) goto L45;
        r5 = 9;
        goto L45
    L10:
        if (r3.equals("ALBUMARTIST") == false) goto L45;
        r5 = 8;
        goto L45
    L14:
        if (r3.equals("DISCNUMBER") == false) goto L45;
        r5 = 7;
        goto L45
    L18:
        if (r3.equals(ContentDescription.KEY_DESCRIPTION) == false) goto L45;
        r5 = 6;
        goto L45
    L22:
        if (r3.equals(ContentDescription.KEY_TITLE) == false) goto L45;
        r5 = 5;
        goto L45
    L26:
        if (r3.equals("GENRE") == false) goto L45;
        r5 = 4;
        goto L45
    L30:
        if (r3.equals("ALBUM") == false) goto L45;
        r5 = 3;
        goto L45
    L34:
        if (r3.equals("TRACKNUMBER") == false) goto L45;
        r5 = 2;
        goto L45
    L38:
        if (r3.equals("TOTALDISCS") == false) goto L45;
        r5 = 1;
        goto L45
    L42:
        if (r3.equals("TOTALTRACKS") == false) goto L45;
        r5 = 0;
        goto L45
    }

    public String toString() {
        return "VC: " + this.key + "=" + this.value;
    }
}
