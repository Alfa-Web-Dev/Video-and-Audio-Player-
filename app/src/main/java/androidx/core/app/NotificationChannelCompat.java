package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public class NotificationChannelCompat {
    public static final String DEFAULT_CHANNEL_ID = "miscellaneous";
    private static final int DEFAULT_LIGHT_COLOR = 0;
    private static final boolean DEFAULT_SHOW_BADGE = true;
    AudioAttributes mAudioAttributes;
    private boolean mBypassDnd;
    private boolean mCanBubble;
    String mConversationId;
    String mDescription;
    String mGroupId;

    @NonNull
    final String mId;
    int mImportance;
    private boolean mImportantConversation;
    int mLightColor;
    boolean mLights;
    private int mLockscreenVisibility;
    CharSequence mName;
    String mParentId;
    boolean mShowBadge;
    Uri mSound;
    boolean mVibrationEnabled;
    long[] mVibrationPattern;

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static boolean canBypassDnd(NotificationChannel r3) {
            return r3.canBypassDnd();
        }

        static boolean canShowBadge(NotificationChannel r3) {
            return r3.canShowBadge();
        }

        static NotificationChannel createNotificationChannel(String r3, CharSequence r4, int r5) {
            return new NotificationChannel(r3, r4, r5);
        }

        static void enableLights(NotificationChannel r3, boolean r4) {
            r3.enableLights(r4);
        }

        static void enableVibration(NotificationChannel r3, boolean r4) {
            r3.enableVibration(r4);
        }

        static AudioAttributes getAudioAttributes(NotificationChannel r3) {
            return r3.getAudioAttributes();
        }

        static String getDescription(NotificationChannel r3) {
            return r3.getDescription();
        }

        static String getGroup(NotificationChannel r3) {
            return r3.getGroup();
        }

        static String getId(NotificationChannel r3) {
            return r3.getId();
        }

        static int getImportance(NotificationChannel r3) {
            return r3.getImportance();
        }

        static int getLightColor(NotificationChannel r3) {
            return r3.getLightColor();
        }

        static int getLockscreenVisibility(NotificationChannel r3) {
            return r3.getLockscreenVisibility();
        }

        static CharSequence getName(NotificationChannel r3) {
            return r3.getName();
        }

        static Uri getSound(NotificationChannel r3) {
            return r3.getSound();
        }

        static long[] getVibrationPattern(NotificationChannel r3) {
            return r3.getVibrationPattern();
        }

        static void setDescription(NotificationChannel r3, String r4) {
            r3.setDescription(r4);
        }

        static void setGroup(NotificationChannel r3, String r4) {
            r3.setGroup(r4);
        }

        static void setLightColor(NotificationChannel r3, int r4) {
            r3.setLightColor(r4);
        }

        static void setShowBadge(NotificationChannel r3, boolean r4) {
            r3.setShowBadge(r4);
        }

        static void setSound(NotificationChannel r3, Uri r4, AudioAttributes r5) {
            r3.setSound(r4, r5);
        }

        static void setVibrationPattern(NotificationChannel r3, long[] r4) {
            r3.setVibrationPattern(r4);
        }

        static boolean shouldShowLights(NotificationChannel r3) {
            return r3.shouldShowLights();
        }

        static boolean shouldVibrate(NotificationChannel r3) {
            return r3.shouldVibrate();
        }
    }

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        static boolean canBubble(NotificationChannel r3) {
            return r3.canBubble();
        }
    }

    @RequiresApi(30)
    static class Api30Impl {
        private Api30Impl() {
        }

        static String getConversationId(NotificationChannel r3) {
            return r3.getConversationId();
        }

        static String getParentChannelId(NotificationChannel r3) {
            return r3.getParentChannelId();
        }

        static boolean isImportantConversation(NotificationChannel r3) {
            return r3.isImportantConversation();
        }

        static void setConversationId(NotificationChannel r3, String r4, String r5) {
            r3.setConversationId(r4, r5);
        }
    }

    public static class Builder {
        private final NotificationChannelCompat mChannel;

        public Builder(@NonNull String r3, int r4) {
            this.mChannel = new NotificationChannelCompat(r3, r4);
        }

        @NonNull
        public NotificationChannelCompat build() {
            return this.mChannel;
        }

        @NonNull
        public Builder setConversationId(@NonNull String r3, @NonNull String r4) {
            if (Build.VERSION.SDK_INT < 30) goto L5;
            NotificationChannelCompat r5 = this.mChannel;
            r5.mParentId = r3;
            r5.mConversationId = r4;
        L5:
            return this;
        }

        @NonNull
        public Builder setDescription(@Nullable String r3) {
            this.mChannel.mDescription = r3;
            return this;
        }

        @NonNull
        public Builder setGroup(@Nullable String r3) {
            this.mChannel.mGroupId = r3;
            return this;
        }

        @NonNull
        public Builder setImportance(int r3) {
            this.mChannel.mImportance = r3;
            return this;
        }

        @NonNull
        public Builder setLightColor(int r3) {
            this.mChannel.mLightColor = r3;
            return this;
        }

        @NonNull
        public Builder setLightsEnabled(boolean r3) {
            this.mChannel.mLights = r3;
            return this;
        }

        @NonNull
        public Builder setName(@Nullable CharSequence r3) {
            this.mChannel.mName = r3;
            return this;
        }

        @NonNull
        public Builder setShowBadge(boolean r3) {
            this.mChannel.mShowBadge = r3;
            return this;
        }

        @NonNull
        public Builder setSound(@Nullable Uri r3, @Nullable AudioAttributes r4) {
            NotificationChannelCompat r5 = this.mChannel;
            r5.mSound = r3;
            r5.mAudioAttributes = r4;
            return this;
        }

        @NonNull
        public Builder setVibrationEnabled(boolean r3) {
            this.mChannel.mVibrationEnabled = r3;
            return this;
        }

        @NonNull
        public Builder setVibrationPattern(@Nullable long[] r3) {
            NotificationChannelCompat r4 = this.mChannel;
            if (r3 != null) goto L5;
        L7:
            boolean r5 = false;
        L8:
            r4.mVibrationEnabled = r5;
            r4.mVibrationPattern = r3;
            return this;
        L5:
            if (r3.length <= 0) goto L7;
            r5 = true;
            goto L8
        }
    }

    NotificationChannelCompat(@NonNull String r3, int r4) {
        this.mShowBadge = true;
        this.mSound = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.mLightColor = 0;
        this.mId = (String) Preconditions.checkNotNull(r3);
        this.mImportance = r4;
        this.mAudioAttributes = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }

    public boolean canBubble() {
        return this.mCanBubble;
    }

    public boolean canBypassDnd() {
        return this.mBypassDnd;
    }

    public boolean canShowBadge() {
        return this.mShowBadge;
    }

    @Nullable
    public AudioAttributes getAudioAttributes() {
        return this.mAudioAttributes;
    }

    @Nullable
    public String getConversationId() {
        return this.mConversationId;
    }

    @Nullable
    public String getDescription() {
        return this.mDescription;
    }

    @Nullable
    public String getGroup() {
        return this.mGroupId;
    }

    @NonNull
    public String getId() {
        return this.mId;
    }

    public int getImportance() {
        return this.mImportance;
    }

    public int getLightColor() {
        return this.mLightColor;
    }

    public int getLockscreenVisibility() {
        return this.mLockscreenVisibility;
    }

    @Nullable
    public CharSequence getName() {
        return this.mName;
    }

    NotificationChannel getNotificationChannel() {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 >= 26) goto L6;
        return null;
    L6:
        NotificationChannel r4 = Api26Impl.createNotificationChannel(this.mId, this.mName, this.mImportance);
        Api26Impl.setDescription(r4, this.mDescription);
        Api26Impl.setGroup(r4, this.mGroupId);
        Api26Impl.setShowBadge(r4, this.mShowBadge);
        Api26Impl.setSound(r4, this.mSound, this.mAudioAttributes);
        Api26Impl.enableLights(r4, this.mLights);
        Api26Impl.setLightColor(r4, this.mLightColor);
        Api26Impl.setVibrationPattern(r4, this.mVibrationPattern);
        Api26Impl.enableVibration(r4, this.mVibrationEnabled);
        if (r3 < 30) goto L13;
        String r5 = this.mParentId;
        if (r5 == null) goto L13;
        String r6 = this.mConversationId;
        if (r6 == null) goto L13;
        Api30Impl.setConversationId(r4, r5, r6);
    L13:
        return r4;
    }

    @Nullable
    public String getParentChannelId() {
        return this.mParentId;
    }

    @Nullable
    public Uri getSound() {
        return this.mSound;
    }

    @Nullable
    public long[] getVibrationPattern() {
        return this.mVibrationPattern;
    }

    public boolean isImportantConversation() {
        return this.mImportantConversation;
    }

    public boolean shouldShowLights() {
        return this.mLights;
    }

    public boolean shouldVibrate() {
        return this.mVibrationEnabled;
    }

    @NonNull
    public Builder toBuilder() {
        return new Builder(this.mId, this.mImportance).setName(this.mName).setDescription(this.mDescription).setGroup(this.mGroupId).setShowBadge(this.mShowBadge).setSound(this.mSound, this.mAudioAttributes).setLightsEnabled(this.mLights).setLightColor(this.mLightColor).setVibrationEnabled(this.mVibrationEnabled).setVibrationPattern(this.mVibrationPattern).setConversationId(this.mParentId, this.mConversationId);
    }

    @RequiresApi(26)
    NotificationChannelCompat(@NonNull NotificationChannel r4) {
        this(Api26Impl.getId(r4), Api26Impl.getImportance(r4));
        this.mName = Api26Impl.getName(r4);
        this.mDescription = Api26Impl.getDescription(r4);
        this.mGroupId = Api26Impl.getGroup(r4);
        this.mShowBadge = Api26Impl.canShowBadge(r4);
        this.mSound = Api26Impl.getSound(r4);
        this.mAudioAttributes = Api26Impl.getAudioAttributes(r4);
        this.mLights = Api26Impl.shouldShowLights(r4);
        this.mLightColor = Api26Impl.getLightColor(r4);
        this.mVibrationEnabled = Api26Impl.shouldVibrate(r4);
        this.mVibrationPattern = Api26Impl.getVibrationPattern(r4);
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 30) goto L5;
        this.mParentId = Api30Impl.getParentChannelId(r4);
        this.mConversationId = Api30Impl.getConversationId(r4);
    L5:
        this.mBypassDnd = Api26Impl.canBypassDnd(r4);
        this.mLockscreenVisibility = Api26Impl.getLockscreenVisibility(r4);
        if (r3 < 29) goto L8;
        this.mCanBubble = Api29Impl.canBubble(r4);
    L8:
        if (r3 < 30) goto L11;
        this.mImportantConversation = Api30Impl.isImportantConversation(r4);
        return;
    }
}
