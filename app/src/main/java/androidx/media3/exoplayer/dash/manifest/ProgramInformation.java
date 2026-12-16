package androidx.media3.exoplayer.dash.manifest;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ProgramInformation {

    @Nullable
    public final String copyright;

    @Nullable
    public final String lang;

    @Nullable
    public final String moreInformationURL;

    @Nullable
    public final String source;

    @Nullable
    public final String title;

    public ProgramInformation(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7) {
        this.title = r3;
        this.source = r4;
        this.copyright = r5;
        this.moreInformationURL = r6;
        this.lang = r7;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ProgramInformation) == true) goto L8;
        return false;
    L8:
        ProgramInformation r6 = (ProgramInformation) r5;
        if (Objects.equals(this.title, r6.title) == true) goto L11;
    L19:
        return false;
    L11:
        if (Objects.equals(this.source, r6.source) == false) goto L19;
        if (Objects.equals(this.copyright, r6.copyright) == false) goto L19;
        if (Objects.equals(this.moreInformationURL, r6.moreInformationURL) == false) goto L19;
        if (Objects.equals(this.lang, r6.lang) == false) goto L19;
        return true;
    }

    public int hashCode() {
        String r3 = this.title;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = (527 + r5) * 31;
        String r7 = this.source;
        if (r7 == null) goto L9;
        int r8 = r7.hashCode();
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.copyright;
        if (r10 == null) goto L13;
        int r11 = r10.hashCode();
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.moreInformationURL;
        if (r13 == null) goto L17;
        int r14 = r13.hashCode();
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.lang;
        if (r16 == null) goto L22;
        r4 = r16.hashCode();
    L22:
        return r15 + r4;
    L17:
        r14 = 0;
        goto L18
    L13:
        r11 = 0;
        goto L14
    L9:
        r8 = 0;
        goto L10
    L5:
        r5 = 0;
        goto L6
    }
}
