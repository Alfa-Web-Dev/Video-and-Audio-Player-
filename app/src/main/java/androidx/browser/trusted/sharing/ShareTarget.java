package androidx.browser.trusted.sharing;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ShareTarget {
    public static final String ENCODING_TYPE_MULTIPART = "multipart/form-data";
    public static final String ENCODING_TYPE_URL_ENCODED = "application/x-www-form-urlencoded";

    @SuppressLint({"IntentName"})
    public static final String KEY_ACTION = "androidx.browser.trusted.sharing.KEY_ACTION";
    public static final String KEY_ENCTYPE = "androidx.browser.trusted.sharing.KEY_ENCTYPE";
    public static final String KEY_METHOD = "androidx.browser.trusted.sharing.KEY_METHOD";
    public static final String KEY_PARAMS = "androidx.browser.trusted.sharing.KEY_PARAMS";
    public static final String METHOD_GET = "GET";
    public static final String METHOD_POST = "POST";
    public final String action;
    public final String encodingType;
    public final String method;
    public final Params params;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface EncodingType {
    }

    public static final class FileFormField {
        public static final String KEY_ACCEPTED_TYPES = "androidx.browser.trusted.sharing.KEY_ACCEPTED_TYPES";
        public static final String KEY_NAME = "androidx.browser.trusted.sharing.KEY_FILE_NAME";
        public final List<String> acceptedTypes;
        public final String name;

        public FileFormField(String r3, List<String> r4) {
            this.name = r3;
            this.acceptedTypes = Collections.unmodifiableList(r4);
        }

        static FileFormField fromBundle(Bundle r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            String r4 = r3.getString(KEY_NAME);
            ArrayList<String> r5 = r3.getStringArrayList(KEY_ACCEPTED_TYPES);
            if (r4 == null) goto L11;
            if (r5 != null) goto L10;
            return null;
        L10:
            return new FileFormField(r4, r5);
        L11:
            return null;
        }

        Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putString(KEY_NAME, this.name);
            r3.putStringArrayList(KEY_ACCEPTED_TYPES, new ArrayList(this.acceptedTypes));
            return r3;
        }
    }

    public static class Params {
        public static final String KEY_FILES = "androidx.browser.trusted.sharing.KEY_FILES";
        public static final String KEY_TEXT = "androidx.browser.trusted.sharing.KEY_TEXT";
        public static final String KEY_TITLE = "androidx.browser.trusted.sharing.KEY_TITLE";
        public final List<FileFormField> files;
        public final String text;
        public final String title;

        public Params(String r3, String r4, List<FileFormField> r5) {
            this.title = r3;
            this.text = r4;
            this.files = r5;
        }

        static Params fromBundle(Bundle r4) {
            ArrayList r3 = null;
            if (r4 != null) goto L5;
            return null;
        L5:
            ArrayList r5 = r4.getParcelableArrayList(KEY_FILES);
            if (r5 == null) goto L12;
            r3 = new ArrayList();
            Iterator r6 = r5.iterator();
        L9:
            if (r6.hasNext() == false) goto L12;
            r3.add(FileFormField.fromBundle((Bundle) r6.next()));
        L12:
            return new Params(r4.getString("androidx.browser.trusted.sharing.KEY_TITLE"), r4.getString("androidx.browser.trusted.sharing.KEY_TEXT"), r3);
        }

        Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putString("androidx.browser.trusted.sharing.KEY_TITLE", this.title);
            r3.putString("androidx.browser.trusted.sharing.KEY_TEXT", this.text);
            if (this.files == null) goto L9;
            ArrayList<? extends Parcelable> r4 = new ArrayList();
            Iterator<FileFormField> r5 = this.files.iterator();
        L6:
            if (r5.hasNext() == false) goto L8;
            r4.add(r5.next().toBundle());
            goto L6
        L8:
            r3.putParcelableArrayList(KEY_FILES, r4);
        L9:
            return r3;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface RequestMethod {
    }

    public ShareTarget(String r3, String r4, String r5, Params r6) {
        this.action = r3;
        this.method = r4;
        this.encodingType = r5;
        this.params = r6;
    }

    public static ShareTarget fromBundle(Bundle r4) {
        String r3 = r4.getString(KEY_ACTION);
        String r5 = r4.getString(KEY_METHOD);
        String r6 = r4.getString(KEY_ENCTYPE);
        Params r7 = Params.fromBundle(r4.getBundle(KEY_PARAMS));
        if (r3 == null) goto L8;
        if (r7 != null) goto L7;
        return null;
    L7:
        return new ShareTarget(r3, r5, r6, r7);
    L8:
        return null;
    }

    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        r3.putString(KEY_ACTION, this.action);
        r3.putString(KEY_METHOD, this.method);
        r3.putString(KEY_ENCTYPE, this.encodingType);
        r3.putBundle(KEY_PARAMS, this.params.toBundle());
        return r3;
    }
}
