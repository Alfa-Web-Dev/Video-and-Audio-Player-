package com.rocks.themelibrary;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004\"\u0004\b\u0010\u0010\u0011R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/rocks/themelibrary/LanguageResponse;", "Ljava/io/Serializable;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PglCryptUtils.KEY_MESSAGE, "Ljava/lang/String;", "g", "setMessage", "(Ljava/lang/String;)V", "", "Lcom/rocks/themelibrary/LanguageResponse$Language;", "data", "Ljava/util/List;", "d", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", DataTypes.OBJ_LANGUAGE, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LanguageResponse implements Serializable {

    @SerializedName("data")
    @Expose
    @NotNull
    private List<Language> data;

    @SerializedName(PglCryptUtils.KEY_MESSAGE)
    @Expose
    @Nullable
    private String message;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u0014R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u0014R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/rocks/themelibrary/LanguageResponse$Language;", "", "", "languageName", "langugaeCode", "languageNameInEng", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "setLanguageName", "(Ljava/lang/String;)V", "c", "setLangugaeCode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setLanguageNameInEng", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Language {

        @SerializedName("language_name")
        @Expose
        @Nullable
        private String languageName;

        @SerializedName("language_name_in_eng")
        @Expose
        @Nullable
        private String languageNameInEng;

        @SerializedName("language_code")
        @Expose
        @Nullable
        private String langugaeCode;

        public Language(String r3, String r4, String r5) {
            this.languageName = r3;
            this.langugaeCode = r4;
            this.languageNameInEng = r5;
        }

        public final String a() {
            return this.languageName;
        }

        public final String b() {
            return this.languageNameInEng;
        }

        public final String c() {
            return this.langugaeCode;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Language) == true) goto L8;
            return false;
        L8:
            Language r6 = (Language) r5;
            if (Intrinsics.c(this.languageName, r6.languageName) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.langugaeCode, r6.langugaeCode) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.languageNameInEng, r6.languageNameInEng) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            String r3 = this.languageName;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            int r6 = r5 * 31;
            String r7 = this.langugaeCode;
            if (r7 != null) goto L9;
            int r8 = 0;
        L10:
            int r9 = (r6 + r8) * 31;
            String r10 = this.languageNameInEng;
            if (r10 == null) goto L15;
            r4 = r10.hashCode();
        L15:
            return r9 + r4;
        L9:
            r8 = r7.hashCode();
            goto L10
        L5:
            r5 = r3.hashCode();
            goto L6
        }

        public String toString() {
            return "Language(languageName=" + this.languageName + ", langugaeCode=" + this.langugaeCode + ", languageNameInEng=" + this.languageNameInEng + ")";
        }
    }

    public final List d() {
        return this.data;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof LanguageResponse) == true) goto L8;
        return false;
    L8:
        LanguageResponse r6 = (LanguageResponse) r5;
        if (Intrinsics.c(this.message, r6.message) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.data, r6.data) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final String g() {
        return this.message;
    }

    public int hashCode() {
        String r3 = this.message;
        if (r3 != null) goto L5;
        int r4 = 0;
    L7:
        return (r4 * 31) + this.data.hashCode();
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    public String toString() {
        return "LanguageResponse(message=" + this.message + ", data=" + this.data + ")";
    }
}
