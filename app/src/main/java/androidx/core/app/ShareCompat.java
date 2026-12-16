package androidx.core.app;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import android.util.Log;
import android.view.ActionProvider;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ShareActionProvider;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.content.IntentCompat;
import androidx.core.util.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ShareCompat {
    public static final String EXTRA_CALLING_ACTIVITY = "androidx.core.app.EXTRA_CALLING_ACTIVITY";
    public static final String EXTRA_CALLING_ACTIVITY_INTEROP = "android.support.v4.app.EXTRA_CALLING_ACTIVITY";
    public static final String EXTRA_CALLING_PACKAGE = "androidx.core.app.EXTRA_CALLING_PACKAGE";
    public static final String EXTRA_CALLING_PACKAGE_INTEROP = "android.support.v4.app.EXTRA_CALLING_PACKAGE";
    private static final String HISTORY_FILENAME_PREFIX = ".sharecompat_";

    public static class IntentBuilder {

        @Nullable
        private ArrayList<String> mBccAddresses;

        @Nullable
        private ArrayList<String> mCcAddresses;

        @Nullable
        private CharSequence mChooserTitle;

        @NonNull
        private final Context mContext;

        @NonNull
        private final Intent mIntent;

        @Nullable
        private ArrayList<Uri> mStreams;

        @Nullable
        private ArrayList<String> mToAddresses;

        public IntentBuilder(@NonNull Context r4) {
            this.mContext = (Context) Preconditions.checkNotNull(r4);
            Intent r3 = new Intent().setAction("android.intent.action.SEND");
            this.mIntent = r3;
            r3.putExtra(ShareCompat.EXTRA_CALLING_PACKAGE, r4.getPackageName());
            r3.putExtra(ShareCompat.EXTRA_CALLING_PACKAGE_INTEROP, r4.getPackageName());
            r3.addFlags(524288);
        L4:
            if ((r4 instanceof ContextWrapper) == false) goto L9;
            if ((r4 instanceof Activity) == true) goto L7;
            r4 = ((ContextWrapper) r4).getBaseContext();
            goto L4
        L7:
            Activity r5 = (Activity) r4;
        L10:
            if (r5 == null) goto L15;
            ComponentName r6 = r5.getComponentName();
            this.mIntent.putExtra(ShareCompat.EXTRA_CALLING_ACTIVITY, r6);
            this.mIntent.putExtra(ShareCompat.EXTRA_CALLING_ACTIVITY_INTEROP, r6);
            return;
        L15:
            return;
        L9:
            r5 = null;
            goto L10
        }

        private void combineArrayExtra(String r5, ArrayList<String> r6) {
            String[] r3 = this.mIntent.getStringArrayExtra(r5);
            if (r3 == null) goto L5;
            int r4 = r3.length;
        L6:
            String[] r7 = new String[r6.size() + r4];
            r6.toArray(r7);
            if (r3 == null) goto L9;
            System.arraycopy(r3, 0, r7, r6.size(), r4);
        L9:
            this.mIntent.putExtra(r5, r7);
            return;
        L5:
            r4 = 0;
            goto L6
        }

        @NonNull
        @Deprecated
        public static IntentBuilder from(@NonNull Activity r3) {
            return new IntentBuilder(r3);
        }

        @NonNull
        public IntentBuilder addEmailBcc(@NonNull String r3) {
            if (this.mBccAddresses != null) goto L5;
            this.mBccAddresses = new ArrayList();
        L5:
            this.mBccAddresses.add(r3);
            return this;
        }

        @NonNull
        public IntentBuilder addEmailCc(@NonNull String r3) {
            if (this.mCcAddresses != null) goto L5;
            this.mCcAddresses = new ArrayList();
        L5:
            this.mCcAddresses.add(r3);
            return this;
        }

        @NonNull
        public IntentBuilder addEmailTo(@NonNull String r3) {
            if (this.mToAddresses != null) goto L5;
            this.mToAddresses = new ArrayList();
        L5:
            this.mToAddresses.add(r3);
            return this;
        }

        @NonNull
        public IntentBuilder addStream(@NonNull Uri r3) {
            if (this.mStreams != null) goto L5;
            this.mStreams = new ArrayList();
        L5:
            this.mStreams.add(r3);
            return this;
        }

        @NonNull
        public Intent createChooserIntent() {
            return Intent.createChooser(getIntent(), this.mChooserTitle);
        }

        @NonNull
        Context getContext() {
            return this.mContext;
        }

        @NonNull
        public Intent getIntent() {
            ArrayList<String> r3 = this.mToAddresses;
            if (r3 == null) goto L5;
            combineArrayExtra("android.intent.extra.EMAIL", r3);
            this.mToAddresses = null;
        L5:
            ArrayList<String> r4 = this.mCcAddresses;
            if (r4 == null) goto L8;
            combineArrayExtra("android.intent.extra.CC", r4);
            this.mCcAddresses = null;
        L8:
            ArrayList<String> r5 = this.mBccAddresses;
            if (r5 == null) goto L11;
            combineArrayExtra("android.intent.extra.BCC", r5);
            this.mBccAddresses = null;
        L11:
            ArrayList<Uri> r6 = this.mStreams;
            if (r6 != null) goto L14;
        L16:
            this.mIntent.setAction("android.intent.action.SEND");
            ArrayList<Uri> r7 = this.mStreams;
            if (r7 != null) goto L19;
        L21:
            this.mIntent.removeExtra("android.intent.extra.STREAM");
            this.mIntent.setClipData(null);
            Intent r8 = this.mIntent;
            r8.setFlags(r8.getFlags() & (-2));
        L23:
            return this.mIntent;
        L19:
            if (r7.isEmpty() == true) goto L21;
            this.mIntent.putExtra("android.intent.extra.STREAM", this.mStreams.get(0));
            ShareCompat.migrateExtraStreamToClipData(this.mIntent, this.mStreams);
            goto L23
        L14:
            if (r6.size() <= 1) goto L16;
            this.mIntent.setAction("android.intent.action.SEND_MULTIPLE");
            this.mIntent.putParcelableArrayListExtra("android.intent.extra.STREAM", this.mStreams);
            ShareCompat.migrateExtraStreamToClipData(this.mIntent, this.mStreams);
            goto L23
        }

        @NonNull
        public IntentBuilder setChooserTitle(@Nullable CharSequence r3) {
            this.mChooserTitle = r3;
            return this;
        }

        @NonNull
        public IntentBuilder setEmailBcc(@Nullable String[] r3) {
            this.mIntent.putExtra("android.intent.extra.BCC", r3);
            return this;
        }

        @NonNull
        public IntentBuilder setEmailCc(@Nullable String[] r3) {
            this.mIntent.putExtra("android.intent.extra.CC", r3);
            return this;
        }

        @NonNull
        public IntentBuilder setEmailTo(@Nullable String[] r3) {
            if (this.mToAddresses == null) goto L5;
            this.mToAddresses = null;
        L5:
            this.mIntent.putExtra("android.intent.extra.EMAIL", r3);
            return this;
        }

        @NonNull
        public IntentBuilder setHtmlText(@Nullable String r3) {
            this.mIntent.putExtra(IntentCompat.EXTRA_HTML_TEXT, r3);
            if (this.mIntent.hasExtra("android.intent.extra.TEXT") == true) goto L5;
            setText(Html.fromHtml(r3));
        L5:
            return this;
        }

        @NonNull
        public IntentBuilder setStream(@Nullable Uri r3) {
            this.mStreams = null;
            if (r3 == null) goto L5;
            addStream(r3);
        L5:
            return this;
        }

        @NonNull
        public IntentBuilder setSubject(@Nullable String r3) {
            this.mIntent.putExtra("android.intent.extra.SUBJECT", r3);
            return this;
        }

        @NonNull
        public IntentBuilder setText(@Nullable CharSequence r3) {
            this.mIntent.putExtra("android.intent.extra.TEXT", r3);
            return this;
        }

        @NonNull
        public IntentBuilder setType(@Nullable String r3) {
            this.mIntent.setType(r3);
            return this;
        }

        public void startChooser() {
            this.mContext.startActivity(createChooserIntent());
        }

        @NonNull
        public IntentBuilder setChooserTitle(@StringRes int r3) {
            return setChooserTitle(this.mContext.getText(r3));
        }

        @NonNull
        public IntentBuilder addEmailBcc(@NonNull String[] r3) {
            combineArrayExtra("android.intent.extra.BCC", r3);
            return this;
        }

        @NonNull
        public IntentBuilder addEmailCc(@NonNull String[] r3) {
            combineArrayExtra("android.intent.extra.CC", r3);
            return this;
        }

        @NonNull
        public IntentBuilder addEmailTo(@NonNull String[] r3) {
            combineArrayExtra("android.intent.extra.EMAIL", r3);
            return this;
        }

        private void combineArrayExtra(@Nullable String r6, @NonNull String[] r7) {
            Intent r3 = getIntent();
            String[] r4 = r3.getStringArrayExtra(r6);
            if (r4 == null) goto L5;
            int r5 = r4.length;
        L6:
            String[] r8 = new String[r7.length + r5];
            if (r4 == null) goto L9;
            System.arraycopy(r4, 0, r8, 0, r5);
        L9:
            System.arraycopy(r7, 0, r8, r5, r7.length);
            r3.putExtra(r6, r8);
            return;
        L5:
            r5 = 0;
            goto L6
        }
    }

    public static class IntentReader {
        private static final String TAG = "IntentReader";

        @Nullable
        private final ComponentName mCallingActivity;

        @Nullable
        private final String mCallingPackage;

        @NonNull
        private final Context mContext;

        @NonNull
        private final Intent mIntent;

        @Nullable
        private ArrayList<Uri> mStreams;

        public IntentReader(@NonNull Activity r3) {
            this((Context) Preconditions.checkNotNull(r3), r3.getIntent());
        }

        @NonNull
        @Deprecated
        public static IntentReader from(@NonNull Activity r3) {
            return new IntentReader(r3);
        }

        @Nullable
        public ComponentName getCallingActivity() {
            return this.mCallingActivity;
        }

        @Nullable
        public Drawable getCallingActivityIcon() {
            if (this.mCallingActivity != null) goto L5;
            return null;
        L5:
            PackageManager r3 = this.mContext.getPackageManager();
            return r3.getActivityIcon(this.mCallingActivity);
        L8:
            e = move-exception;
            Log.e(TAG, "Could not retrieve icon for calling activity", e);
            return null;
        }

        @Nullable
        public Drawable getCallingApplicationIcon() {
            if (this.mCallingPackage != null) goto L5;
            return null;
        L5:
            PackageManager r3 = this.mContext.getPackageManager();
            return r3.getApplicationIcon(this.mCallingPackage);
        L8:
            e = move-exception;
            Log.e(TAG, "Could not retrieve icon for calling application", e);
            return null;
        }

        @Nullable
        public CharSequence getCallingApplicationLabel() {
            if (this.mCallingPackage != null) goto L5;
            return null;
        L5:
            PackageManager r3 = this.mContext.getPackageManager();
            return r3.getApplicationLabel(r3.getApplicationInfo(this.mCallingPackage, 0));
        L8:
            e = move-exception;
            Log.e(TAG, "Could not retrieve label for calling application", e);
            return null;
        }

        @Nullable
        public String getCallingPackage() {
            return this.mCallingPackage;
        }

        @Nullable
        public String[] getEmailBcc() {
            return this.mIntent.getStringArrayExtra("android.intent.extra.BCC");
        }

        @Nullable
        public String[] getEmailCc() {
            return this.mIntent.getStringArrayExtra("android.intent.extra.CC");
        }

        @Nullable
        public String[] getEmailTo() {
            return this.mIntent.getStringArrayExtra("android.intent.extra.EMAIL");
        }

        @Nullable
        public String getHtmlText() {
            String r3 = this.mIntent.getStringExtra(IntentCompat.EXTRA_HTML_TEXT);
            if (r3 != null) goto L11;
            CharSequence r4 = getText();
            if ((r4 instanceof Spanned) == true) goto L7;
            if (r4 != null) goto L10;
            return r3;
        L10:
            return Html.escapeHtml(r4);
        L7:
            return Html.toHtml((Spanned) r4);
        L11:
            return r3;
        }

        @Nullable
        public Uri getStream() {
            return (Uri) this.mIntent.getParcelableExtra("android.intent.extra.STREAM");
        }

        public int getStreamCount() {
            if (this.mStreams == null) goto L5;
        L7:
            ArrayList<Uri> r3 = this.mStreams;
            if (r3 == null) goto L12;
            return r3.size();
        L12:
            return this.mIntent.hasExtra("android.intent.extra.STREAM") ? 1 : 0;
        L5:
            if (isMultipleShare() == false) goto L7;
            this.mStreams = this.mIntent.getParcelableArrayListExtra("android.intent.extra.STREAM");
            goto L7
        }

        @Nullable
        public String getSubject() {
            return this.mIntent.getStringExtra("android.intent.extra.SUBJECT");
        }

        @Nullable
        public CharSequence getText() {
            return this.mIntent.getCharSequenceExtra("android.intent.extra.TEXT");
        }

        @Nullable
        public String getType() {
            return this.mIntent.getType();
        }

        public boolean isMultipleShare() {
            return "android.intent.action.SEND_MULTIPLE".equals(this.mIntent.getAction());
        }

        public boolean isShareIntent() {
            String r3 = this.mIntent.getAction();
            if ("android.intent.action.SEND".equals(r3) == false) goto L5;
            return true;
        L5:
            if ("android.intent.action.SEND_MULTIPLE".equals(r3) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public boolean isSingleShare() {
            return "android.intent.action.SEND".equals(this.mIntent.getAction());
        }

        public IntentReader(@NonNull Context r3, @NonNull Intent r4) {
            this.mContext = (Context) Preconditions.checkNotNull(r3);
            this.mIntent = (Intent) Preconditions.checkNotNull(r4);
            this.mCallingPackage = ShareCompat.getCallingPackage(r4);
            this.mCallingActivity = ShareCompat.getCallingActivity(r4);
        }

        @Nullable
        public Uri getStream(int r4) {
            if (this.mStreams == null) goto L5;
        L7:
            ArrayList<Uri> r3 = this.mStreams;
            if (r3 != null) goto L10;
            if (r4 != 0) goto L15;
            return (Uri) this.mIntent.getParcelableExtra("android.intent.extra.STREAM");
        L15:
            throw new IndexOutOfBoundsException("Stream items available: " + getStreamCount() + " index requested: " + r4);
        L10:
            return r3.get(r4);
        L5:
            if (isMultipleShare() == false) goto L7;
            this.mStreams = this.mIntent.getParcelableArrayListExtra("android.intent.extra.STREAM");
            goto L7
        }
    }

    private ShareCompat() {
    }

    @Deprecated
    public static void configureMenuItem(@NonNull MenuItem r3, @NonNull IntentBuilder r4) {
        ActionProvider r5 = r3.getActionProvider();
        if ((r5 instanceof ShareActionProvider) == true) goto L5;
        ShareActionProvider r6 = new ShareActionProvider(r4.getContext());
    L6:
        r6.setShareHistoryFileName(HISTORY_FILENAME_PREFIX + r4.getContext().getClass().getName());
        r6.setShareIntent(r4.getIntent());
        r3.setActionProvider(r6);
        return;
    L5:
        r6 = (ShareActionProvider) r5;
        goto L6
    }

    @Nullable
    public static ComponentName getCallingActivity(@NonNull Activity r3) {
        Intent r4 = r3.getIntent();
        ComponentName r5 = r3.getCallingActivity();
        if (r5 == null) goto L5;
        return r5;
    L5:
        return getCallingActivity(r4);
    }

    @Nullable
    public static String getCallingPackage(@NonNull Activity r3) {
        Intent r4 = r3.getIntent();
        String r5 = r3.getCallingPackage();
        if (r5 != null) goto L7;
        if (r4 != null) goto L6;
        return r5;
    L6:
        return getCallingPackage(r4);
    L7:
        return r5;
    }

    static void migrateExtraStreamToClipData(@NonNull Intent r7, @NonNull ArrayList<Uri> r8) {
        ClipData r3 = new ClipData(null, new String[]{r7.getType()}, new ClipData.Item(r7.getCharSequenceExtra("android.intent.extra.TEXT"), r7.getStringExtra(IntentCompat.EXTRA_HTML_TEXT), null, r8.get(0)));
        int r4 = r8.size();
        int r5 = 1;
    L3:
        if (r5 >= r4) goto L5;
        r3.addItem(new ClipData.Item(r8.get(r5)));
        r5 = r5 + 1;
        goto L3
    L5:
        r7.setClipData(r3);
        r7.addFlags(1);
    }

    @Nullable
    static ComponentName getCallingActivity(@NonNull Intent r3) {
        ComponentName r4 = (ComponentName) r3.getParcelableExtra(EXTRA_CALLING_ACTIVITY);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return (ComponentName) r3.getParcelableExtra(EXTRA_CALLING_ACTIVITY_INTEROP);
    }

    @Nullable
    static String getCallingPackage(@NonNull Intent r3) {
        String r4 = r3.getStringExtra(EXTRA_CALLING_PACKAGE);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return r3.getStringExtra(EXTRA_CALLING_PACKAGE_INTEROP);
    }

    @Deprecated
    public static void configureMenuItem(@NonNull Menu r3, @IdRes int r4, @NonNull IntentBuilder r5) {
        MenuItem r6 = r3.findItem(r4);
        if (r6 == null) goto L7;
        configureMenuItem(r6, r5);
        return;
    L7:
        throw new IllegalArgumentException("Could not find menu item with id " + r4 + " in the supplied menu");
    }
}
