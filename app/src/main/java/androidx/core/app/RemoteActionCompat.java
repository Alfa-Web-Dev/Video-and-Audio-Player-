package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.Preconditions;
import androidx.versionedparcelable.VersionedParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteActionCompat implements VersionedParcelable {

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public PendingIntent mActionIntent;

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public CharSequence mContentDescription;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean mEnabled;

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public IconCompat mIcon;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean mShouldShowIcon;

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public CharSequence mTitle;

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static RemoteAction createRemoteAction(Icon r3, CharSequence r4, CharSequence r5, PendingIntent r6) {
            return new RemoteAction(r3, r4, r5, r6);
        }

        static PendingIntent getActionIntent(RemoteAction r3) {
            return r3.getActionIntent();
        }

        static CharSequence getContentDescription(RemoteAction r3) {
            return r3.getContentDescription();
        }

        static Icon getIcon(RemoteAction r3) {
            return r3.getIcon();
        }

        static CharSequence getTitle(RemoteAction r3) {
            return r3.getTitle();
        }

        static boolean isEnabled(RemoteAction r3) {
            return r3.isEnabled();
        }

        static void setEnabled(RemoteAction r3, boolean r4) {
            r3.setEnabled(r4);
        }
    }

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static void setShouldShowIcon(RemoteAction r3, boolean r4) {
            r3.setShouldShowIcon(r4);
        }

        static boolean shouldShowIcon(RemoteAction r3) {
            return r3.shouldShowIcon();
        }
    }

    public RemoteActionCompat(@NonNull IconCompat r3, @NonNull CharSequence r4, @NonNull CharSequence r5, @NonNull PendingIntent r6) {
        this.mIcon = (IconCompat) Preconditions.checkNotNull(r3);
        this.mTitle = (CharSequence) Preconditions.checkNotNull(r4);
        this.mContentDescription = (CharSequence) Preconditions.checkNotNull(r5);
        this.mActionIntent = (PendingIntent) Preconditions.checkNotNull(r6);
        this.mEnabled = true;
        this.mShouldShowIcon = true;
    }

    @NonNull
    @RequiresApi(26)
    public static RemoteActionCompat createFromRemoteAction(@NonNull RemoteAction r5) {
        Preconditions.checkNotNull(r5);
        RemoteActionCompat r3 = new RemoteActionCompat(IconCompat.createFromIcon(Api26Impl.getIcon(r5)), Api26Impl.getTitle(r5), Api26Impl.getContentDescription(r5), Api26Impl.getActionIntent(r5));
        r3.setEnabled(Api26Impl.isEnabled(r5));
        if (Build.VERSION.SDK_INT < 28) goto L5;
        r3.setShouldShowIcon(Api28Impl.shouldShowIcon(r5));
    L5:
        return r3;
    }

    @NonNull
    public PendingIntent getActionIntent() {
        return this.mActionIntent;
    }

    @NonNull
    public CharSequence getContentDescription() {
        return this.mContentDescription;
    }

    @NonNull
    public IconCompat getIcon() {
        return this.mIcon;
    }

    @NonNull
    public CharSequence getTitle() {
        return this.mTitle;
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public void setEnabled(boolean r3) {
        this.mEnabled = r3;
    }

    public void setShouldShowIcon(boolean r3) {
        this.mShouldShowIcon = r3;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public boolean shouldShowIcon() {
        return this.mShouldShowIcon;
    }

    @NonNull
    @RequiresApi(26)
    public RemoteAction toRemoteAction() {
        RemoteAction r3 = Api26Impl.createRemoteAction(this.mIcon.toIcon(), this.mTitle, this.mContentDescription, this.mActionIntent);
        Api26Impl.setEnabled(r3, isEnabled());
        if (Build.VERSION.SDK_INT < 28) goto L5;
        Api28Impl.setShouldShowIcon(r3, shouldShowIcon());
    L5:
        return r3;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public RemoteActionCompat() {
    }

    public RemoteActionCompat(@NonNull RemoteActionCompat r3) {
        Preconditions.checkNotNull(r3);
        this.mIcon = r3.mIcon;
        this.mTitle = r3.mTitle;
        this.mContentDescription = r3.mContentDescription;
        this.mActionIntent = r3.mActionIntent;
        this.mEnabled = r3.mEnabled;
        this.mShouldShowIcon = r3.mShouldShowIcon;
    }
}
