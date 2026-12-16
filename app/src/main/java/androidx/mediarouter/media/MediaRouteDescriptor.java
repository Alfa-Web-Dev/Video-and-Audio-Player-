package androidx.mediarouter.media;

import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaRouteDescriptor {
    static final String IS_DYNAMIC_GROUP_ROUTE = "isDynamicGroupRoute";
    static final String KEY_CAN_DISCONNECT = "canDisconnect";
    static final String KEY_CONNECTING = "connecting";
    static final String KEY_CONNECTION_STATE = "connectionState";
    static final String KEY_CONTROL_FILTERS = "controlFilters";
    static final String KEY_DESCRIPTION = "status";
    static final String KEY_DEVICE_TYPE = "deviceType";
    static final String KEY_ENABLED = "enabled";
    static final String KEY_EXTRAS = "extras";
    static final String KEY_GROUP_MEMBER_IDS = "groupMemberIds";
    static final String KEY_ICON_URI = "iconUri";
    static final String KEY_ID = "id";
    static final String KEY_MAX_CLIENT_VERSION = "maxClientVersion";
    static final String KEY_MIN_CLIENT_VERSION = "minClientVersion";
    static final String KEY_NAME = "name";
    static final String KEY_PLAYBACK_STREAM = "playbackStream";
    static final String KEY_PLAYBACK_TYPE = "playbackType";
    static final String KEY_PRESENTATION_DISPLAY_ID = "presentationDisplayId";
    static final String KEY_SETTINGS_INTENT = "settingsIntent";
    static final String KEY_VOLUME = "volume";
    static final String KEY_VOLUME_HANDLING = "volumeHandling";
    static final String KEY_VOLUME_MAX = "volumeMax";
    final Bundle mBundle;
    List<IntentFilter> mControlFilters;
    List<String> mGroupMemberIds;

    public static final class Builder {
        private final Bundle mBundle;
        private ArrayList<IntentFilter> mControlFilters;
        private ArrayList<String> mGroupMemberIds;

        public Builder(@NonNull String r3, @NonNull String r4) {
            this.mBundle = new Bundle();
            setId(r3);
            setName(r4);
        }

        @NonNull
        public Builder addControlFilter(@NonNull IntentFilter r3) {
            if (r3 == null) goto L11;
            if (this.mControlFilters != null) goto L7;
            this.mControlFilters = new ArrayList();
        L7:
            if (this.mControlFilters.contains(r3) == true) goto L9;
            this.mControlFilters.add(r3);
        L9:
            return this;
        L11:
            throw new IllegalArgumentException("filter must not be null");
        }

        @NonNull
        public Builder addControlFilters(@NonNull Collection<IntentFilter> r3) {
            if (r3 == null) goto L13;
            if (r3.isEmpty() == true) goto L11;
            Iterator<IntentFilter> r4 = r3.iterator();
        L7:
            if (r4.hasNext() == false) goto L11;
            IntentFilter r5 = r4.next();
            if (r5 == null) goto L7;
            addControlFilter(r5);
        L11:
            return this;
        L13:
            throw new IllegalArgumentException("filters must not be null");
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Builder addGroupMemberId(@NonNull String r3) {
            if (TextUtils.isEmpty(r3) == true) goto L12;
            if (this.mGroupMemberIds != null) goto L8;
            this.mGroupMemberIds = new ArrayList();
        L8:
            if (this.mGroupMemberIds.contains(r3) == true) goto L10;
            this.mGroupMemberIds.add(r3);
        L10:
            return this;
        L12:
            throw new IllegalArgumentException("groupMemberId must not be empty");
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Builder addGroupMemberIds(@NonNull Collection<String> r3) {
            if (r3 == null) goto L11;
            if (r3.isEmpty() == true) goto L9;
            Iterator<String> r4 = r3.iterator();
        L7:
            if (r4.hasNext() == false) goto L9;
            addGroupMemberId(r4.next());
        L9:
            return this;
        L11:
            throw new IllegalArgumentException("groupMemberIds must not be null");
        }

        @NonNull
        public MediaRouteDescriptor build() {
            ArrayList<IntentFilter> r3 = this.mControlFilters;
            if (r3 == null) goto L5;
            this.mBundle.putParcelableArrayList(MediaRouteDescriptor.KEY_CONTROL_FILTERS, r3);
        L5:
            ArrayList<String> r4 = this.mGroupMemberIds;
            if (r4 == null) goto L9;
            this.mBundle.putStringArrayList(MediaRouteDescriptor.KEY_GROUP_MEMBER_IDS, r4);
        L9:
            return new MediaRouteDescriptor(this.mBundle);
        }

        @NonNull
        public Builder clearControlFilters() {
            ArrayList<IntentFilter> r3 = this.mControlFilters;
            if (r3 == null) goto L5;
            r3.clear();
        L5:
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Builder clearGroupMemberIds() {
            ArrayList<String> r3 = this.mGroupMemberIds;
            if (r3 == null) goto L5;
            r3.clear();
        L5:
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Builder removeGroupMemberId(@NonNull String r3) {
            if (TextUtils.isEmpty(r3) == true) goto L9;
            ArrayList<String> r4 = this.mGroupMemberIds;
            if (r4 == null) goto L7;
            r4.remove(r3);
        L7:
            return this;
        L9:
            throw new IllegalArgumentException("memberRouteId must not be empty");
        }

        @NonNull
        public Builder setCanDisconnect(boolean r3) {
            this.mBundle.putBoolean(MediaRouteDescriptor.KEY_CAN_DISCONNECT, r3);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setConnecting(boolean r3) {
            this.mBundle.putBoolean(MediaRouteDescriptor.KEY_CONNECTING, r3);
            return this;
        }

        @NonNull
        public Builder setConnectionState(int r3) {
            this.mBundle.putInt(MediaRouteDescriptor.KEY_CONNECTION_STATE, r3);
            return this;
        }

        @NonNull
        public Builder setDescription(@Nullable String r3) {
            this.mBundle.putString("status", r3);
            return this;
        }

        @NonNull
        public Builder setDeviceType(int r3) {
            this.mBundle.putInt(MediaRouteDescriptor.KEY_DEVICE_TYPE, r3);
            return this;
        }

        @NonNull
        public Builder setEnabled(boolean r3) {
            this.mBundle.putBoolean(MediaRouteDescriptor.KEY_ENABLED, r3);
            return this;
        }

        @NonNull
        public Builder setExtras(@Nullable Bundle r4) {
            if (r4 != null) goto L6;
            this.mBundle.putBundle("extras", null);
            return this;
        L6:
            this.mBundle.putBundle("extras", new Bundle(r4));
            return this;
        }

        @NonNull
        public Builder setIconUri(@NonNull Uri r3) {
            if (r3 == null) goto L6;
            this.mBundle.putString(MediaRouteDescriptor.KEY_ICON_URI, r3.toString());
            return this;
        L6:
            throw new IllegalArgumentException("iconUri must not be null");
        }

        @NonNull
        public Builder setId(@NonNull String r3) {
            if (r3 == null) goto L6;
            this.mBundle.putString("id", r3);
            return this;
        L6:
            throw new NullPointerException("id must not be null");
        }

        @NonNull
        public Builder setIsDynamicGroupRoute(boolean r3) {
            this.mBundle.putBoolean(MediaRouteDescriptor.IS_DYNAMIC_GROUP_ROUTE, r3);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Builder setMaxClientVersion(int r3) {
            this.mBundle.putInt(MediaRouteDescriptor.KEY_MAX_CLIENT_VERSION, r3);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Builder setMinClientVersion(int r3) {
            this.mBundle.putInt(MediaRouteDescriptor.KEY_MIN_CLIENT_VERSION, r3);
            return this;
        }

        @NonNull
        public Builder setName(@NonNull String r3) {
            if (r3 == null) goto L6;
            this.mBundle.putString("name", r3);
            return this;
        L6:
            throw new NullPointerException("name must not be null");
        }

        @NonNull
        public Builder setPlaybackStream(int r3) {
            this.mBundle.putInt(MediaRouteDescriptor.KEY_PLAYBACK_STREAM, r3);
            return this;
        }

        @NonNull
        public Builder setPlaybackType(int r3) {
            this.mBundle.putInt(MediaRouteDescriptor.KEY_PLAYBACK_TYPE, r3);
            return this;
        }

        @NonNull
        public Builder setPresentationDisplayId(int r3) {
            this.mBundle.putInt(MediaRouteDescriptor.KEY_PRESENTATION_DISPLAY_ID, r3);
            return this;
        }

        @NonNull
        public Builder setSettingsActivity(@Nullable IntentSender r3) {
            this.mBundle.putParcelable(MediaRouteDescriptor.KEY_SETTINGS_INTENT, r3);
            return this;
        }

        @NonNull
        public Builder setVolume(int r3) {
            this.mBundle.putInt("volume", r3);
            return this;
        }

        @NonNull
        public Builder setVolumeHandling(int r3) {
            this.mBundle.putInt(MediaRouteDescriptor.KEY_VOLUME_HANDLING, r3);
            return this;
        }

        @NonNull
        public Builder setVolumeMax(int r3) {
            this.mBundle.putInt(MediaRouteDescriptor.KEY_VOLUME_MAX, r3);
            return this;
        }

        public Builder(@NonNull MediaRouteDescriptor r3) {
            if (r3 == null) goto L12;
            this.mBundle = new Bundle(r3.mBundle);
            if (r3.getGroupMemberIds().isEmpty() == true) goto L8;
            this.mGroupMemberIds = new ArrayList(r3.getGroupMemberIds());
        L8:
            if (r3.getControlFilters().isEmpty() == true) goto L13;
            this.mControlFilters = new ArrayList(r3.mControlFilters);
            return;
        L13:
            return;
        L12:
            throw new IllegalArgumentException("descriptor must not be null");
        }
    }

    MediaRouteDescriptor(Bundle r3) {
        this.mBundle = r3;
    }

    @Nullable
    public static MediaRouteDescriptor fromBundle(@Nullable Bundle r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return new MediaRouteDescriptor(r3);
    }

    @NonNull
    public Bundle asBundle() {
        return this.mBundle;
    }

    public boolean canDisconnectAndKeepPlaying() {
        return this.mBundle.getBoolean(KEY_CAN_DISCONNECT, false);
    }

    void ensureControlFilters() {
        if (this.mControlFilters != null) goto L8;
        ArrayList r3 = this.mBundle.getParcelableArrayList(KEY_CONTROL_FILTERS);
        this.mControlFilters = r3;
        if (r3 != null) goto L9;
        this.mControlFilters = Collections.EMPTY_LIST;
        return;
    L9:
        return;
    }

    void ensureGroupMemberIds() {
        if (this.mGroupMemberIds != null) goto L8;
        ArrayList<String> r3 = this.mBundle.getStringArrayList(KEY_GROUP_MEMBER_IDS);
        this.mGroupMemberIds = r3;
        if (r3 != null) goto L9;
        this.mGroupMemberIds = Collections.EMPTY_LIST;
        return;
    L9:
        return;
    }

    public int getConnectionState() {
        return this.mBundle.getInt(KEY_CONNECTION_STATE, 0);
    }

    @NonNull
    public List<IntentFilter> getControlFilters() {
        ensureControlFilters();
        return this.mControlFilters;
    }

    @Nullable
    public String getDescription() {
        return this.mBundle.getString("status");
    }

    public int getDeviceType() {
        return this.mBundle.getInt(KEY_DEVICE_TYPE);
    }

    @Nullable
    public Bundle getExtras() {
        return this.mBundle.getBundle("extras");
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public List<String> getGroupMemberIds() {
        ensureGroupMemberIds();
        return this.mGroupMemberIds;
    }

    @Nullable
    public Uri getIconUri() {
        String r3 = this.mBundle.getString(KEY_ICON_URI);
        if (r3 != null) goto L7;
        return null;
    L7:
        return Uri.parse(r3);
    }

    @NonNull
    public String getId() {
        return this.mBundle.getString("id");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int getMaxClientVersion() {
        return this.mBundle.getInt(KEY_MAX_CLIENT_VERSION, Integer.MAX_VALUE);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int getMinClientVersion() {
        return this.mBundle.getInt(KEY_MIN_CLIENT_VERSION, 1);
    }

    @NonNull
    public String getName() {
        return this.mBundle.getString("name");
    }

    public int getPlaybackStream() {
        return this.mBundle.getInt(KEY_PLAYBACK_STREAM, -1);
    }

    public int getPlaybackType() {
        return this.mBundle.getInt(KEY_PLAYBACK_TYPE, 1);
    }

    public int getPresentationDisplayId() {
        return this.mBundle.getInt(KEY_PRESENTATION_DISPLAY_ID, -1);
    }

    @Nullable
    public IntentSender getSettingsActivity() {
        return (IntentSender) this.mBundle.getParcelable(KEY_SETTINGS_INTENT);
    }

    public int getVolume() {
        return this.mBundle.getInt("volume");
    }

    public int getVolumeHandling() {
        return this.mBundle.getInt(KEY_VOLUME_HANDLING, 0);
    }

    public int getVolumeMax() {
        return this.mBundle.getInt(KEY_VOLUME_MAX);
    }

    @Deprecated
    public boolean isConnecting() {
        return this.mBundle.getBoolean(KEY_CONNECTING, false);
    }

    public boolean isDynamicGroupRoute() {
        return this.mBundle.getBoolean(IS_DYNAMIC_GROUP_ROUTE, false);
    }

    public boolean isEnabled() {
        return this.mBundle.getBoolean(KEY_ENABLED, true);
    }

    public boolean isValid() {
        ensureControlFilters();
        if (TextUtils.isEmpty(getId()) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(getName()) == false) goto L7;
        return false;
    L7:
        if (this.mControlFilters.contains(null) == true) goto L14;
        return true;
    L14:
        return false;
    }

    @NonNull
    public String toString() {
        return "MediaRouteDescriptor{ id=" + getId() + ", groupMemberIds=" + getGroupMemberIds() + ", name=" + getName() + ", description=" + getDescription() + ", iconUri=" + getIconUri() + ", isEnabled=" + isEnabled() + ", connectionState=" + getConnectionState() + ", controlFilters=" + Arrays.toString(getControlFilters().toArray()) + ", playbackType=" + getPlaybackType() + ", playbackStream=" + getPlaybackStream() + ", deviceType=" + getDeviceType() + ", volume=" + getVolume() + ", volumeMax=" + getVolumeMax() + ", volumeHandling=" + getVolumeHandling() + ", presentationDisplayId=" + getPresentationDisplayId() + ", extras=" + getExtras() + ", isValid=" + isValid() + ", minClientVersion=" + getMinClientVersion() + ", maxClientVersion=" + getMaxClientVersion() + " }";
    }
}
