package androidx.core.app;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteInput {
    public static final int EDIT_CHOICES_BEFORE_SENDING_AUTO = 0;
    public static final int EDIT_CHOICES_BEFORE_SENDING_DISABLED = 1;
    public static final int EDIT_CHOICES_BEFORE_SENDING_ENABLED = 2;
    private static final String EXTRA_DATA_TYPE_RESULTS_DATA = "android.remoteinput.dataTypeResultsData";
    public static final String EXTRA_RESULTS_DATA = "android.remoteinput.resultsData";
    private static final String EXTRA_RESULTS_SOURCE = "android.remoteinput.resultsSource";
    public static final String RESULTS_CLIP_LABEL = "android.remoteinput.results";
    public static final int SOURCE_CHOICE = 1;
    public static final int SOURCE_FREE_FORM_INPUT = 0;
    private final boolean mAllowFreeFormTextInput;
    private final Set<String> mAllowedDataTypes;
    private final CharSequence[] mChoices;
    private final int mEditChoicesBeforeSending;
    private final Bundle mExtras;
    private final CharSequence mLabel;
    private final String mResultKey;

    @RequiresApi(20)
    static class Api20Impl {
        private Api20Impl() {
        }

        static void addResultsToIntent(Object r3, Intent r4, Bundle r5) {
            android.app.RemoteInput.addResultsToIntent((android.app.RemoteInput[]) r3, r4, r5);
        }

        public static android.app.RemoteInput fromCompat(RemoteInput r4) {
            android.app.RemoteInput.Builder r3 = new android.app.RemoteInput.Builder(r4.getResultKey()).setLabel(r4.getLabel()).setChoices(r4.getChoices()).setAllowFreeFormInput(r4.getAllowFreeFormInput()).addExtras(r4.getExtras());
            if (Build.VERSION.SDK_INT < 26) goto L11;
            Set<String> r5 = r4.getAllowedDataTypes();
            if (r5 == null) goto L11;
            Iterator<String> r6 = r5.iterator();
        L8:
            if (r6.hasNext() == false) goto L11;
            Api26Impl.setAllowDataType(r3, r6.next(), true);
        L11:
            if (Build.VERSION.SDK_INT < 29) goto L14;
            Api29Impl.setEditChoicesBeforeSending(r3, r4.getEditChoicesBeforeSending());
        L14:
            return r3.build();
        }

        static RemoteInput fromPlatform(Object r4) {
            android.app.RemoteInput r5 = (android.app.RemoteInput) r4;
            Builder r3 = new Builder(r5.getResultKey()).setLabel(r5.getLabel()).setChoices(r5.getChoices()).setAllowFreeFormInput(r5.getAllowFreeFormInput()).addExtras(r5.getExtras());
            if (Build.VERSION.SDK_INT < 26) goto L11;
            Set<String> r6 = Api26Impl.getAllowedDataTypes(r5);
            if (r6 == null) goto L11;
            Iterator<String> r7 = r6.iterator();
        L8:
            if (r7.hasNext() == false) goto L11;
            r3.setAllowDataType(r7.next(), true);
        L11:
            if (Build.VERSION.SDK_INT < 29) goto L14;
            r3.setEditChoicesBeforeSending(Api29Impl.getEditChoicesBeforeSending(r5));
        L14:
            return r3.build();
        }

        static Bundle getResultsFromIntent(Intent r3) {
            return android.app.RemoteInput.getResultsFromIntent(r3);
        }
    }

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static void addDataResultToIntent(RemoteInput r3, Intent r4, Map<String, Uri> r5) {
            android.app.RemoteInput.addDataResultToIntent(RemoteInput.fromCompat(r3), r4, r5);
        }

        static Set<String> getAllowedDataTypes(Object r3) {
            return ((android.app.RemoteInput) r3).getAllowedDataTypes();
        }

        static Map<String, Uri> getDataResultsFromIntent(Intent r3, String r4) {
            return android.app.RemoteInput.getDataResultsFromIntent(r3, r4);
        }

        static android.app.RemoteInput.Builder setAllowDataType(android.app.RemoteInput.Builder r3, String r4, boolean r5) {
            return r3.setAllowDataType(r4, r5);
        }
    }

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static int getResultsSource(Intent r3) {
            return android.app.RemoteInput.getResultsSource(r3);
        }

        static void setResultsSource(Intent r3, int r4) {
            android.app.RemoteInput.setResultsSource(r3, r4);
        }
    }

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        static int getEditChoicesBeforeSending(Object r3) {
            return ((android.app.RemoteInput) r3).getEditChoicesBeforeSending();
        }

        static android.app.RemoteInput.Builder setEditChoicesBeforeSending(android.app.RemoteInput.Builder r3, int r4) {
            return r3.setEditChoicesBeforeSending(r4);
        }
    }

    public static final class Builder {
        private boolean mAllowFreeFormTextInput;
        private final Set<String> mAllowedDataTypes;
        private CharSequence[] mChoices;
        private int mEditChoicesBeforeSending;
        private final Bundle mExtras;
        private CharSequence mLabel;
        private final String mResultKey;

        public Builder(@NonNull String r3) {
            this.mAllowedDataTypes = new HashSet();
            this.mExtras = new Bundle();
            this.mAllowFreeFormTextInput = true;
            this.mEditChoicesBeforeSending = 0;
            if (r3 == null) goto L7;
            this.mResultKey = r3;
            return;
        L7:
            throw new IllegalArgumentException("Result key can't be null");
        }

        @NonNull
        public Builder addExtras(@NonNull Bundle r3) {
            if (r3 == null) goto L4;
            this.mExtras.putAll(r3);
        L4:
            return this;
        }

        @NonNull
        public RemoteInput build() {
            return new RemoteInput(this.mResultKey, this.mLabel, this.mChoices, this.mAllowFreeFormTextInput, this.mEditChoicesBeforeSending, this.mExtras, this.mAllowedDataTypes);
        }

        @NonNull
        public Bundle getExtras() {
            return this.mExtras;
        }

        @NonNull
        public Builder setAllowDataType(@NonNull String r3, boolean r4) {
            if (r4 == false) goto L5;
            this.mAllowedDataTypes.add(r3);
            return this;
        L5:
            this.mAllowedDataTypes.remove(r3);
            return this;
        }

        @NonNull
        public Builder setAllowFreeFormInput(boolean r3) {
            this.mAllowFreeFormTextInput = r3;
            return this;
        }

        @NonNull
        public Builder setChoices(@Nullable CharSequence[] r3) {
            this.mChoices = r3;
            return this;
        }

        @NonNull
        public Builder setEditChoicesBeforeSending(int r3) {
            this.mEditChoicesBeforeSending = r3;
            return this;
        }

        @NonNull
        public Builder setLabel(@Nullable CharSequence r3) {
            this.mLabel = r3;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface EditChoicesBeforeSending {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface Source {
    }

    RemoteInput(String r3, CharSequence r4, CharSequence[] r5, boolean r6, int r7, Bundle r8, Set<String> r9) {
        this.mResultKey = r3;
        this.mLabel = r4;
        this.mChoices = r5;
        this.mAllowFreeFormTextInput = r6;
        this.mEditChoicesBeforeSending = r7;
        this.mExtras = r8;
        this.mAllowedDataTypes = r9;
        if (getEditChoicesBeforeSending() == 2) goto L5;
        return;
    L5:
        if (getAllowFreeFormInput() == false) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
    }

    public static void addDataResultToIntent(@NonNull RemoteInput r5, @NonNull Intent r6, @NonNull Map<String, Uri> r7) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.addDataResultToIntent(r5, r6, r7);
        return;
    L6:
        Intent r3 = getClipDataIntentFromIntent(r6);
        if (r3 != null) goto L9;
        r3 = new Intent();
    L9:
        Iterator<Map.Entry<String, Uri>> r8 = r7.entrySet().iterator();
    L11:
        if (r8.hasNext() == false) goto L19;
        Map.Entry<String, Uri> r4 = r8.next();
        String r9 = r4.getKey();
        Uri r10 = r4.getValue();
        if (r9 == null) goto L11;
        Bundle r11 = r3.getBundleExtra(getExtraResultsKeyForData(r9));
        if (r11 != null) goto L18;
        r11 = new Bundle();
    L18:
        r11.putString(r5.getResultKey(), r10.toString());
        r3.putExtra(getExtraResultsKeyForData(r9), r11);
        goto L11
    L19:
        r6.setClipData(ClipData.newIntent(RESULTS_CLIP_LABEL, r3));
    }

    public static void addResultsToIntent(@NonNull RemoteInput[] r6, @NonNull Intent r7, @NonNull Bundle r8) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api20Impl.addResultsToIntent(fromCompat(r6), r7, r8);
        return;
    L6:
        Bundle r3 = getResultsFromIntent(r7);
        int r4 = getResultsSource(r7);
        if (r3 == null) goto L10;
        r3.putAll(r8);
        r8 = r3;
    L10:
        int r5 = r6.length;
        int r9 = 0;
    L11:
        if (r9 >= r5) goto L16;
        RemoteInput r10 = r6[r9];
        Map<String, Uri> r11 = getDataResultsFromIntent(r7, r10.getResultKey());
        Api20Impl.addResultsToIntent(fromCompat(new RemoteInput[]{r10}), r7, r8);
        if (r11 == null) goto L15;
        addDataResultToIntent(r10, r7, r11);
    L15:
        r9 = r9 + 1;
        goto L11
    L16:
        setResultsSource(r7, r4);
    }

    @RequiresApi(20)
    static android.app.RemoteInput[] fromCompat(RemoteInput[] r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        android.app.RemoteInput[] r4 = new android.app.RemoteInput[r3.length];
        int r5 = 0;
    L7:
        if (r5 >= r3.length) goto L9;
        r4[r5] = fromCompat(r3[r5]);
        r5 = r5 + 1;
        goto L7
    L9:
        return r4;
    }

    @RequiresApi(20)
    static RemoteInput fromPlatform(android.app.RemoteInput r3) {
        return Api20Impl.fromPlatform(r3);
    }

    private static Intent getClipDataIntentFromIntent(Intent r3) {
        ClipData r4 = r3.getClipData();
        if (r4 != null) goto L5;
        return null;
    L5:
        ClipDescription r5 = r4.getDescription();
        if (r5.hasMimeType("text/vnd.android.intent") == true) goto L9;
        return null;
    L9:
        if (r5.getLabel().toString().contentEquals(RESULTS_CLIP_LABEL) == true) goto L12;
        return null;
    L12:
        return r4.getItemAt(0).getIntent();
    }

    @Nullable
    public static Map<String, Uri> getDataResultsFromIntent(@NonNull Intent r6, @NonNull String r7) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        Intent r8 = getClipDataIntentFromIntent(r6);
        if (r8 != null) goto L9;
        return null;
    L9:
        HashMap r3 = new HashMap();
        Iterator<String> r4 = r8.getExtras().keySet().iterator();
    L11:
        if (r4.hasNext() == false) goto L24;
        String r5 = r4.next();
        if (r5.startsWith(EXTRA_DATA_TYPE_RESULTS_DATA) == false) goto L11;
        String r9 = r5.substring(39);
        if (r9.isEmpty() == true) goto L11;
        String r10 = r8.getBundleExtra(r5).getString(r7);
        if (r10 == null) goto L11;
        if (r10.isEmpty() == true) goto L11;
        r3.put(r9, Uri.parse(r10));
        goto L11
    L24:
        if (r3.isEmpty() == false) goto L26;
        return null;
    L26:
        return r3;
    L5:
        return Api26Impl.getDataResultsFromIntent(r6, r7);
    }

    private static String getExtraResultsKeyForData(String r3) {
        return EXTRA_DATA_TYPE_RESULTS_DATA + r3;
    }

    @Nullable
    public static Bundle getResultsFromIntent(@NonNull Intent r3) {
        return Api20Impl.getResultsFromIntent(r3);
    }

    public static int getResultsSource(@NonNull Intent r3) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        Intent r4 = getClipDataIntentFromIntent(r3);
        if (r4 != null) goto L10;
        return 0;
    L10:
        return r4.getExtras().getInt(EXTRA_RESULTS_SOURCE, 0);
    L5:
        return Api28Impl.getResultsSource(r3);
    }

    public static void setResultsSource(@NonNull Intent r3, int r4) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        Api28Impl.setResultsSource(r3, r4);
        return;
    L6:
        Intent r5 = getClipDataIntentFromIntent(r3);
        if (r5 != null) goto L9;
        r5 = new Intent();
    L9:
        r5.putExtra(EXTRA_RESULTS_SOURCE, r4);
        r3.setClipData(ClipData.newIntent(RESULTS_CLIP_LABEL, r5));
    }

    public boolean getAllowFreeFormInput() {
        return this.mAllowFreeFormTextInput;
    }

    @Nullable
    public Set<String> getAllowedDataTypes() {
        return this.mAllowedDataTypes;
    }

    @Nullable
    public CharSequence[] getChoices() {
        return this.mChoices;
    }

    public int getEditChoicesBeforeSending() {
        return this.mEditChoicesBeforeSending;
    }

    @NonNull
    public Bundle getExtras() {
        return this.mExtras;
    }

    @Nullable
    public CharSequence getLabel() {
        return this.mLabel;
    }

    @NonNull
    public String getResultKey() {
        return this.mResultKey;
    }

    public boolean isDataOnly() {
        if (getAllowFreeFormInput() == false) goto L5;
        return false;
    L5:
        if (getChoices() == null) goto L9;
        if (getChoices().length == 0) goto L9;
        return false;
    L9:
        if (getAllowedDataTypes() != null) goto L11;
        return false;
    L11:
        if (getAllowedDataTypes().isEmpty() == true) goto L18;
        return true;
    L18:
        return false;
    }

    @RequiresApi(20)
    static android.app.RemoteInput fromCompat(RemoteInput r3) {
        return Api20Impl.fromCompat(r3);
    }
}
