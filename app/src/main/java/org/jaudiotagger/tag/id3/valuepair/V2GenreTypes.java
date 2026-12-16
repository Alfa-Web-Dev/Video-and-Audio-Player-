package org.jaudiotagger.tag.id3.valuepair;

import java.util.Collections;
import java.util.List;
import org.jaudiotagger.tag.reference.GenreTypes;

/* JADX INFO: loaded from: classes5.dex */
public class V2GenreTypes {
    private static V2GenreTypes v2GenresTypes;

    private V2GenreTypes() {
    }

    public static V2GenreTypes getInstanceOf() {
        if (v2GenresTypes != null) goto L6;
        v2GenresTypes = new V2GenreTypes();
    L6:
        return v2GenresTypes;
    }

    public List<String> getAlphabeticalValueList() {
        List<String> r3 = GenreTypes.getInstanceOf().getAlphabeticalValueList();
        r3.add(ID3V2ExtendedGenreTypes.CR.getDescription());
        r3.add(ID3V2ExtendedGenreTypes.RX.getDescription());
        Collections.sort(r3);
        return r3;
    }
}
