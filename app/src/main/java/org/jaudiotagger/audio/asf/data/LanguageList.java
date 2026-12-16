package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.jaudiotagger.audio.asf.util.Utils;
import org.jaudiotagger.logging.ErrorMessage;

/* JADX INFO: loaded from: classes7.dex */
public class LanguageList extends Chunk {
    private final List<String> languages;

    public LanguageList() {
        super(GUID.GUID_LANGUAGE_LIST, 0, BigInteger.ZERO);
        this.languages = new ArrayList();
    }

    public void addLanguage(String r3) {
        if (r3.length() >= 127) goto L9;
        if (this.languages.contains(r3) == true) goto L10;
        this.languages.add(r3);
        return;
    L10:
        return;
    L9:
        throw new IllegalArgumentException(ErrorMessage.WMA_LENGTH_OF_LANGUAGE_IS_TOO_LARGE.getMsg(new Object[]{Integer.valueOf((r3.length() * 2) + 2)}));
    }

    public String getLanguage(int r3) {
        return this.languages.get(r3);
    }

    public int getLanguageCount() {
        return this.languages.size();
    }

    public List<String> getLanguages() {
        return new ArrayList(this.languages);
    }

    @Override // org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r4) {
        StringBuilder r3 = new StringBuilder(super.prettyPrint(r4));
        int r5 = 0;
    L4:
        if (r5 >= getLanguageCount()) goto L7;
        r3.append(r4);
        r3.append("  |-> ");
        r3.append(r5);
        r3.append(" : ");
        r3.append(getLanguage(r5));
        r3.append(Utils.LINE_SEPARATOR);
        r5 = r5 + 1;
        goto L4
    L7:
        return r3.toString();
    }

    public void removeLanguage(int r3) {
        this.languages.remove(r3);
    }

    public LanguageList(long r3, BigInteger r4) {
        super(GUID.GUID_LANGUAGE_LIST, r3, r4);
        this.languages = new ArrayList();
    }
}
