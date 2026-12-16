package androidx.core.app;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NotificationChannelGroupCompat {
    private boolean mBlocked;
    private List<NotificationChannelCompat> mChannels;
    String mDescription;
    final String mId;
    CharSequence mName;

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static NotificationChannelGroup createNotificationChannelGroup(String r3, CharSequence r4) {
            return new NotificationChannelGroup(r3, r4);
        }

        static List<NotificationChannel> getChannels(NotificationChannelGroup r3) {
            return r3.getChannels();
        }

        static String getGroup(NotificationChannel r3) {
            return r3.getGroup();
        }

        static String getId(NotificationChannelGroup r3) {
            return r3.getId();
        }

        static CharSequence getName(NotificationChannelGroup r3) {
            return r3.getName();
        }
    }

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static String getDescription(NotificationChannelGroup r3) {
            return r3.getDescription();
        }

        static boolean isBlocked(NotificationChannelGroup r3) {
            return r3.isBlocked();
        }

        static void setDescription(NotificationChannelGroup r3, String r4) {
            r3.setDescription(r4);
        }
    }

    public static class Builder {
        final NotificationChannelGroupCompat mGroup;

        public Builder(@NonNull String r3) {
            this.mGroup = new NotificationChannelGroupCompat(r3);
        }

        @NonNull
        public NotificationChannelGroupCompat build() {
            return this.mGroup;
        }

        @NonNull
        public Builder setDescription(@Nullable String r3) {
            this.mGroup.mDescription = r3;
            return this;
        }

        @NonNull
        public Builder setName(@Nullable CharSequence r3) {
            this.mGroup.mName = r3;
            return this;
        }
    }

    NotificationChannelGroupCompat(@NonNull String r3) {
        this.mChannels = Collections.EMPTY_LIST;
        this.mId = (String) Preconditions.checkNotNull(r3);
    }

    @RequiresApi(26)
    private List<NotificationChannelCompat> getChannelsCompat(List<NotificationChannel> r5) {
        ArrayList r3 = new ArrayList();
        Iterator<NotificationChannel> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        NotificationChannel r4 = i.a(r6.next());
        if (this.mId.equals(Api26Impl.getGroup(r4)) == false) goto L4;
        r3.add(new NotificationChannelCompat(r4));
        goto L4
    L8:
        return r3;
    }

    @NonNull
    public List<NotificationChannelCompat> getChannels() {
        return this.mChannels;
    }

    @Nullable
    public String getDescription() {
        return this.mDescription;
    }

    @NonNull
    public String getId() {
        return this.mId;
    }

    @Nullable
    public CharSequence getName() {
        return this.mName;
    }

    NotificationChannelGroup getNotificationChannelGroup() {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 >= 26) goto L6;
        return null;
    L6:
        NotificationChannelGroup r4 = Api26Impl.createNotificationChannelGroup(this.mId, this.mName);
        if (r3 < 28) goto L9;
        Api28Impl.setDescription(r4, this.mDescription);
    L9:
        return r4;
    }

    public boolean isBlocked() {
        return this.mBlocked;
    }

    @NonNull
    public Builder toBuilder() {
        return new Builder(this.mId).setName(this.mName).setDescription(this.mDescription);
    }

    @RequiresApi(28)
    NotificationChannelGroupCompat(@NonNull NotificationChannelGroup r3) {
        this(r3, Collections.EMPTY_LIST);
    }

    @RequiresApi(26)
    NotificationChannelGroupCompat(@NonNull NotificationChannelGroup r4, @NonNull List<NotificationChannel> r5) {
        this(Api26Impl.getId(r4));
        this.mName = Api26Impl.getName(r4);
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 28) goto L5;
        this.mDescription = Api28Impl.getDescription(r4);
    L5:
        if (r3 < 28) goto L8;
        this.mBlocked = Api28Impl.isBlocked(r4);
        this.mChannels = getChannelsCompat(Api26Impl.getChannels(r4));
        return;
    L8:
        this.mChannels = getChannelsCompat(r5);
    }
}
