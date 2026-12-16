package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.RemoteControlClient;
import android.media.VolumeProvider;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.annotation.DoNotInline;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.BundleCompat;
import androidx.media.MediaSessionManager;
import androidx.media.VolumeProviderCompat;
import androidx.media.session.MediaButtonReceiver;
import androidx.versionedparcelable.ParcelUtils;
import androidx.versionedparcelable.VersionedParcelable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MediaSessionCompat {

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_CAPTIONING_ENABLED = "android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_EXTRAS = "android.support.v4.media.session.action.ARGUMENT_EXTRAS";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_MEDIA_ID = "android.support.v4.media.session.action.ARGUMENT_MEDIA_ID";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_PLAYBACK_SPEED = "android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_QUERY = "android.support.v4.media.session.action.ARGUMENT_QUERY";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_RATING = "android.support.v4.media.session.action.ARGUMENT_RATING";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_REPEAT_MODE = "android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_SHUFFLE_MODE = "android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_URI = "android.support.v4.media.session.action.ARGUMENT_URI";
    public static final String ACTION_FLAG_AS_INAPPROPRIATE = "android.support.v4.media.session.action.FLAG_AS_INAPPROPRIATE";
    public static final String ACTION_FOLLOW = "android.support.v4.media.session.action.FOLLOW";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_PLAY_FROM_URI = "android.support.v4.media.session.action.PLAY_FROM_URI";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_PREPARE = "android.support.v4.media.session.action.PREPARE";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_PREPARE_FROM_MEDIA_ID = "android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_PREPARE_FROM_SEARCH = "android.support.v4.media.session.action.PREPARE_FROM_SEARCH";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_PREPARE_FROM_URI = "android.support.v4.media.session.action.PREPARE_FROM_URI";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_SET_CAPTIONING_ENABLED = "android.support.v4.media.session.action.SET_CAPTIONING_ENABLED";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_SET_PLAYBACK_SPEED = "android.support.v4.media.session.action.SET_PLAYBACK_SPEED";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_SET_RATING = "android.support.v4.media.session.action.SET_RATING";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_SET_REPEAT_MODE = "android.support.v4.media.session.action.SET_REPEAT_MODE";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_SET_SHUFFLE_MODE = "android.support.v4.media.session.action.SET_SHUFFLE_MODE";
    public static final String ACTION_SKIP_AD = "android.support.v4.media.session.action.SKIP_AD";
    public static final String ACTION_UNFOLLOW = "android.support.v4.media.session.action.UNFOLLOW";
    public static final String ARGUMENT_MEDIA_ATTRIBUTE = "android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE";
    public static final String ARGUMENT_MEDIA_ATTRIBUTE_VALUE = "android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE_VALUE";
    private static final String DATA_CALLING_PACKAGE = "data_calling_pkg";
    private static final String DATA_CALLING_PID = "data_calling_pid";
    private static final String DATA_CALLING_UID = "data_calling_uid";
    private static final String DATA_EXTRAS = "data_extras";

    @Deprecated
    public static final int FLAG_HANDLES_MEDIA_BUTTONS = 1;
    public static final int FLAG_HANDLES_QUEUE_COMMANDS = 4;

    @Deprecated
    public static final int FLAG_HANDLES_TRANSPORT_CONTROLS = 2;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String KEY_EXTRA_BINDER = "android.support.v4.media.session.EXTRA_BINDER";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String KEY_SESSION2_TOKEN = "android.support.v4.media.session.SESSION_TOKEN2";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String KEY_TOKEN = "android.support.v4.media.session.TOKEN";
    private static final int MAX_BITMAP_SIZE_IN_DP = 320;
    public static final int MEDIA_ATTRIBUTE_ALBUM = 1;
    public static final int MEDIA_ATTRIBUTE_ARTIST = 0;
    public static final int MEDIA_ATTRIBUTE_PLAYLIST = 2;
    static final String TAG = "MediaSessionCompat";
    static int sMaxBitmapSize;
    private final ArrayList<OnActiveChangeListener> mActiveListeners;
    private final MediaControllerCompat mController;
    private final MediaSessionImpl mImpl;

    public static abstract class Callback {
        final MediaSession.Callback mCallbackFwk;

        @GuardedBy("mLock")
        CallbackHandler mCallbackHandler;
        final Object mLock;
        private boolean mMediaPlayPausePendingOnHandler;

        @GuardedBy("mLock")
        WeakReference<MediaSessionImpl> mSessionImpl;

        private class CallbackHandler extends Handler {
            private static final int MSG_MEDIA_PLAY_PAUSE_KEY_DOUBLE_TAP_TIMEOUT = 1;
            final /* synthetic */ Callback this$0;

            CallbackHandler(Callback r3, Looper r4) {
                this.this$0 = r3;
                super(r4);
            }

            @Override // android.os.Handler
            public void handleMessage(Message r5) {
                if (r5.what != 1) goto L18;
                Object r3 = this.this$0.mLock;
                monitor-enter(r3);
                MediaSessionImpl r4 = this.this$0.mSessionImpl.get();     // Catch: Throwable -> L15
                Callback r6 = this.this$0;     // Catch: Throwable -> L15
                CallbackHandler r7 = r6.mCallbackHandler;     // Catch: Throwable -> L15
                monitor-exit(r3);     // Catch: Throwable -> L15
                if (r4 != null) goto L10;
                return;
            L10:
                if (r6 != r4.getCallback()) goto L22;
                if (r7 == null) goto L23;
                r4.setCurrentControllerInfo((MediaSessionManager.RemoteUserInfo) r5.obj);
                this.this$0.handleMediaPlayPauseIfPendingOnHandler(r4, r7);
                r4.setCurrentControllerInfo(null);
                return;
            L23:
                return;
            L22:
                return;
            L15:
                th = move-exception;
                throw th;
            }
        }

        @RequiresApi(21)
        private class MediaSessionCallbackApi21 extends MediaSession.Callback {
            final /* synthetic */ Callback this$0;

            MediaSessionCallbackApi21(Callback r3) {
                this.this$0 = r3;
            }

            private void clearCurrentControllerInfo(MediaSessionImpl r3) {
                r3.setCurrentControllerInfo(null);
            }

            private MediaSessionImplApi21 getSessionImplIfCallbackIsSet() {
                Object r3 = this.this$0.mLock;
                monitor-enter(r3);
                MediaSessionImplApi21 r4 = (MediaSessionImplApi21) this.this$0.mSessionImpl.get();     // Catch: Throwable -> L12
                monitor-exit(r3);     // Catch: Throwable -> L12
                if (r4 != null) goto L8;
                return null;
            L8:
                if (this.this$0 != r4.getCallback()) goto L17;
                return r4;
            L17:
                return null;
            L12:
                th = move-exception;
                throw th;
            }

            private void setCurrentControllerInfo(MediaSessionImpl r4) {
                if (Build.VERSION.SDK_INT < 28) goto L5;
                return;
            L5:
                String r3 = r4.getCallingPackage();
                if (TextUtils.isEmpty(r3) == false) goto L8;
                r3 = MediaSessionManager.RemoteUserInfo.LEGACY_CONTROLLER;
            L8:
                r4.setCurrentControllerInfo(new MediaSessionManager.RemoteUserInfo(r3, -1, -1));
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCommand(String r6, Bundle r7, ResultReceiver r8) {
                MediaSessionImplApi21 r3 = getSessionImplIfCallbackIsSet();
                if (r3 != null) goto L5;
                return;
            L5:
                MediaSessionCompat.ensureClassLoader(r7);
                setCurrentControllerInfo(r3);
                QueueItem r4 = null;
                IBinder r5 = null;
                r4 = null;
                if (r6.equals(MediaControllerCompat.COMMAND_GET_EXTRA_BINDER) == false) goto L15;
                Bundle r9 = new Bundle();     // Catch: BadParcelableException -> L37
                Token r10 = r3.getSessionToken();     // Catch: BadParcelableException -> L37
                IMediaSession r11 = r10.getExtraBinder();     // Catch: BadParcelableException -> L37
                if (r11 == null) goto L12;
                r5 = r11.asBinder();     // Catch: BadParcelableException -> L37
            L12:
                BundleCompat.putBinder(r9, MediaSessionCompat.KEY_EXTRA_BINDER, r5);     // Catch: BadParcelableException -> L37
                ParcelUtils.putVersionedParcelable(r9, MediaSessionCompat.KEY_SESSION2_TOKEN, r10.getSession2Token());     // Catch: BadParcelableException -> L37
                r8.send(0, r9);     // Catch: BadParcelableException -> L37
            L38:
                clearCurrentControllerInfo(r3);
                return;
            L15:
                if (r6.equals(MediaControllerCompat.COMMAND_ADD_QUEUE_ITEM) == false) goto L19;
                this.this$0.onAddQueueItem((MediaDescriptionCompat) r7.getParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION));     // Catch: BadParcelableException -> L37
                goto L38
            L19:
                if (r6.equals(MediaControllerCompat.COMMAND_ADD_QUEUE_ITEM_AT) == false) goto L22;
                this.this$0.onAddQueueItem((MediaDescriptionCompat) r7.getParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION), r7.getInt(MediaControllerCompat.COMMAND_ARGUMENT_INDEX));     // Catch: BadParcelableException -> L37
                goto L38
            L22:
                if (r6.equals(MediaControllerCompat.COMMAND_REMOVE_QUEUE_ITEM) == false) goto L25;
                this.this$0.onRemoveQueueItem((MediaDescriptionCompat) r7.getParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION));     // Catch: BadParcelableException -> L37
                goto L38
            L25:
                if (r6.equals(MediaControllerCompat.COMMAND_REMOVE_QUEUE_ITEM_AT) == true) goto L27;
                this.this$0.onCommand(r6, r7, r8);     // Catch: BadParcelableException -> L37
                goto L38
            L27:
                if (r3.mQueue == null) goto L38;
                int r12 = r7.getInt(MediaControllerCompat.COMMAND_ARGUMENT_INDEX, -1);     // Catch: BadParcelableException -> L37
                if (r12 >= 0) goto L31;
            L33:
                if (r4 == null) goto L38;
                this.this$0.onRemoveQueueItem(r4.getDescription());     // Catch: BadParcelableException -> L37
                goto L38
            L31:
                if (r12 >= r3.mQueue.size()) goto L33;
                r4 = r3.mQueue.get(r12);     // Catch: BadParcelableException -> L37
            L37:
                Log.e(MediaSessionCompat.TAG, "Could not unparcel the extra data.");
                goto L38
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCustomAction(String r5, Bundle r6) {
                MediaSessionImplApi21 r3 = getSessionImplIfCallbackIsSet();
                if (r3 != null) goto L5;
                return;
            L5:
                MediaSessionCompat.ensureClassLoader(r6);
                setCurrentControllerInfo(r3);
            L39:
                Log.e(MediaSessionCompat.TAG, "Could not unparcel the data.");
            L40:
                clearCurrentControllerInfo(r3);
                return;
            L8:
                if (r5.equals(MediaSessionCompat.ACTION_PLAY_FROM_URI) == false) goto L11;
                Uri r7 = (Uri) r6.getParcelable(MediaSessionCompat.ACTION_ARGUMENT_URI);     // Catch: BadParcelableException -> L39
                Bundle r8 = r6.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);     // Catch: BadParcelableException -> L39
                MediaSessionCompat.ensureClassLoader(r8);     // Catch: BadParcelableException -> L39
                this.this$0.onPlayFromUri(r7, r8);     // Catch: BadParcelableException -> L39
            L42:
                goto L40
            L11:
                if (r5.equals(MediaSessionCompat.ACTION_PREPARE) == false) goto L14;
                this.this$0.onPrepare();     // Catch: BadParcelableException -> L39
                goto L42
            L14:
                if (r5.equals(MediaSessionCompat.ACTION_PREPARE_FROM_MEDIA_ID) == false) goto L17;
                String r9 = r6.getString(MediaSessionCompat.ACTION_ARGUMENT_MEDIA_ID);     // Catch: BadParcelableException -> L39
                Bundle r10 = r6.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);     // Catch: BadParcelableException -> L39
                MediaSessionCompat.ensureClassLoader(r10);     // Catch: BadParcelableException -> L39
                this.this$0.onPrepareFromMediaId(r9, r10);     // Catch: BadParcelableException -> L39
                goto L42
            L17:
                if (r5.equals(MediaSessionCompat.ACTION_PREPARE_FROM_SEARCH) == false) goto L20;
                String r11 = r6.getString(MediaSessionCompat.ACTION_ARGUMENT_QUERY);     // Catch: BadParcelableException -> L39
                Bundle r12 = r6.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);     // Catch: BadParcelableException -> L39
                MediaSessionCompat.ensureClassLoader(r12);     // Catch: BadParcelableException -> L39
                this.this$0.onPrepareFromSearch(r11, r12);     // Catch: BadParcelableException -> L39
                goto L42
            L20:
                if (r5.equals(MediaSessionCompat.ACTION_PREPARE_FROM_URI) == false) goto L23;
                Uri r13 = (Uri) r6.getParcelable(MediaSessionCompat.ACTION_ARGUMENT_URI);     // Catch: BadParcelableException -> L39
                Bundle r14 = r6.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);     // Catch: BadParcelableException -> L39
                MediaSessionCompat.ensureClassLoader(r14);     // Catch: BadParcelableException -> L39
                this.this$0.onPrepareFromUri(r13, r14);     // Catch: BadParcelableException -> L39
                goto L42
            L23:
                if (r5.equals(MediaSessionCompat.ACTION_SET_CAPTIONING_ENABLED) == false) goto L26;
                boolean r15 = r6.getBoolean(MediaSessionCompat.ACTION_ARGUMENT_CAPTIONING_ENABLED);     // Catch: BadParcelableException -> L39
                this.this$0.onSetCaptioningEnabled(r15);     // Catch: BadParcelableException -> L39
                goto L42
            L26:
                if (r5.equals(MediaSessionCompat.ACTION_SET_REPEAT_MODE) == false) goto L29;
                int r16 = r6.getInt(MediaSessionCompat.ACTION_ARGUMENT_REPEAT_MODE);     // Catch: BadParcelableException -> L39
                this.this$0.onSetRepeatMode(r16);     // Catch: BadParcelableException -> L39
                goto L42
            L29:
                if (r5.equals(MediaSessionCompat.ACTION_SET_SHUFFLE_MODE) == false) goto L32;
                int r17 = r6.getInt(MediaSessionCompat.ACTION_ARGUMENT_SHUFFLE_MODE);     // Catch: BadParcelableException -> L39
                this.this$0.onSetShuffleMode(r17);     // Catch: BadParcelableException -> L39
                goto L42
            L32:
                if (r5.equals(MediaSessionCompat.ACTION_SET_RATING) == false) goto L35;
                RatingCompat r18 = (RatingCompat) r6.getParcelable(MediaSessionCompat.ACTION_ARGUMENT_RATING);     // Catch: BadParcelableException -> L39
                Bundle r19 = r6.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);     // Catch: BadParcelableException -> L39
                MediaSessionCompat.ensureClassLoader(r19);     // Catch: BadParcelableException -> L39
                this.this$0.onSetRating(r18, r19);     // Catch: BadParcelableException -> L39
                goto L42
            L35:
                if (r5.equals(MediaSessionCompat.ACTION_SET_PLAYBACK_SPEED) == false) goto L37;
                float r20 = r6.getFloat(MediaSessionCompat.ACTION_ARGUMENT_PLAYBACK_SPEED, 1.0f);     // Catch: BadParcelableException -> L39
                this.this$0.onSetPlaybackSpeed(r20);     // Catch: BadParcelableException -> L39
                goto L42
            L37:
                this.this$0.onCustomAction(r5, r6);     // Catch: BadParcelableException -> L39
                goto L42
            }

            @Override // android.media.session.MediaSession.Callback
            public void onFastForward() {
                MediaSessionImplApi21 r3 = getSessionImplIfCallbackIsSet();
                if (r3 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r3);
                this.this$0.onFastForward();
                clearCurrentControllerInfo(r3);
            }

            @Override // android.media.session.MediaSession.Callback
            public boolean onMediaButtonEvent(Intent r4) {
                MediaSessionImplApi21 r3 = getSessionImplIfCallbackIsSet();
                if (r3 != null) goto L5;
                return false;
            L5:
                setCurrentControllerInfo(r3);
                boolean r5 = this.this$0.onMediaButtonEvent(r4);
                clearCurrentControllerInfo(r3);
                if (r5 == false) goto L8;
                return true;
            L8:
                if (super.onMediaButtonEvent(r4) == true) goto L13;
                return false;
            L13:
                return true;
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPause() {
                MediaSessionImplApi21 r3 = getSessionImplIfCallbackIsSet();
                if (r3 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r3);
                this.this$0.onPause();
                clearCurrentControllerInfo(r3);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlay() {
                MediaSessionImplApi21 r3 = getSessionImplIfCallbackIsSet();
                if (r3 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r3);
                this.this$0.onPlay();
                clearCurrentControllerInfo(r3);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromMediaId(String r3, Bundle r4) {
                MediaSessionImplApi21 r5 = getSessionImplIfCallbackIsSet();
                if (r5 != null) goto L5;
                return;
            L5:
                MediaSessionCompat.ensureClassLoader(r4);
                setCurrentControllerInfo(r5);
                this.this$0.onPlayFromMediaId(r3, r4);
                clearCurrentControllerInfo(r5);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromSearch(String r3, Bundle r4) {
                MediaSessionImplApi21 r5 = getSessionImplIfCallbackIsSet();
                if (r5 != null) goto L5;
                return;
            L5:
                MediaSessionCompat.ensureClassLoader(r4);
                setCurrentControllerInfo(r5);
                this.this$0.onPlayFromSearch(r3, r4);
                clearCurrentControllerInfo(r5);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(23)
            public void onPlayFromUri(Uri r3, Bundle r4) {
                MediaSessionImplApi21 r5 = getSessionImplIfCallbackIsSet();
                if (r5 != null) goto L5;
                return;
            L5:
                MediaSessionCompat.ensureClassLoader(r4);
                setCurrentControllerInfo(r5);
                this.this$0.onPlayFromUri(r3, r4);
                clearCurrentControllerInfo(r5);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public void onPrepare() {
                MediaSessionImplApi21 r3 = getSessionImplIfCallbackIsSet();
                if (r3 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r3);
                this.this$0.onPrepare();
                clearCurrentControllerInfo(r3);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public void onPrepareFromMediaId(String r3, Bundle r4) {
                MediaSessionImplApi21 r5 = getSessionImplIfCallbackIsSet();
                if (r5 != null) goto L5;
                return;
            L5:
                MediaSessionCompat.ensureClassLoader(r4);
                setCurrentControllerInfo(r5);
                this.this$0.onPrepareFromMediaId(r3, r4);
                clearCurrentControllerInfo(r5);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public void onPrepareFromSearch(String r3, Bundle r4) {
                MediaSessionImplApi21 r5 = getSessionImplIfCallbackIsSet();
                if (r5 != null) goto L5;
                return;
            L5:
                MediaSessionCompat.ensureClassLoader(r4);
                setCurrentControllerInfo(r5);
                this.this$0.onPrepareFromSearch(r3, r4);
                clearCurrentControllerInfo(r5);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public void onPrepareFromUri(Uri r3, Bundle r4) {
                MediaSessionImplApi21 r5 = getSessionImplIfCallbackIsSet();
                if (r5 != null) goto L5;
                return;
            L5:
                MediaSessionCompat.ensureClassLoader(r4);
                setCurrentControllerInfo(r5);
                this.this$0.onPrepareFromUri(r3, r4);
                clearCurrentControllerInfo(r5);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onRewind() {
                MediaSessionImplApi21 r3 = getSessionImplIfCallbackIsSet();
                if (r3 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r3);
                this.this$0.onRewind();
                clearCurrentControllerInfo(r3);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSeekTo(long r3) {
                MediaSessionImplApi21 r4 = getSessionImplIfCallbackIsSet();
                if (r4 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r4);
                this.this$0.onSeekTo(r3);
                clearCurrentControllerInfo(r4);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(29)
            public void onSetPlaybackSpeed(float r3) {
                MediaSessionImplApi21 r4 = getSessionImplIfCallbackIsSet();
                if (r4 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r4);
                this.this$0.onSetPlaybackSpeed(r3);
                clearCurrentControllerInfo(r4);
            }

            public void onSetRating(Rating r3, Bundle r4) {
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToNext() {
                MediaSessionImplApi21 r3 = getSessionImplIfCallbackIsSet();
                if (r3 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r3);
                this.this$0.onSkipToNext();
                clearCurrentControllerInfo(r3);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToPrevious() {
                MediaSessionImplApi21 r3 = getSessionImplIfCallbackIsSet();
                if (r3 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r3);
                this.this$0.onSkipToPrevious();
                clearCurrentControllerInfo(r3);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToQueueItem(long r3) {
                MediaSessionImplApi21 r4 = getSessionImplIfCallbackIsSet();
                if (r4 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r4);
                this.this$0.onSkipToQueueItem(r3);
                clearCurrentControllerInfo(r4);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onStop() {
                MediaSessionImplApi21 r3 = getSessionImplIfCallbackIsSet();
                if (r3 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r3);
                this.this$0.onStop();
                clearCurrentControllerInfo(r3);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSetRating(Rating r3) {
                MediaSessionImplApi21 r4 = getSessionImplIfCallbackIsSet();
                if (r4 != null) goto L5;
                return;
            L5:
                setCurrentControllerInfo(r4);
                this.this$0.onSetRating(RatingCompat.fromRating(r3));
                clearCurrentControllerInfo(r4);
            }
        }

        public Callback() {
            this.mLock = new Object();
            this.mCallbackFwk = new MediaSessionCallbackApi21(this);
            this.mSessionImpl = new WeakReference(null);
        }

        void handleMediaPlayPauseIfPendingOnHandler(MediaSessionImpl r9, Handler r10) {
            if (this.mMediaPlayPausePendingOnHandler == false) goto L31;
            boolean r3 = false;
            this.mMediaPlayPausePendingOnHandler = false;
            r10.removeMessages(1);
            PlaybackStateCompat r11 = r9.getPlaybackState();
            if (r11 != null) goto L8;
            long r4 = 0;
        L9:
            if (r11 != null) goto L11;
        L13:
            boolean r12 = false;
        L15:
            if ((516 & r4) == 0) goto L17;
            boolean r13 = true;
        L19:
            if ((r4 & 514) == 0) goto L21;
            r3 = true;
        L21:
            if (r12 == false) goto L25;
            if (r3 == false) goto L25;
            onPause();
            return;
        L25:
            if (r12 == true) goto L29;
            if (r13 == false) goto L30;
            onPlay();
            return;
        L30:
            return;
        L29:
            return;
        L17:
            r13 = false;
            goto L19
        L11:
            if (r11.getState() != 3) goto L13;
            r12 = true;
            goto L15
        L8:
            r4 = r11.getActions();
            goto L9
        }

        public void onAddQueueItem(MediaDescriptionCompat r3) {
        }

        public void onCommand(String r3, Bundle r4, ResultReceiver r5) {
        }

        public void onCustomAction(String r3, Bundle r4) {
        }

        public void onFastForward() {
        }

        public boolean onMediaButtonEvent(Intent r8) {
            if (Build.VERSION.SDK_INT < 27) goto L5;
            return false;
        L5:
            Object r3 = this.mLock;
            monitor-enter(r3);
            MediaSessionImpl r4 = this.mSessionImpl.get();     // Catch: Throwable -> L38
            CallbackHandler r5 = this.mCallbackHandler;     // Catch: Throwable -> L38
            monitor-exit(r3);     // Catch: Throwable -> L38
            if (r4 == null) goto L37;
            if (r5 == null) goto L37;
            KeyEvent r9 = (KeyEvent) r8.getParcelableExtra("android.intent.extra.KEY_EVENT");
            if (r9 == null) goto L37;
            if (r9.getAction() != 0) goto L37;
            MediaSessionManager.RemoteUserInfo r6 = r4.getCurrentControllerInfo();
            int r7 = r9.getKeyCode();
            if (r7 == 79) goto L24;
            if (r7 == 85) goto L24;
            handleMediaPlayPauseIfPendingOnHandler(r4, r5);
            return false;
        L24:
            if (r9.getRepeatCount() == 0) goto L26;
            handleMediaPlayPauseIfPendingOnHandler(r4, r5);
        L36:
            return true;
        L26:
            if (this.mMediaPlayPausePendingOnHandler == false) goto L34;
            r5.removeMessages(1);
            this.mMediaPlayPausePendingOnHandler = false;
            PlaybackStateCompat r10 = r4.getPlaybackState();
            if (r10 != null) goto L30;
            long r11 = 0;
        L32:
            if ((r11 & 32) == 0) goto L36;
            onSkipToNext();
            goto L36
        L30:
            r11 = r10.getActions();
            goto L32
        L34:
            this.mMediaPlayPausePendingOnHandler = true;
            r5.sendMessageDelayed(r5.obtainMessage(1, r6), ViewConfiguration.getDoubleTapTimeout());
        L37:
            return false;
        L38:
            th = move-exception;
            throw th;
        }

        public void onPause() {
        }

        public void onPlay() {
        }

        public void onPlayFromMediaId(String r3, Bundle r4) {
        }

        public void onPlayFromSearch(String r3, Bundle r4) {
        }

        public void onPlayFromUri(Uri r3, Bundle r4) {
        }

        public void onPrepare() {
        }

        public void onPrepareFromMediaId(String r3, Bundle r4) {
        }

        public void onPrepareFromSearch(String r3, Bundle r4) {
        }

        public void onPrepareFromUri(Uri r3, Bundle r4) {
        }

        public void onRemoveQueueItem(MediaDescriptionCompat r3) {
        }

        @Deprecated
        public void onRemoveQueueItemAt(int r3) {
        }

        public void onRewind() {
        }

        public void onSeekTo(long r3) {
        }

        public void onSetCaptioningEnabled(boolean r3) {
        }

        public void onSetPlaybackSpeed(float r3) {
        }

        public void onSetRating(RatingCompat r3) {
        }

        public void onSetRepeatMode(int r3) {
        }

        public void onSetShuffleMode(int r3) {
        }

        public void onSkipToNext() {
        }

        public void onSkipToPrevious() {
        }

        public void onSkipToQueueItem(long r3) {
        }

        public void onStop() {
        }

        void setSessionImpl(MediaSessionImpl r4, Handler r5) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            this.mSessionImpl = new WeakReference(r4);     // Catch: Throwable -> L7
            CallbackHandler r6 = this.mCallbackHandler;     // Catch: Throwable -> L7
            CallbackHandler r7 = null;
            if (r6 == null) goto L9;
            r6.removeCallbacksAndMessages(null);     // Catch: Throwable -> L7
        L9:
            if (r4 == null) goto L13;
            if (r5 == null) goto L13;
            r7 = new CallbackHandler(this, r5.getLooper());     // Catch: Throwable -> L7
        L13:
            this.mCallbackHandler = r7;     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public void onAddQueueItem(MediaDescriptionCompat r3, int r4) {
        }

        public void onSetRating(RatingCompat r3, Bundle r4) {
        }
    }

    interface MediaSessionImpl {
        Callback getCallback();

        String getCallingPackage();

        MediaSessionManager.RemoteUserInfo getCurrentControllerInfo();

        Object getMediaSession();

        PlaybackStateCompat getPlaybackState();

        Object getRemoteControlClient();

        Token getSessionToken();

        boolean isActive();

        void release();

        void sendSessionEvent(String r3, Bundle r4);

        void setActive(boolean r3);

        void setCallback(Callback r3, Handler r4);

        void setCaptioningEnabled(boolean r3);

        void setCurrentControllerInfo(MediaSessionManager.RemoteUserInfo r3);

        void setExtras(Bundle r3);

        void setFlags(int r3);

        void setMediaButtonReceiver(PendingIntent r3);

        void setMetadata(MediaMetadataCompat r3);

        void setPlaybackState(PlaybackStateCompat r3);

        void setPlaybackToLocal(int r3);

        void setPlaybackToRemote(VolumeProviderCompat r3);

        void setQueue(List<QueueItem> r3);

        void setQueueTitle(CharSequence r3);

        void setRatingType(int r3);

        void setRegistrationCallback(@Nullable RegistrationCallback r3, @NonNull Handler r4);

        void setRepeatMode(int r3);

        void setSessionActivity(PendingIntent r3);

        void setShuffleMode(int r3);
    }

    @RequiresApi(18)
    static class MediaSessionImplApi18 extends MediaSessionImplBase {
        private static boolean sIsMbrPendingIntentSupported = true;

        static {
        }

        MediaSessionImplApi18(Context r3, String r4, ComponentName r5, PendingIntent r6, VersionedParcelable r7, Bundle r8) {
            super(r3, r4, r5, r6, r7, r8);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplBase
        int getRccTransportControlFlagsFromActions(long r4) {
            int r3 = super.getRccTransportControlFlagsFromActions(r4);
            if ((r4 & 256) != 0) goto L5;
            return r3;
        L5:
            return r3 | 256;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplBase
        void registerMediaButtonEventReceiver(PendingIntent r3, ComponentName r4) {
            if (sIsMbrPendingIntentSupported == false) goto L8;
            this.mAudioManager.registerMediaButtonEventReceiver(r3);     // Catch: NullPointerException -> L6
        L6:
            Log.w(MediaSessionCompat.TAG, "Unable to register media button event receiver with PendingIntent, falling back to ComponentName.");
            sIsMbrPendingIntentSupported = false;
        L8:
            if (sIsMbrPendingIntentSupported == true) goto L13;
            super.registerMediaButtonEventReceiver(r3, r4);
            return;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplBase, android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setCallback(Callback r3, Handler r4) {
            super.setCallback(r3, r4);
            if (r3 != null) goto L6;
            this.mRcc.setPlaybackPositionUpdateListener(null);
            return;
        L6:
            RemoteControlClient.OnPlaybackPositionUpdateListener r5 = new AnonymousClass1(this);
            this.mRcc.setPlaybackPositionUpdateListener(r5);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplBase
        void setRccState(PlaybackStateCompat r11) {
            long r3 = r11.getPosition();
            float r4 = r11.getPlaybackSpeed();
            long r5 = r11.getLastPositionUpdateTime();
            long r6 = SystemClock.elapsedRealtime();
            if (r11.getState() != 3) goto L14;
            long r7 = 0;
            if (r3 <= 0) goto L14;
            if (r5 <= 0) goto L13;
            r7 = r6 - r5;
            if (r4 <= 0.0f) goto L13;
            if (r4 == 1.0f) goto L13;
            r7 = (long) (r7 * r4);
        L13:
            r3 = r3 + r7;
        L14:
            this.mRcc.setPlaybackState(getRccStateFromState(r11.getState()), r3, r4);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplBase
        void unregisterMediaButtonEventReceiver(PendingIntent r3, ComponentName r4) {
            if (sIsMbrPendingIntentSupported == false) goto L6;
            this.mAudioManager.unregisterMediaButtonEventReceiver(r3);
            return;
        L6:
            super.unregisterMediaButtonEventReceiver(r3, r4);
        }
    }

    @RequiresApi(19)
    static class MediaSessionImplApi19 extends MediaSessionImplApi18 {
        MediaSessionImplApi19(Context r3, String r4, ComponentName r5, PendingIntent r6, VersionedParcelable r7, Bundle r8) {
            super(r3, r4, r5, r6, r7, r8);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplBase
        RemoteControlClient.MetadataEditor buildRccMetadata(Bundle r9) {
            RemoteControlClient.MetadataEditor r3 = super.buildRccMetadata(r9);
            PlaybackStateCompat r4 = this.mState;
            if (r4 != null) goto L5;
            long r5 = 0;
        L7:
            if ((r5 & 128) == 0) goto L9;
            r3.addEditableKey(268435457);
        L9:
            if (r9 != null) goto L12;
        L20:
            return r3;
        L12:
            if (r9.containsKey("android.media.metadata.YEAR") == false) goto L15;
            r3.putLong(8, r9.getLong("android.media.metadata.YEAR"));
        L15:
            if (r9.containsKey(MediaMetadataCompat.METADATA_KEY_RATING) == false) goto L18;
            r3.putObject(101, r9.getParcelable(MediaMetadataCompat.METADATA_KEY_RATING));
        L18:
            if (r9.containsKey(MediaMetadataCompat.METADATA_KEY_USER_RATING) == false) goto L20;
            r3.putObject(268435457, r9.getParcelable(MediaMetadataCompat.METADATA_KEY_USER_RATING));
            goto L20
        L5:
            r5 = r4.getActions();
            goto L7
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi18, android.support.v4.media.session.MediaSessionCompat.MediaSessionImplBase
        int getRccTransportControlFlagsFromActions(long r4) {
            int r3 = super.getRccTransportControlFlagsFromActions(r4);
            if ((r4 & 128) != 0) goto L5;
            return r3;
        L5:
            return r3 | 512;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi18, android.support.v4.media.session.MediaSessionCompat.MediaSessionImplBase, android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setCallback(Callback r3, Handler r4) {
            super.setCallback(r3, r4);
            if (r3 != null) goto L6;
            this.mRcc.setMetadataUpdateListener(null);
            return;
        L6:
            RemoteControlClient.OnMetadataUpdateListener r5 = new AnonymousClass1(this);
            this.mRcc.setMetadataUpdateListener(r5);
        }
    }

    @RequiresApi(21)
    static class MediaSessionImplApi21 implements MediaSessionImpl {

        @GuardedBy("mLock")
        Callback mCallback;
        boolean mCaptioningEnabled;
        boolean mDestroyed;
        final RemoteCallbackList<IMediaControllerCallback> mExtraControllerCallbacks;
        final Object mLock;
        MediaMetadataCompat mMetadata;
        PlaybackStateCompat mPlaybackState;
        List<QueueItem> mQueue;
        int mRatingType;

        @GuardedBy("mLock")
        RegistrationCallbackHandler mRegistrationCallbackHandler;

        @GuardedBy("mLock")
        MediaSessionManager.RemoteUserInfo mRemoteUserInfo;
        int mRepeatMode;
        final MediaSession mSessionFwk;
        Bundle mSessionInfo;
        int mShuffleMode;
        final Token mToken;

        class ExtraSession extends IMediaSession.Stub {
            final /* synthetic */ MediaSessionImplApi21 this$0;

            ExtraSession(MediaSessionImplApi21 r3) {
                this.this$0 = r3;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void addQueueItem(MediaDescriptionCompat r3) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void addQueueItemAt(MediaDescriptionCompat r3, int r4) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void adjustVolume(int r3, int r4, String r5) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void fastForward() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public long getFlags() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PendingIntent getLaunchPendingIntent() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat getMetadata() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String getPackageName() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat getPlaybackState() {
                MediaSessionImplApi21 r3 = this.this$0;
                return MediaSessionCompat.getStateWithUpdatedPosition(r3.mPlaybackState, r3.mMetadata);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public List<QueueItem> getQueue() {
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public CharSequence getQueueTitle() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int getRatingType() {
                return this.this$0.mRatingType;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int getRepeatMode() {
                return this.this$0.mRepeatMode;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle getSessionInfo() {
                if (this.this$0.mSessionInfo != null) goto L7;
                return null;
            L7:
                return new Bundle(this.this$0.mSessionInfo);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int getShuffleMode() {
                return this.this$0.mShuffleMode;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String getTag() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo getVolumeAttributes() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean isCaptioningEnabled() {
                return this.this$0.mCaptioningEnabled;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean isShuffleModeEnabledRemoved() {
                return false;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean isTransportControlEnabled() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void next() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void pause() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void play() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void playFromMediaId(String r3, Bundle r4) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void playFromSearch(String r3, Bundle r4) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void playFromUri(Uri r3, Bundle r4) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void prepare() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void prepareFromMediaId(String r3, Bundle r4) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void prepareFromSearch(String r3, Bundle r4) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void prepareFromUri(Uri r3, Bundle r4) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void previous() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void rate(RatingCompat r3) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void rateWithExtras(RatingCompat r3, Bundle r4) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void registerCallbackListener(IMediaControllerCallback r5) {
                if (this.this$0.mDestroyed == false) goto L5;
                return;
            L5:
                int r3 = Binder.getCallingPid();
                int r4 = Binder.getCallingUid();
                MediaSessionManager.RemoteUserInfo r6 = new MediaSessionManager.RemoteUserInfo(MediaSessionManager.RemoteUserInfo.LEGACY_CONTROLLER, r3, r4);
                this.this$0.mExtraControllerCallbacks.register(r5, r6);
                Object r7 = this.this$0.mLock;
                monitor-enter(r7);
                RegistrationCallbackHandler r8 = this.this$0.mRegistrationCallbackHandler;     // Catch: Throwable -> L10
                if (r8 == null) goto L12;
                r8.postCallbackRegistered(r3, r4);     // Catch: Throwable -> L10
            L12:
                monitor-exit(r7);     // Catch: Throwable -> L10
                return;
            L10:
                th = move-exception;
                throw th;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void removeQueueItem(MediaDescriptionCompat r3) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void removeQueueItemAt(int r3) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void rewind() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void seekTo(long r3) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void sendCommand(String r3, Bundle r4, ResultReceiverWrapper r5) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void sendCustomAction(String r3, Bundle r4) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean sendMediaButton(KeyEvent r3) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setCaptioningEnabled(boolean r3) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setPlaybackSpeed(float r3) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setRepeatMode(int r3) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setShuffleMode(int r3) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setShuffleModeEnabledRemoved(boolean r3) throws RemoteException {
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setVolumeTo(int r3, int r4, String r5) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void skipToQueueItem(long r3) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void stop() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void unregisterCallbackListener(IMediaControllerCallback r4) {
                this.this$0.mExtraControllerCallbacks.unregister(r4);
                int r5 = Binder.getCallingPid();
                int r3 = Binder.getCallingUid();
                Object r6 = this.this$0.mLock;
                monitor-enter(r6);
                RegistrationCallbackHandler r7 = this.this$0.mRegistrationCallbackHandler;     // Catch: Throwable -> L7
                if (r7 == null) goto L9;
                r7.postCallbackUnregistered(r5, r3);     // Catch: Throwable -> L7
            L9:
                monitor-exit(r6);     // Catch: Throwable -> L7
                return;
            L7:
                th = move-exception;
                throw th;
            }
        }

        MediaSessionImplApi21(Context r3, String r4, VersionedParcelable r5, Bundle r6) {
            this.mLock = new Object();
            this.mDestroyed = false;
            this.mExtraControllerCallbacks = new RemoteCallbackList();
            MediaSession r7 = createFwkMediaSession(r3, r4, r6);
            this.mSessionFwk = r7;
            this.mToken = new Token(r7.getSessionToken(), new ExtraSession(this), r5);
            this.mSessionInfo = r6;
            setFlags(3);
        }

        public MediaSession createFwkMediaSession(Context r3, String r4, Bundle r5) {
            return new MediaSession(r3, r4);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public Callback getCallback() {
            Object r3 = this.mLock;
            monitor-enter(r3);
            Callback r4 = this.mCallback;     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public String getCallingPackage() {
            return (String) this.mSessionFwk.getClass().getMethod("getCallingPackage", null).invoke(this.mSessionFwk, null);
        L5:
            e = move-exception;
            Log.e(MediaSessionCompat.TAG, "Cannot execute MediaSession.getCallingPackage()", e);
            return null;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public MediaSessionManager.RemoteUserInfo getCurrentControllerInfo() {
            Object r3 = this.mLock;
            monitor-enter(r3);
            MediaSessionManager.RemoteUserInfo r4 = this.mRemoteUserInfo;     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public Object getMediaSession() {
            return this.mSessionFwk;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public PlaybackStateCompat getPlaybackState() {
            return this.mPlaybackState;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public Object getRemoteControlClient() {
            return null;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public Token getSessionToken() {
            return this.mToken;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public boolean isActive() {
            return this.mSessionFwk.isActive();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void release() {
            this.mDestroyed = true;
            this.mExtraControllerCallbacks.kill();
            if (Build.VERSION.SDK_INT == 27) goto L12;
        L10:
            this.mSessionFwk.setCallback(null);
            this.mSessionFwk.release();
            return;
        L12:
            Field r3 = this.mSessionFwk.getClass().getDeclaredField("mCallback");     // Catch: Exception -> L8
            r3.setAccessible(true);     // Catch: Exception -> L8
            Handler r4 = (Handler) r3.get(this.mSessionFwk);     // Catch: Exception -> L8
            if (r4 == null) goto L10;
            r4.removeCallbacksAndMessages(null);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            Log.w(MediaSessionCompat.TAG, "Exception happened while accessing MediaSession.mCallback.", e);
            goto L10
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void sendSessionEvent(String r3, Bundle r4) {
            this.mSessionFwk.sendSessionEvent(r3, r4);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setActive(boolean r3) {
            this.mSessionFwk.setActive(r3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setCallback(Callback r4, Handler r5) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            this.mCallback = r4;     // Catch: Throwable -> L11
            MediaSession r6 = this.mSessionFwk;     // Catch: Throwable -> L11
            if (r4 != null) goto L7;
            MediaSession.Callback r7 = null;
        L8:
            r6.setCallback(r7, r5);     // Catch: Throwable -> L11
            if (r4 == null) goto L13;
            r4.setSessionImpl(this, r5);     // Catch: Throwable -> L11
        L13:
            monitor-exit(r3);     // Catch: Throwable -> L11
            return;
        L7:
            r7 = r4.mCallbackFwk;     // Catch: Throwable -> L11
        L11:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setCaptioningEnabled(boolean r4) {
            if (this.mCaptioningEnabled == r4) goto L19;
            this.mCaptioningEnabled = r4;
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mExtraControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L11
        L7:
            if (r5 < 0) goto L14;
            ((IMediaControllerCallback) this.mExtraControllerCallbacks.getBroadcastItem(r5)).onCaptioningEnabledChanged(r4);     // Catch: Throwable -> L11 RemoteException -> L20
        L13:
            r5 = r5 - 1;
            goto L7
        L14:
            this.mExtraControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L11
            monitor-exit(r3);     // Catch: Throwable -> L11
            return;
        L11:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setCurrentControllerInfo(MediaSessionManager.RemoteUserInfo r3) {
            Object r4 = this.mLock;
            monitor-enter(r4);
            this.mRemoteUserInfo = r3;     // Catch: Throwable -> L7
            monitor-exit(r4);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setExtras(Bundle r3) {
            this.mSessionFwk.setExtras(r3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        @SuppressLint({"WrongConstant"})
        public void setFlags(int r3) {
            this.mSessionFwk.setFlags(r3 | 3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setMediaButtonReceiver(PendingIntent r3) {
            this.mSessionFwk.setMediaButtonReceiver(r3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setMetadata(MediaMetadataCompat r3) {
            this.mMetadata = r3;
            MediaSession r4 = this.mSessionFwk;
            if (r3 != null) goto L5;
            MediaMetadata r5 = null;
        L6:
            r4.setMetadata(r5);
            return;
        L5:
            r5 = (MediaMetadata) r3.getMediaMetadata();
            goto L6
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setPlaybackState(PlaybackStateCompat r4) {
            this.mPlaybackState = r4;
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mExtraControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r5 < 0) goto L12;
            ((IMediaControllerCallback) this.mExtraControllerCallbacks.getBroadcastItem(r5)).onPlaybackStateChanged(r4);     // Catch: Throwable -> L9 RemoteException -> L22
        L11:
            r5 = r5 - 1;
            goto L5
        L12:
            this.mExtraControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            MediaSession r6 = this.mSessionFwk;
            if (r4 != null) goto L17;
            PlaybackState r7 = null;
        L18:
            r6.setPlaybackState(r7);
            return;
        L17:
            r7 = (PlaybackState) r4.getPlaybackState();
        L9:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setPlaybackToLocal(int r3) {
            AudioAttributes.Builder r4 = new AudioAttributes.Builder();
            r4.setLegacyStreamType(r3);
            this.mSessionFwk.setPlaybackToLocal(r4.build());
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setPlaybackToRemote(VolumeProviderCompat r3) {
            this.mSessionFwk.setPlaybackToRemote((VolumeProvider) r3.getVolumeProvider());
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setQueue(List<QueueItem> r3) {
            this.mQueue = r3;
            if (r3 != null) goto L6;
            this.mSessionFwk.setQueue(null);
            return;
        L6:
            ArrayList r4 = new ArrayList(r3.size());
            Iterator<QueueItem> r5 = r3.iterator();
        L8:
            if (r5.hasNext() == false) goto L10;
            r4.add((MediaSession.QueueItem) r5.next().getQueueItem());
            goto L8
        L10:
            this.mSessionFwk.setQueue(r4);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setQueueTitle(CharSequence r3) {
            this.mSessionFwk.setQueueTitle(r3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setRatingType(int r3) {
            this.mRatingType = r3;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setRegistrationCallback(@Nullable RegistrationCallback r4, @NonNull Handler r5) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            RegistrationCallbackHandler r6 = this.mRegistrationCallbackHandler;     // Catch: Throwable -> L7
            if (r6 == null) goto L9;
            r6.removeCallbacksAndMessages(null);     // Catch: Throwable -> L7
        L9:
            if (r4 == null) goto L11;
            this.mRegistrationCallbackHandler = new RegistrationCallbackHandler(r5.getLooper(), r4);     // Catch: Throwable -> L7
        L12:
            monitor-exit(r3);     // Catch: Throwable -> L7
            return;
        L11:
            this.mRegistrationCallbackHandler = null;     // Catch: Throwable -> L7
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setRepeatMode(int r4) {
            if (this.mRepeatMode == r4) goto L19;
            this.mRepeatMode = r4;
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mExtraControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L11
        L7:
            if (r5 < 0) goto L14;
            ((IMediaControllerCallback) this.mExtraControllerCallbacks.getBroadcastItem(r5)).onRepeatModeChanged(r4);     // Catch: Throwable -> L11 RemoteException -> L20
        L13:
            r5 = r5 - 1;
            goto L7
        L14:
            this.mExtraControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L11
            monitor-exit(r3);     // Catch: Throwable -> L11
            return;
        L11:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setSessionActivity(PendingIntent r3) {
            this.mSessionFwk.setSessionActivity(r3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setShuffleMode(int r4) {
            if (this.mShuffleMode == r4) goto L19;
            this.mShuffleMode = r4;
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mExtraControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L11
        L7:
            if (r5 < 0) goto L14;
            ((IMediaControllerCallback) this.mExtraControllerCallbacks.getBroadcastItem(r5)).onShuffleModeChanged(r4);     // Catch: Throwable -> L11 RemoteException -> L20
        L13:
            r5 = r5 - 1;
            goto L7
        L14:
            this.mExtraControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L11
            monitor-exit(r3);     // Catch: Throwable -> L11
            return;
        L11:
            th = move-exception;
            throw th;
        }

        MediaSessionImplApi21(Object r3) {
            this.mLock = new Object();
            this.mDestroyed = false;
            this.mExtraControllerCallbacks = new RemoteCallbackList();
            if ((r3 instanceof MediaSession) == false) goto L7;
            MediaSession r4 = (MediaSession) r3;
            this.mSessionFwk = r4;
            this.mToken = new Token(r4.getSessionToken(), new ExtraSession(this));
            this.mSessionInfo = null;
            setFlags(3);
            return;
        L7:
            throw new IllegalArgumentException("mediaSession is not a valid MediaSession object");
        }
    }

    @RequiresApi(22)
    static class MediaSessionImplApi22 extends MediaSessionImplApi21 {
        MediaSessionImplApi22(Context r3, String r4, VersionedParcelable r5, Bundle r6) {
            super(r3, r4, r5, r6);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi21, android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setRatingType(int r3) {
            this.mSessionFwk.setRatingType(r3);
        }

        MediaSessionImplApi22(Object r3) {
            super(r3);
        }
    }

    @RequiresApi(28)
    static class MediaSessionImplApi28 extends MediaSessionImplApi22 {
        MediaSessionImplApi28(Context r3, String r4, VersionedParcelable r5, Bundle r6) {
            super(r3, r4, r5, r6);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi21, android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        @NonNull
        public final MediaSessionManager.RemoteUserInfo getCurrentControllerInfo() {
            return new MediaSessionManager.RemoteUserInfo(c.a(this.mSessionFwk));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi21, android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setCurrentControllerInfo(MediaSessionManager.RemoteUserInfo r3) {
        }

        MediaSessionImplApi28(Object r3) {
            super(r3);
        }
    }

    @RequiresApi(29)
    static class MediaSessionImplApi29 extends MediaSessionImplApi28 {
        MediaSessionImplApi29(Context r3, String r4, VersionedParcelable r5, Bundle r6) {
            super(r3, r4, r5, r6);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi21
        public MediaSession createFwkMediaSession(Context r3, String r4, Bundle r5) {
            return d.a(r3, r4, r5);
        }

        MediaSessionImplApi29(Object r3) {
            super(r3);
            this.mSessionInfo = a.a(((MediaSession) r3).getController());
        }
    }

    static class MediaSessionImplBase implements MediaSessionImpl {
        static final int RCC_PLAYSTATE_NONE = 0;
        final AudioManager mAudioManager;
        volatile Callback mCallback;
        boolean mCaptioningEnabled;
        private final Context mContext;
        final RemoteCallbackList<IMediaControllerCallback> mControllerCallbacks;
        boolean mDestroyed;
        Bundle mExtras;
        int mFlags;
        private MessageHandler mHandler;
        boolean mIsActive;
        int mLocalStream;
        final Object mLock;
        private final ComponentName mMediaButtonReceiverComponentName;
        private final PendingIntent mMediaButtonReceiverIntent;
        MediaMetadataCompat mMetadata;
        final String mPackageName;
        List<QueueItem> mQueue;
        CharSequence mQueueTitle;
        int mRatingType;
        final RemoteControlClient mRcc;
        RegistrationCallbackHandler mRegistrationCallbackHandler;
        private MediaSessionManager.RemoteUserInfo mRemoteUserInfo;
        int mRepeatMode;
        PendingIntent mSessionActivity;
        final Bundle mSessionInfo;
        int mShuffleMode;
        PlaybackStateCompat mState;
        private final MediaSessionStub mStub;
        final String mTag;
        private final Token mToken;
        private VolumeProviderCompat.Callback mVolumeCallback;
        VolumeProviderCompat mVolumeProvider;
        int mVolumeType;

        private static final class Command {
            public final String command;
            public final Bundle extras;
            public final ResultReceiver stub;

            public Command(String r3, Bundle r4, ResultReceiver r5) {
                this.command = r3;
                this.extras = r4;
                this.stub = r5;
            }
        }

        class MediaSessionStub extends IMediaSession.Stub {
            final /* synthetic */ MediaSessionImplBase this$0;

            MediaSessionStub(MediaSessionImplBase r3) {
                this.this$0 = r3;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void addQueueItem(MediaDescriptionCompat r3) {
                postToHandler(25, r3);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void addQueueItemAt(MediaDescriptionCompat r3, int r4) {
                postToHandler(26, r3, r4);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void adjustVolume(int r3, int r4, String r5) {
                this.this$0.adjustVolume(r3, r4);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void fastForward() throws RemoteException {
                postToHandler(16);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() {
                Object r3 = this.this$0.mLock;
                monitor-enter(r3);
                Bundle r4 = this.this$0.mExtras;     // Catch: Throwable -> L7
                monitor-exit(r3);     // Catch: Throwable -> L7
                return r4;
            L7:
                th = move-exception;
                throw th;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public long getFlags() {
                Object r3 = this.this$0.mLock;
                monitor-enter(r3);
                long r4 = this.this$0.mFlags;     // Catch: Throwable -> L7
                monitor-exit(r3);     // Catch: Throwable -> L7
                return r4;
            L7:
                th = move-exception;
                throw th;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PendingIntent getLaunchPendingIntent() {
                Object r3 = this.this$0.mLock;
                monitor-enter(r3);
                PendingIntent r4 = this.this$0.mSessionActivity;     // Catch: Throwable -> L7
                monitor-exit(r3);     // Catch: Throwable -> L7
                return r4;
            L7:
                th = move-exception;
                throw th;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat getMetadata() {
                return this.this$0.mMetadata;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String getPackageName() {
                return this.this$0.mPackageName;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat getPlaybackState() {
                Object r3 = this.this$0.mLock;
                monitor-enter(r3);
                MediaSessionImplBase r4 = this.this$0;     // Catch: Throwable -> L8
                PlaybackStateCompat r5 = r4.mState;     // Catch: Throwable -> L8
                MediaMetadataCompat r6 = r4.mMetadata;     // Catch: Throwable -> L8
                monitor-exit(r3);     // Catch: Throwable -> L8
                return MediaSessionCompat.getStateWithUpdatedPosition(r5, r6);
            L8:
                th = move-exception;
                throw th;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public List<QueueItem> getQueue() {
                Object r3 = this.this$0.mLock;
                monitor-enter(r3);
                List<QueueItem> r4 = this.this$0.mQueue;     // Catch: Throwable -> L7
                monitor-exit(r3);     // Catch: Throwable -> L7
                return r4;
            L7:
                th = move-exception;
                throw th;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public CharSequence getQueueTitle() {
                return this.this$0.mQueueTitle;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int getRatingType() {
                return this.this$0.mRatingType;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int getRepeatMode() {
                return this.this$0.mRepeatMode;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle getSessionInfo() {
                if (this.this$0.mSessionInfo != null) goto L7;
                return null;
            L7:
                return new Bundle(this.this$0.mSessionInfo);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int getShuffleMode() {
                return this.this$0.mShuffleMode;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String getTag() {
                return this.this$0.mTag;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo getVolumeAttributes() {
                Object r3 = this.this$0.mLock;
                monitor-enter(r3);
                MediaSessionImplBase r4 = this.this$0;     // Catch: Throwable -> L8
                int r5 = r4.mVolumeType;     // Catch: Throwable -> L8
                int r6 = r4.mLocalStream;     // Catch: Throwable -> L8
                VolumeProviderCompat r7 = r4.mVolumeProvider;     // Catch: Throwable -> L8
                int r8 = 2;
                if (r5 != 2) goto L10;
                r8 = r7.getVolumeControl();     // Catch: Throwable -> L8
                int r9 = r7.getMaxVolume();     // Catch: Throwable -> L8
                int r10 = r7.getCurrentVolume();     // Catch: Throwable -> L8
            L7:
                int r11 = r9;
                int r12 = r10;
                monitor-exit(r3);     // Catch: Throwable -> L8
                return new ParcelableVolumeInfo(r5, r6, r8, r11, r12);
            L10:
                r9 = r4.mAudioManager.getStreamMaxVolume(r6);     // Catch: Throwable -> L8
                r10 = this.this$0.mAudioManager.getStreamVolume(r6);     // Catch: Throwable -> L8
            L8:
                th = move-exception;
                throw th;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean isCaptioningEnabled() {
                return this.this$0.mCaptioningEnabled;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean isShuffleModeEnabledRemoved() {
                return false;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean isTransportControlEnabled() {
                return true;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void next() throws RemoteException {
                postToHandler(14);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void pause() throws RemoteException {
                postToHandler(12);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void play() throws RemoteException {
                postToHandler(7);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void playFromMediaId(String r3, Bundle r4) throws RemoteException {
                postToHandler(8, r3, r4);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void playFromSearch(String r3, Bundle r4) throws RemoteException {
                postToHandler(9, r3, r4);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void playFromUri(Uri r3, Bundle r4) throws RemoteException {
                postToHandler(10, r3, r4);
            }

            void postToHandler(int r7) {
                this.this$0.postToHandler(r7, 0, 0, null, null);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void prepare() throws RemoteException {
                postToHandler(3);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void prepareFromMediaId(String r3, Bundle r4) throws RemoteException {
                postToHandler(4, r3, r4);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void prepareFromSearch(String r3, Bundle r4) throws RemoteException {
                postToHandler(5, r3, r4);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void prepareFromUri(Uri r3, Bundle r4) throws RemoteException {
                postToHandler(6, r3, r4);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void previous() throws RemoteException {
                postToHandler(15);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void rate(RatingCompat r3) throws RemoteException {
                postToHandler(19, r3);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void rateWithExtras(RatingCompat r3, Bundle r4) throws RemoteException {
                postToHandler(31, r3, r4);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void registerCallbackListener(IMediaControllerCallback r5) {
                if (this.this$0.mDestroyed == true) goto L20;
                int r3 = Binder.getCallingPid();
                int r4 = Binder.getCallingUid();
                MediaSessionManager.RemoteUserInfo r6 = new MediaSessionManager.RemoteUserInfo(this.this$0.getPackageNameForUid(r4), r3, r4);
                this.this$0.mControllerCallbacks.register(r5, r6);
                Object r7 = this.this$0.mLock;
                monitor-enter(r7);
                RegistrationCallbackHandler r8 = this.this$0.mRegistrationCallbackHandler;     // Catch: Throwable -> L11
                if (r8 == null) goto L13;
                r8.postCallbackRegistered(r3, r4);     // Catch: Throwable -> L11
            L13:
                monitor-exit(r7);     // Catch: Throwable -> L11
                return;
            L11:
                th = move-exception;
                throw th;
            L20:
                r5.onSessionDestroyed();     // Catch: Exception -> L17
                return;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void removeQueueItem(MediaDescriptionCompat r3) {
                postToHandler(27, r3);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void removeQueueItemAt(int r3) {
                postToHandler(28, r3);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void rewind() throws RemoteException {
                postToHandler(17);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void seekTo(long r3) throws RemoteException {
                postToHandler(18, Long.valueOf(r3));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void sendCommand(String r3, Bundle r4, ResultReceiverWrapper r5) {
                if (r5 != null) goto L5;
                ResultReceiver r6 = null;
            L6:
                postToHandler(1, new Command(r3, r4, r6));
                return;
            L5:
                r6 = r5.mResultReceiver;
                goto L6
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void sendCustomAction(String r3, Bundle r4) throws RemoteException {
                postToHandler(20, r3, r4);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean sendMediaButton(KeyEvent r3) {
                postToHandler(21, r3);
                return true;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setCaptioningEnabled(boolean r3) throws RemoteException {
                postToHandler(29, Boolean.valueOf(r3));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setPlaybackSpeed(float r3) throws RemoteException {
                postToHandler(32, Float.valueOf(r3));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setRepeatMode(int r3) throws RemoteException {
                postToHandler(23, r3);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setShuffleMode(int r3) throws RemoteException {
                postToHandler(30, r3);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setShuffleModeEnabledRemoved(boolean r3) throws RemoteException {
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void setVolumeTo(int r3, int r4, String r5) {
                this.this$0.setVolumeTo(r3, r4);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void skipToQueueItem(long r3) {
                postToHandler(11, Long.valueOf(r3));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void stop() throws RemoteException {
                postToHandler(13);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void unregisterCallbackListener(IMediaControllerCallback r4) {
                this.this$0.mControllerCallbacks.unregister(r4);
                int r5 = Binder.getCallingPid();
                int r3 = Binder.getCallingUid();
                Object r6 = this.this$0.mLock;
                monitor-enter(r6);
                RegistrationCallbackHandler r7 = this.this$0.mRegistrationCallbackHandler;     // Catch: Throwable -> L7
                if (r7 == null) goto L9;
                r7.postCallbackUnregistered(r5, r3);     // Catch: Throwable -> L7
            L9:
                monitor-exit(r6);     // Catch: Throwable -> L7
                return;
            L7:
                th = move-exception;
                throw th;
            }

            void postToHandler(int r7, int r8) {
                this.this$0.postToHandler(r7, r8, 0, null, null);
            }

            void postToHandler(int r7, int r8, int r9) {
                this.this$0.postToHandler(r7, r8, r9, null, null);
            }

            void postToHandler(int r7, Object r8) {
                this.this$0.postToHandler(r7, 0, 0, r8, null);
            }

            void postToHandler(int r7, Object r8, int r9) {
                this.this$0.postToHandler(r7, r9, 0, r8, null);
            }

            void postToHandler(int r7, Object r8, Bundle r9) {
                this.this$0.postToHandler(r7, 0, 0, r8, r9);
            }
        }

        class MessageHandler extends Handler {
            private static final int KEYCODE_MEDIA_PAUSE = 127;
            private static final int KEYCODE_MEDIA_PLAY = 126;
            private static final int MSG_ADD_QUEUE_ITEM = 25;
            private static final int MSG_ADD_QUEUE_ITEM_AT = 26;
            private static final int MSG_ADJUST_VOLUME = 2;
            private static final int MSG_COMMAND = 1;
            private static final int MSG_CUSTOM_ACTION = 20;
            private static final int MSG_FAST_FORWARD = 16;
            private static final int MSG_MEDIA_BUTTON = 21;
            private static final int MSG_NEXT = 14;
            private static final int MSG_PAUSE = 12;
            private static final int MSG_PLAY = 7;
            private static final int MSG_PLAY_MEDIA_ID = 8;
            private static final int MSG_PLAY_SEARCH = 9;
            private static final int MSG_PLAY_URI = 10;
            private static final int MSG_PREPARE = 3;
            private static final int MSG_PREPARE_MEDIA_ID = 4;
            private static final int MSG_PREPARE_SEARCH = 5;
            private static final int MSG_PREPARE_URI = 6;
            private static final int MSG_PREVIOUS = 15;
            private static final int MSG_RATE = 19;
            private static final int MSG_RATE_EXTRA = 31;
            private static final int MSG_REMOVE_QUEUE_ITEM = 27;
            private static final int MSG_REMOVE_QUEUE_ITEM_AT = 28;
            private static final int MSG_REWIND = 17;
            private static final int MSG_SEEK_TO = 18;
            private static final int MSG_SET_CAPTIONING_ENABLED = 29;
            private static final int MSG_SET_PLAYBACK_SPEED = 32;
            private static final int MSG_SET_REPEAT_MODE = 23;
            private static final int MSG_SET_SHUFFLE_MODE = 30;
            private static final int MSG_SET_VOLUME = 22;
            private static final int MSG_SKIP_TO_ITEM = 11;
            private static final int MSG_STOP = 13;
            final /* synthetic */ MediaSessionImplBase this$0;

            public MessageHandler(MediaSessionImplBase r3, Looper r4) {
                this.this$0 = r3;
                super(r4);
            }

            private void onMediaButtonEvent(KeyEvent r8, Callback r9) {
                if (r8 != null) goto L4;
                return;
            L4:
                if (r8.getAction() != 0) goto L56;
                PlaybackStateCompat r3 = this.this$0.mState;
                if (r3 != null) goto L9;
                long r4 = 0;
            L10:
                int r10 = r8.getKeyCode();
                if (r10 != 79) goto L13;
            L46:
                Log.w(MediaSessionCompat.TAG, "KEYCODE_MEDIA_PLAY_PAUSE and KEYCODE_HEADSETHOOK are handled already");
                return;
            L13:
                if (r10 == 126) goto L43;
                if (r10 == 127) goto L39;
                switch(r10) {
                    case 85: goto L46;
                    case 86: goto L35;
                    case 87: goto L31;
                    case 88: goto L27;
                    case 89: goto L23;
                    case 90: goto L19;
                    default: goto L57;
                };
            L57:
                return;
            L19:
                if ((r4 & 64) == 0) goto L49;
                r9.onFastForward();
                return;
            L49:
                return;
            L23:
                if ((r4 & 8) == 0) goto L50;
                r9.onRewind();
                return;
            L50:
                return;
            L27:
                if ((r4 & 16) == 0) goto L51;
                r9.onSkipToPrevious();
                return;
            L51:
                return;
            L31:
                if ((r4 & 32) == 0) goto L52;
                r9.onSkipToNext();
                return;
            L52:
                return;
            L35:
                if ((r4 & 1) == 0) goto L53;
                r9.onStop();
                return;
            L53:
                return;
            L39:
                if ((r4 & 2) == 0) goto L54;
                r9.onPause();
                return;
            L54:
                return;
            L43:
                if ((r4 & 4) == 0) goto L55;
                r9.onPlay();
                return;
            L55:
                return;
            L9:
                r4 = r3.getActions();
                goto L10
            }

            @Override // android.os.Handler
            public void handleMessage(Message r8) {
                Callback r3 = this.this$0.mCallback;
                if (r3 != null) goto L5;
                return;
            L5:
                Bundle r4 = r8.getData();
                MediaSessionCompat.ensureClassLoader(r4);
                this.this$0.setCurrentControllerInfo(new MediaSessionManager.RemoteUserInfo(r4.getString(MediaSessionCompat.DATA_CALLING_PACKAGE), r4.getInt("data_calling_pid"), r4.getInt("data_calling_uid")));
                Bundle r5 = r4.getBundle(MediaSessionCompat.DATA_EXTRAS);
                MediaSessionCompat.ensureClassLoader(r5);
            L10:
                th = move-exception;
                this.this$0.setCurrentControllerInfo(null);
                throw th;
            L7:
                switch(r8.what) {
                    case 1: goto L52;
                    case 2: goto L51;
                    case 3: goto L50;
                    case 4: goto L49;
                    case 5: goto L48;
                    case 6: goto L47;
                    case 7: goto L46;
                    case 8: goto L45;
                    case 9: goto L44;
                    case 10: goto L43;
                    case 11: goto L42;
                    case 12: goto L41;
                    case 13: goto L40;
                    case 14: goto L39;
                    case 15: goto L38;
                    case 16: goto L37;
                    case 17: goto L36;
                    case 18: goto L35;
                    case 19: goto L34;
                    case 20: goto L33;
                    case 21: goto L30;
                    case 22: goto L29;
                    case 23: goto L28;
                    case 24: goto L53;
                    case 25: goto L27;
                    case 26: goto L26;
                    case 27: goto L25;
                    case 28: goto L15;
                    case 29: goto L14;
                    case 30: goto L13;
                    case 31: goto L12;
                    case 32: goto L9;
                    default: goto L53;
                };     // Catch: Throwable -> L10
            L9:
                r3.onSetPlaybackSpeed(((Float) r8.obj).floatValue());     // Catch: Throwable -> L10
                goto L53
            L12:
                r3.onSetRating((RatingCompat) r8.obj, r5);     // Catch: Throwable -> L10
                goto L53
            L13:
                r3.onSetShuffleMode(r8.arg1);     // Catch: Throwable -> L10
                goto L53
            L14:
                r3.onSetCaptioningEnabled(((Boolean) r8.obj).booleanValue());     // Catch: Throwable -> L10
                goto L53
            L15:
                List<QueueItem> r6 = this.this$0.mQueue;     // Catch: Throwable -> L10
                if (r6 == null) goto L53;
                int r7 = r8.arg1;     // Catch: Throwable -> L10
                if (r7 >= 0) goto L20;
            L22:
                QueueItem r9 = null;
            L23:
                if (r9 == null) goto L53;
                r3.onRemoveQueueItem(r9.getDescription());     // Catch: Throwable -> L10
                goto L53
            L20:
                if (r7 >= r6.size()) goto L22;
                r9 = this.this$0.mQueue.get(r8.arg1);     // Catch: Throwable -> L10
                goto L23
            L25:
                r3.onRemoveQueueItem((MediaDescriptionCompat) r8.obj);     // Catch: Throwable -> L10
                goto L53
            L26:
                r3.onAddQueueItem((MediaDescriptionCompat) r8.obj, r8.arg1);     // Catch: Throwable -> L10
                goto L53
            L27:
                r3.onAddQueueItem((MediaDescriptionCompat) r8.obj);     // Catch: Throwable -> L10
                goto L53
            L28:
                r3.onSetRepeatMode(r8.arg1);     // Catch: Throwable -> L10
                goto L53
            L29:
                this.this$0.setVolumeTo(r8.arg1, 0);     // Catch: Throwable -> L10
                goto L53
            L30:
                KeyEvent r10 = (KeyEvent) r8.obj;     // Catch: Throwable -> L10
                Intent r11 = new Intent("android.intent.action.MEDIA_BUTTON");     // Catch: Throwable -> L10
                r11.putExtra("android.intent.extra.KEY_EVENT", r10);     // Catch: Throwable -> L10
                if (r3.onMediaButtonEvent(r11) == true) goto L53;
                onMediaButtonEvent(r10, r3);     // Catch: Throwable -> L10
                goto L53
            L33:
                r3.onCustomAction((String) r8.obj, r5);     // Catch: Throwable -> L10
                goto L53
            L34:
                r3.onSetRating((RatingCompat) r8.obj);     // Catch: Throwable -> L10
                goto L53
            L35:
                r3.onSeekTo(((Long) r8.obj).longValue());     // Catch: Throwable -> L10
                goto L53
            L36:
                r3.onRewind();     // Catch: Throwable -> L10
                goto L53
            L37:
                r3.onFastForward();     // Catch: Throwable -> L10
                goto L53
            L38:
                r3.onSkipToPrevious();     // Catch: Throwable -> L10
                goto L53
            L39:
                r3.onSkipToNext();     // Catch: Throwable -> L10
                goto L53
            L40:
                r3.onStop();     // Catch: Throwable -> L10
                goto L53
            L41:
                r3.onPause();     // Catch: Throwable -> L10
                goto L53
            L42:
                r3.onSkipToQueueItem(((Long) r8.obj).longValue());     // Catch: Throwable -> L10
                goto L53
            L43:
                r3.onPlayFromUri((Uri) r8.obj, r5);     // Catch: Throwable -> L10
                goto L53
            L44:
                r3.onPlayFromSearch((String) r8.obj, r5);     // Catch: Throwable -> L10
                goto L53
            L45:
                r3.onPlayFromMediaId((String) r8.obj, r5);     // Catch: Throwable -> L10
                goto L53
            L46:
                r3.onPlay();     // Catch: Throwable -> L10
                goto L53
            L47:
                r3.onPrepareFromUri((Uri) r8.obj, r5);     // Catch: Throwable -> L10
                goto L53
            L48:
                r3.onPrepareFromSearch((String) r8.obj, r5);     // Catch: Throwable -> L10
                goto L53
            L49:
                r3.onPrepareFromMediaId((String) r8.obj, r5);     // Catch: Throwable -> L10
                goto L53
            L50:
                r3.onPrepare();     // Catch: Throwable -> L10
                goto L53
            L51:
                this.this$0.adjustVolume(r8.arg1, 0);     // Catch: Throwable -> L10
                goto L53
            L52:
                Command r12 = (Command) r8.obj;     // Catch: Throwable -> L10
                r3.onCommand(r12.command, r12.extras, r12.stub);     // Catch: Throwable -> L10
            L53:
                this.this$0.setCurrentControllerInfo(null);
            }
        }

        public MediaSessionImplBase(Context r4, String r5, ComponentName r6, PendingIntent r7, VersionedParcelable r8, Bundle r9) {
            this.mLock = new Object();
            this.mControllerCallbacks = new RemoteCallbackList();
            this.mDestroyed = false;
            this.mIsActive = false;
            this.mFlags = 3;
            this.mVolumeCallback = new AnonymousClass1(this);
            if (r6 == null) goto L7;
            this.mContext = r4;
            this.mPackageName = r4.getPackageName();
            this.mSessionInfo = r9;
            this.mAudioManager = (AudioManager) r4.getSystemService("audio");
            this.mTag = r5;
            this.mMediaButtonReceiverComponentName = r6;
            this.mMediaButtonReceiverIntent = r7;
            MediaSessionStub r10 = new MediaSessionStub(this);
            this.mStub = r10;
            this.mToken = new Token(r10, null, r8);
            this.mRatingType = 0;
            this.mVolumeType = 1;
            this.mLocalStream = 3;
            this.mRcc = new RemoteControlClient(r7);
            return;
        L7:
            throw new IllegalArgumentException("MediaButtonReceiver component may not be null");
        }

        private void sendCaptioningEnabled(boolean r4) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r5 < 0) goto L12;
            ((IMediaControllerCallback) this.mControllerCallbacks.getBroadcastItem(r5)).onCaptioningEnabledChanged(r4);     // Catch: Throwable -> L9 RemoteException -> L17
        L11:
            r5 = r5 - 1;
            goto L5
        L12:
            this.mControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        private void sendEvent(String r4, Bundle r5) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r6 = this.mControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r6 < 0) goto L12;
            ((IMediaControllerCallback) this.mControllerCallbacks.getBroadcastItem(r6)).onEvent(r4, r5);     // Catch: Throwable -> L9 RemoteException -> L17
        L11:
            r6 = r6 - 1;
            goto L5
        L12:
            this.mControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        private void sendExtras(Bundle r4) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r5 < 0) goto L12;
            ((IMediaControllerCallback) this.mControllerCallbacks.getBroadcastItem(r5)).onExtrasChanged(r4);     // Catch: Throwable -> L9 RemoteException -> L17
        L11:
            r5 = r5 - 1;
            goto L5
        L12:
            this.mControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        private void sendMetadata(MediaMetadataCompat r4) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r5 < 0) goto L12;
            ((IMediaControllerCallback) this.mControllerCallbacks.getBroadcastItem(r5)).onMetadataChanged(r4);     // Catch: Throwable -> L9 RemoteException -> L17
        L11:
            r5 = r5 - 1;
            goto L5
        L12:
            this.mControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        private void sendQueue(List<QueueItem> r4) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r5 < 0) goto L12;
            ((IMediaControllerCallback) this.mControllerCallbacks.getBroadcastItem(r5)).onQueueChanged(r4);     // Catch: Throwable -> L9 RemoteException -> L17
        L11:
            r5 = r5 - 1;
            goto L5
        L12:
            this.mControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        private void sendQueueTitle(CharSequence r4) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r5 < 0) goto L12;
            ((IMediaControllerCallback) this.mControllerCallbacks.getBroadcastItem(r5)).onQueueTitleChanged(r4);     // Catch: Throwable -> L9 RemoteException -> L17
        L11:
            r5 = r5 - 1;
            goto L5
        L12:
            this.mControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        private void sendRepeatMode(int r4) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r5 < 0) goto L12;
            ((IMediaControllerCallback) this.mControllerCallbacks.getBroadcastItem(r5)).onRepeatModeChanged(r4);     // Catch: Throwable -> L9 RemoteException -> L17
        L11:
            r5 = r5 - 1;
            goto L5
        L12:
            this.mControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        private void sendSessionDestroyed() {
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r4 = this.mControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r4 < 0) goto L12;
            ((IMediaControllerCallback) this.mControllerCallbacks.getBroadcastItem(r4)).onSessionDestroyed();     // Catch: Throwable -> L9 RemoteException -> L17
        L11:
            r4 = r4 - 1;
            goto L5
        L12:
            this.mControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            this.mControllerCallbacks.kill();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        private void sendShuffleMode(int r4) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r5 < 0) goto L12;
            ((IMediaControllerCallback) this.mControllerCallbacks.getBroadcastItem(r5)).onShuffleModeChanged(r4);     // Catch: Throwable -> L9 RemoteException -> L17
        L11:
            r5 = r5 - 1;
            goto L5
        L12:
            this.mControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        private void sendState(PlaybackStateCompat r4) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r5 < 0) goto L12;
            ((IMediaControllerCallback) this.mControllerCallbacks.getBroadcastItem(r5)).onPlaybackStateChanged(r4);     // Catch: Throwable -> L9 RemoteException -> L17
        L11:
            r5 = r5 - 1;
            goto L5
        L12:
            this.mControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        void adjustVolume(int r3, int r4) {
            if (this.mVolumeType != 2) goto L8;
            VolumeProviderCompat r5 = this.mVolumeProvider;
            if (r5 == null) goto L10;
            r5.onAdjustVolume(r3);
            return;
        L10:
            return;
        L8:
            this.mAudioManager.adjustStreamVolume(this.mLocalStream, r3, r4);
        }

        RemoteControlClient.MetadataEditor buildRccMetadata(Bundle r7) {
            RemoteControlClient.MetadataEditor r3 = this.mRcc.editMetadata(true);
            if (r7 != null) goto L6;
        L56:
            return r3;
        L6:
            if (r7.containsKey(MediaMetadataCompat.METADATA_KEY_ART) == false) goto L12;
            Bitmap r4 = (Bitmap) r7.getParcelable(MediaMetadataCompat.METADATA_KEY_ART);
            if (r4 == null) goto L10;
            r4 = r4.copy(r4.getConfig(), false);
        L10:
            r3.putBitmap(100, r4);
        L18:
            if (r7.containsKey(MediaMetadataCompat.METADATA_KEY_ALBUM) == false) goto L21;
            r3.putString(1, r7.getString(MediaMetadataCompat.METADATA_KEY_ALBUM));
        L21:
            if (r7.containsKey("android.media.metadata.ALBUM_ARTIST") == false) goto L24;
            r3.putString(13, r7.getString("android.media.metadata.ALBUM_ARTIST"));
        L24:
            if (r7.containsKey("android.media.metadata.ARTIST") == false) goto L27;
            r3.putString(2, r7.getString("android.media.metadata.ARTIST"));
        L27:
            if (r7.containsKey("android.media.metadata.AUTHOR") == false) goto L30;
            r3.putString(3, r7.getString("android.media.metadata.AUTHOR"));
        L30:
            if (r7.containsKey(MediaMetadataCompat.METADATA_KEY_COMPILATION) == false) goto L33;
            r3.putString(15, r7.getString(MediaMetadataCompat.METADATA_KEY_COMPILATION));
        L33:
            if (r7.containsKey("android.media.metadata.COMPOSER") == false) goto L36;
            r3.putString(4, r7.getString("android.media.metadata.COMPOSER"));
        L36:
            if (r7.containsKey(MediaMetadataCompat.METADATA_KEY_DATE) == false) goto L39;
            r3.putString(5, r7.getString(MediaMetadataCompat.METADATA_KEY_DATE));
        L39:
            if (r7.containsKey("android.media.metadata.DISC_NUMBER") == false) goto L42;
            r3.putLong(14, r7.getLong("android.media.metadata.DISC_NUMBER"));
        L42:
            if (r7.containsKey("android.media.metadata.DURATION") == false) goto L45;
            r3.putLong(9, r7.getLong("android.media.metadata.DURATION"));
        L45:
            if (r7.containsKey(MediaMetadataCompat.METADATA_KEY_GENRE) == false) goto L48;
            r3.putString(6, r7.getString(MediaMetadataCompat.METADATA_KEY_GENRE));
        L48:
            if (r7.containsKey("android.media.metadata.TITLE") == false) goto L51;
            r3.putString(7, r7.getString("android.media.metadata.TITLE"));
        L51:
            if (r7.containsKey("android.media.metadata.TRACK_NUMBER") == false) goto L54;
            r3.putLong(0, r7.getLong("android.media.metadata.TRACK_NUMBER"));
        L54:
            if (r7.containsKey(MediaMetadataCompat.METADATA_KEY_WRITER) == false) goto L56;
            r3.putString(11, r7.getString(MediaMetadataCompat.METADATA_KEY_WRITER));
            goto L56
        L12:
            if (r7.containsKey(MediaMetadataCompat.METADATA_KEY_ALBUM_ART) == false) goto L18;
            Bitmap r5 = (Bitmap) r7.getParcelable(MediaMetadataCompat.METADATA_KEY_ALBUM_ART);
            if (r5 == null) goto L16;
            r5 = r5.copy(r5.getConfig(), false);
        L16:
            r3.putBitmap(100, r5);
            goto L18
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public Callback getCallback() {
            Object r3 = this.mLock;
            monitor-enter(r3);
            Callback r4 = this.mCallback;     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public String getCallingPackage() {
            return null;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public MediaSessionManager.RemoteUserInfo getCurrentControllerInfo() {
            Object r3 = this.mLock;
            monitor-enter(r3);
            MediaSessionManager.RemoteUserInfo r4 = this.mRemoteUserInfo;     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public Object getMediaSession() {
            return null;
        }

        String getPackageNameForUid(int r3) {
            String r4 = this.mContext.getPackageManager().getNameForUid(r3);
            if (TextUtils.isEmpty(r4) == false) goto L6;
            return MediaSessionManager.RemoteUserInfo.LEGACY_CONTROLLER;
        L6:
            return r4;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public PlaybackStateCompat getPlaybackState() {
            Object r3 = this.mLock;
            monitor-enter(r3);
            PlaybackStateCompat r4 = this.mState;     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        int getRccStateFromState(int r3) {
            switch(r3) {
                case 0: goto L23;
                case 1: goto L21;
                case 2: goto L19;
                case 3: goto L17;
                case 4: goto L15;
                case 5: goto L13;
                case 6: goto L11;
                case 7: goto L9;
                case 8: goto L11;
                case 9: goto L7;
                case 10: goto L5;
                case 11: goto L5;
                default: goto L3;
            };
        L3:
            return -1;
        L5:
            return 6;
        L7:
            return 7;
        L9:
            return 9;
        L11:
            return 8;
        L13:
            return 5;
        L15:
            return 4;
        L17:
            return 3;
        L19:
            return 2;
        L21:
            return 1;
        L23:
            return 0;
        }

        int getRccTransportControlFlagsFromActions(long r7) {
            if ((1 & r7) == 0) goto L5;
            int r3 = 32;
        L7:
            if ((2 & r7) == 0) goto L10;
            r3 = r3 | 16;
        L10:
            if ((4 & r7) == 0) goto L13;
            r3 = r3 | 4;
        L13:
            if ((8 & r7) == 0) goto L16;
            r3 = r3 | 2;
        L16:
            if ((16 & r7) == 0) goto L19;
            r3 = r3 | 1;
        L19:
            if ((32 & r7) == 0) goto L22;
            r3 = r3 | 128;
        L22:
            if ((64 & r7) == 0) goto L25;
            r3 = r3 | 64;
        L25:
            if ((r7 & 512) != 0) goto L27;
            return r3;
        L27:
            return r3 | 8;
        L5:
            r3 = 0;
            goto L7
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public Object getRemoteControlClient() {
            return null;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public Token getSessionToken() {
            return this.mToken;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public boolean isActive() {
            return this.mIsActive;
        }

        void postToHandler(int r3, int r4, int r5, Object r6, Bundle r7) {
            Object r8 = this.mLock;
            monitor-enter(r8);
            MessageHandler r9 = this.mHandler;     // Catch: Throwable -> L9
            if (r9 == null) goto L15;
            Message r10 = r9.obtainMessage(r3, r4, r5, r6);     // Catch: Throwable -> L9
            Bundle r11 = new Bundle();     // Catch: Throwable -> L9
            int r12 = Binder.getCallingUid();     // Catch: Throwable -> L9
            r11.putInt("data_calling_uid", r12);     // Catch: Throwable -> L9
            r11.putString(MediaSessionCompat.DATA_CALLING_PACKAGE, getPackageNameForUid(r12));     // Catch: Throwable -> L9
            int r13 = Binder.getCallingPid();     // Catch: Throwable -> L9
            if (r13 <= 0) goto L11;
            r11.putInt("data_calling_pid", r13);     // Catch: Throwable -> L9
        L12:
            if (r7 == null) goto L14;
            r11.putBundle(MediaSessionCompat.DATA_EXTRAS, r7);     // Catch: Throwable -> L9
        L14:
            r10.setData(r11);     // Catch: Throwable -> L9
            r10.sendToTarget();     // Catch: Throwable -> L9
            goto L15
        L11:
            r11.putInt("data_calling_pid", -1);     // Catch: Throwable -> L9
        L15:
            monitor-exit(r8);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        void registerMediaButtonEventReceiver(PendingIntent r3, ComponentName r4) {
            this.mAudioManager.registerMediaButtonEventReceiver(r4);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void release() {
            this.mIsActive = false;
            this.mDestroyed = true;
            updateMbrAndRcc();
            sendSessionDestroyed();
            setCallback(null, null);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void sendSessionEvent(String r3, Bundle r4) {
            sendEvent(r3, r4);
        }

        void sendVolumeInfoChanged(ParcelableVolumeInfo r4) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            int r5 = this.mControllerCallbacks.beginBroadcast() - 1;     // Catch: Throwable -> L9
        L5:
            if (r5 < 0) goto L12;
            ((IMediaControllerCallback) this.mControllerCallbacks.getBroadcastItem(r5)).onVolumeInfoChanged(r4);     // Catch: Throwable -> L9 RemoteException -> L17
        L11:
            r5 = r5 - 1;
            goto L5
        L12:
            this.mControllerCallbacks.finishBroadcast();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setActive(boolean r3) {
            if (r3 != this.mIsActive) goto L5;
            return;
        L5:
            this.mIsActive = r3;
            updateMbrAndRcc();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setCallback(Callback r5, Handler r6) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            MessageHandler r4 = this.mHandler;     // Catch: Throwable -> L7
            if (r4 == null) goto L9;
            r4.removeCallbacksAndMessages(null);     // Catch: Throwable -> L7
        L9:
            if (r5 == null) goto L13;
            if (r6 == null) goto L13;
            MessageHandler r7 = new MessageHandler(this, r6.getLooper());     // Catch: Throwable -> L7
        L14:
            this.mHandler = r7;     // Catch: Throwable -> L7
            if (this.mCallback != r5) goto L17;
        L19:
            this.mCallback = r5;     // Catch: Throwable -> L7
            if (this.mCallback == null) goto L22;
            this.mCallback.setSessionImpl(this, r6);     // Catch: Throwable -> L7
        L22:
            monitor-exit(r3);     // Catch: Throwable -> L7
            return;
        L17:
            if (this.mCallback == null) goto L19;
            this.mCallback.setSessionImpl(null, null);     // Catch: Throwable -> L7
        L13:
            r7 = null;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setCaptioningEnabled(boolean r3) {
            if (this.mCaptioningEnabled == r3) goto L6;
            this.mCaptioningEnabled = r3;
            sendCaptioningEnabled(r3);
            return;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setCurrentControllerInfo(MediaSessionManager.RemoteUserInfo r3) {
            Object r4 = this.mLock;
            monitor-enter(r4);
            this.mRemoteUserInfo = r3;     // Catch: Throwable -> L7
            monitor-exit(r4);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setExtras(Bundle r3) {
            this.mExtras = r3;
            sendExtras(r3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setFlags(int r3) {
            Object r4 = this.mLock;
            monitor-enter(r4);
            this.mFlags = r3 | 3;     // Catch: Throwable -> L8
            monitor-exit(r4);     // Catch: Throwable -> L8
            return;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setMediaButtonReceiver(PendingIntent r3) {
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setMetadata(MediaMetadataCompat r3) {
            if (r3 == null) goto L4;
            r3 = new MediaMetadataCompat.Builder(r3, MediaSessionCompat.sMaxBitmapSize).build();
        L4:
            Object r4 = this.mLock;
            monitor-enter(r4);
            this.mMetadata = r3;     // Catch: Throwable -> L16
            monitor-exit(r4);     // Catch: Throwable -> L16
            sendMetadata(r3);
            if (this.mIsActive == true) goto L11;
            return;
        L11:
            if (r3 != null) goto L13;
            Bundle r5 = null;
        L14:
            buildRccMetadata(r5).apply();
            return;
        L13:
            r5 = r3.getBundle();
        L16:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setPlaybackState(PlaybackStateCompat r4) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            this.mState = r4;     // Catch: Throwable -> L14
            monitor-exit(r3);     // Catch: Throwable -> L14
            sendState(r4);
            if (this.mIsActive == true) goto L9;
            return;
        L9:
            if (r4 != null) goto L12;
            this.mRcc.setPlaybackState(0);
            this.mRcc.setTransportControlFlags(0);
            return;
        L12:
            setRccState(r4);
            this.mRcc.setTransportControlFlags(getRccTransportControlFlagsFromActions(r4.getActions()));
            return;
        L14:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setPlaybackToLocal(int r7) {
            VolumeProviderCompat r3 = this.mVolumeProvider;
            if (r3 == null) goto L5;
            r3.setCallback(null);
        L5:
            this.mLocalStream = r7;
            this.mVolumeType = 1;
            int r4 = this.mVolumeType;
            int r5 = this.mLocalStream;
            sendVolumeInfoChanged(new ParcelableVolumeInfo(r4, r5, 2, this.mAudioManager.getStreamMaxVolume(r5), this.mAudioManager.getStreamVolume(this.mLocalStream)));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setPlaybackToRemote(VolumeProviderCompat r8) {
            if (r8 == null) goto L9;
            VolumeProviderCompat r3 = this.mVolumeProvider;
            if (r3 == null) goto L6;
            r3.setCallback(null);
        L6:
            this.mVolumeType = 2;
            this.mVolumeProvider = r8;
            sendVolumeInfoChanged(new ParcelableVolumeInfo(this.mVolumeType, this.mLocalStream, this.mVolumeProvider.getVolumeControl(), this.mVolumeProvider.getMaxVolume(), this.mVolumeProvider.getCurrentVolume()));
            r8.setCallback(this.mVolumeCallback);
            return;
        L9:
            throw new IllegalArgumentException("volumeProvider may not be null");
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setQueue(List<QueueItem> r3) {
            this.mQueue = r3;
            sendQueue(r3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setQueueTitle(CharSequence r3) {
            this.mQueueTitle = r3;
            sendQueueTitle(r3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setRatingType(int r3) {
            this.mRatingType = r3;
        }

        void setRccState(PlaybackStateCompat r3) {
            this.mRcc.setPlaybackState(getRccStateFromState(r3.getState()));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setRegistrationCallback(@Nullable RegistrationCallback r4, @NonNull Handler r5) {
            Object r3 = this.mLock;
            monitor-enter(r3);
            RegistrationCallbackHandler r6 = this.mRegistrationCallbackHandler;     // Catch: Throwable -> L7
            if (r6 == null) goto L9;
            r6.removeCallbacksAndMessages(null);     // Catch: Throwable -> L7
        L9:
            if (r4 == null) goto L11;
            this.mRegistrationCallbackHandler = new RegistrationCallbackHandler(r5.getLooper(), r4);     // Catch: Throwable -> L7
        L12:
            monitor-exit(r3);     // Catch: Throwable -> L7
            return;
        L11:
            this.mRegistrationCallbackHandler = null;     // Catch: Throwable -> L7
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setRepeatMode(int r3) {
            if (this.mRepeatMode == r3) goto L6;
            this.mRepeatMode = r3;
            sendRepeatMode(r3);
            return;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setSessionActivity(PendingIntent r3) {
            Object r4 = this.mLock;
            monitor-enter(r4);
            this.mSessionActivity = r3;     // Catch: Throwable -> L7
            monitor-exit(r4);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void setShuffleMode(int r3) {
            if (this.mShuffleMode == r3) goto L6;
            this.mShuffleMode = r3;
            sendShuffleMode(r3);
            return;
        }

        void setVolumeTo(int r3, int r4) {
            if (this.mVolumeType != 2) goto L8;
            VolumeProviderCompat r5 = this.mVolumeProvider;
            if (r5 == null) goto L10;
            r5.onSetVolumeTo(r3);
            return;
        L10:
            return;
        L8:
            this.mAudioManager.setStreamVolume(this.mLocalStream, r3, r4);
        }

        void unregisterMediaButtonEventReceiver(PendingIntent r3, ComponentName r4) {
            this.mAudioManager.unregisterMediaButtonEventReceiver(r4);
        }

        void updateMbrAndRcc() {
            if (this.mIsActive == false) goto L6;
            registerMediaButtonEventReceiver(this.mMediaButtonReceiverIntent, this.mMediaButtonReceiverComponentName);
            this.mAudioManager.registerRemoteControlClient(this.mRcc);
            setMetadata(this.mMetadata);
            setPlaybackState(this.mState);
            return;
        L6:
            unregisterMediaButtonEventReceiver(this.mMediaButtonReceiverIntent, this.mMediaButtonReceiverComponentName);
            this.mRcc.setPlaybackState(0);
            this.mAudioManager.unregisterRemoteControlClient(this.mRcc);
        }
    }

    public interface OnActiveChangeListener {
        void onActiveChanged();
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = null;
        public static final int UNKNOWN_ID = -1;
        private final MediaDescriptionCompat mDescription;
        private final long mId;
        private MediaSession.QueueItem mItemFwk;

        @RequiresApi(21)
        private static class Api21Impl {
            private Api21Impl() {
            }

            @DoNotInline
            static MediaSession.QueueItem createQueueItem(MediaDescription r3, long r4) {
                return new MediaSession.QueueItem(r3, r4);
            }

            @DoNotInline
            static MediaDescription getDescription(MediaSession.QueueItem r3) {
                return r3.getDescription();
            }

            @DoNotInline
            static long getQueueId(MediaSession.QueueItem r3) {
                return r3.getQueueId();
            }
        }

        static {
            CREATOR = new AnonymousClass1();
        }

        public QueueItem(MediaDescriptionCompat r3, long r4) {
            this(null, r3, r4);
        }

        public static QueueItem fromQueueItem(Object r4) {
            if (r4 == null) goto L5;
            MediaSession.QueueItem r5 = (MediaSession.QueueItem) r4;
            return new QueueItem(r5, MediaDescriptionCompat.fromMediaDescription(Api21Impl.getDescription(r5)), Api21Impl.getQueueId(r5));
        L5:
            return null;
        }

        public static List<QueueItem> fromQueueItemList(List<?> r3) {
            if (r3 == null) goto L8;
            ArrayList r4 = new ArrayList(r3.size());
            Iterator<?> r5 = r3.iterator();
        L5:
            if (r5.hasNext() == false) goto L7;
            r4.add(fromQueueItem(r5.next()));
            goto L5
        L7:
            return r4;
        L8:
            return null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public MediaDescriptionCompat getDescription() {
            return this.mDescription;
        }

        public long getQueueId() {
            return this.mId;
        }

        public Object getQueueItem() {
            MediaSession.QueueItem r3 = this.mItemFwk;
            if (r3 != null) goto L6;
            MediaSession.QueueItem r4 = Api21Impl.createQueueItem((MediaDescription) this.mDescription.getMediaDescription(), this.mId);
            this.mItemFwk = r4;
            return r4;
        L6:
            return r3;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.mDescription + ", Id=" + this.mId + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            this.mDescription.writeToParcel(r3, r4);
            r3.writeLong(this.mId);
        }

        private QueueItem(MediaSession.QueueItem r3, MediaDescriptionCompat r4, long r5) {
            if (r4 == null) goto L11;
            if (r5 == (-1)) goto L9;
            this.mDescription = r4;
            this.mId = r5;
            this.mItemFwk = r3;
            return;
        L9:
            throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
        L11:
            throw new IllegalArgumentException("Description cannot be null");
        }

        QueueItem(Parcel r3) {
            this.mDescription = MediaDescriptionCompat.CREATOR.createFromParcel(r3);
            this.mId = r3.readLong();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface RegistrationCallback {
        void onCallbackRegistered(int r3, int r4);

        void onCallbackUnregistered(int r3, int r4);
    }

    static final class RegistrationCallbackHandler extends Handler {
        private static final int MSG_CALLBACK_REGISTERED = 1001;
        private static final int MSG_CALLBACK_UNREGISTERED = 1002;
        private final RegistrationCallback mCallback;

        RegistrationCallbackHandler(@NonNull Looper r3, @NonNull RegistrationCallback r4) {
            super(r3);
            this.mCallback = r4;
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message r3) {
            super.handleMessage(r3);
            int r4 = r3.what;
            if (r4 != 1001) goto L5;
            this.mCallback.onCallbackRegistered(r3.arg1, r3.arg2);
            return;
        L5:
            if (r4 == 1002) goto L7;
            return;
        L7:
            this.mCallback.onCallbackUnregistered(r3.arg1, r3.arg2);
        }

        public void postCallbackRegistered(int r3, int r4) {
            obtainMessage(1001, r3, r4).sendToTarget();
        }

        public void postCallbackUnregistered(int r3, int r4) {
            obtainMessage(1002, r3, r4).sendToTarget();
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = null;
        ResultReceiver mResultReceiver;

        static {
            CREATOR = new AnonymousClass1();
        }

        public ResultReceiverWrapper(@NonNull ResultReceiver r3) {
            this.mResultReceiver = r3;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            this.mResultReceiver.writeToParcel(r3, r4);
        }

        ResultReceiverWrapper(Parcel r3) {
            this.mResultReceiver = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(r3);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = null;

        @GuardedBy("mLock")
        private IMediaSession mExtraBinder;
        private final Object mInner;
        private final Object mLock;

        @GuardedBy("mLock")
        private VersionedParcelable mSession2Token;

        static {
            CREATOR = new AnonymousClass1();
        }

        Token(Object r3) {
            this(r3, null, null);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public static Token fromBundle(Bundle r4) {
            if (r4 != null) goto L5;
            return null;
        L5:
            r4.setClassLoader(Token.class.getClassLoader());
            IMediaSession r3 = IMediaSession.Stub.asInterface(BundleCompat.getBinder(r4, MediaSessionCompat.KEY_EXTRA_BINDER));
            VersionedParcelable r5 = ParcelUtils.getVersionedParcelable(r4, MediaSessionCompat.KEY_SESSION2_TOKEN);
            Token r6 = (Token) r4.getParcelable(MediaSessionCompat.KEY_TOKEN);
            if (r6 != null) goto L9;
            return null;
        L9:
            return new Token(r6.mInner, r3, r5);
        }

        public static Token fromToken(Object r3) {
            return fromToken(r3, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof Token) == true) goto L8;
            return false;
        L8:
            Token r5 = (Token) r4;
            Object r3 = this.mInner;
            if (r3 == null) goto L11;
            Object r6 = r5.mInner;
            if (r6 != null) goto L18;
            return false;
        L18:
            return r3.equals(r6);
        L11:
            if (r5.mInner != null) goto L13;
            return true;
        L13:
            return false;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public IMediaSession getExtraBinder() {
            Object r3 = this.mLock;
            monitor-enter(r3);
            IMediaSession r4 = this.mExtraBinder;     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public VersionedParcelable getSession2Token() {
            Object r3 = this.mLock;
            monitor-enter(r3);
            VersionedParcelable r4 = this.mSession2Token;     // Catch: Throwable -> L7
            monitor-exit(r3);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        public Object getToken() {
            return this.mInner;
        }

        public int hashCode() {
            Object r3 = this.mInner;
            if (r3 != null) goto L7;
            return 0;
        L7:
            return r3.hashCode();
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public void setExtraBinder(IMediaSession r3) {
            Object r4 = this.mLock;
            monitor-enter(r4);
            this.mExtraBinder = r3;     // Catch: Throwable -> L7
            monitor-exit(r4);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void setSession2Token(VersionedParcelable r3) {
            Object r4 = this.mLock;
            monitor-enter(r4);
            this.mSession2Token = r3;     // Catch: Throwable -> L7
            monitor-exit(r4);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putParcelable(MediaSessionCompat.KEY_TOKEN, this);
            Object r4 = this.mLock;
            monitor-enter(r4);
            IMediaSession r5 = this.mExtraBinder;     // Catch: Throwable -> L7
            if (r5 == null) goto L9;
            BundleCompat.putBinder(r3, MediaSessionCompat.KEY_EXTRA_BINDER, r5.asBinder());     // Catch: Throwable -> L7
        L9:
            VersionedParcelable r6 = this.mSession2Token;     // Catch: Throwable -> L7
            if (r6 == null) goto L12;
            ParcelUtils.putVersionedParcelable(r3, MediaSessionCompat.KEY_SESSION2_TOKEN, r6);     // Catch: Throwable -> L7
        L12:
            monitor-exit(r4);     // Catch: Throwable -> L7
            return r3;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            r3.writeParcelable((Parcelable) this.mInner, r4);
        }

        Token(Object r3, IMediaSession r4) {
            this(r3, r4, null);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static Token fromToken(Object r3, IMediaSession r4) {
            if (r3 != null) goto L4;
            return null;
        L4:
            if ((r3 instanceof MediaSession.Token) == false) goto L8;
            return new Token(r3, r4);
        L8:
            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
        }

        Token(Object r3, IMediaSession r4, VersionedParcelable r5) {
            this.mLock = new Object();
            this.mInner = r3;
            this.mExtraBinder = r4;
            this.mSession2Token = r5;
        }
    }

    public MediaSessionCompat(@NonNull Context r3, @NonNull String r4) {
        this(r3, r4, null, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void ensureClassLoader(@Nullable Bundle r3) {
        if (r3 == null) goto L5;
        r3.setClassLoader(MediaSessionCompat.class.getClassLoader());
        return;
    }

    public static MediaSessionCompat fromMediaSession(Context r3, Object r4) {
        int r5 = Build.VERSION.SDK_INT;
        if (r3 == null) goto L15;
        if (r4 != null) goto L7;
        return null;
    L7:
        if (r5 < 29) goto L10;
        MediaSessionImpl r6 = new MediaSessionImplApi29(r4);
    L14:
        return new MediaSessionCompat(r3, r6);
    L10:
        if (r5 < 28) goto L12;
        r6 = new MediaSessionImplApi28(r4);
        goto L14
    L12:
        r6 = new MediaSessionImplApi21(r4);
        goto L14
    L15:
        return null;
    }

    static PlaybackStateCompat getStateWithUpdatedPosition(PlaybackStateCompat r14, MediaMetadataCompat r15) {
        if (r14 == null) goto L30;
        long r3 = -1;
        if (r14.getPosition() != (-1)) goto L7;
        return r14;
    L7:
        if (r14.getState() != 3) goto L9;
    L12:
        long r4 = r14.getLastPositionUpdateTime();
        if (r4 <= 0) goto L32;
        long r12 = SystemClock.elapsedRealtime();
        long r5 = ((long) (r14.getPlaybackSpeed() * (r12 - r4))) + r14.getPosition();
        if (r15 == null) goto L20;
        if (r15.containsKey("android.media.metadata.DURATION") == false) goto L20;
        r3 = r15.getLong("android.media.metadata.DURATION");
    L20:
        if (r3 < 0) goto L25;
        if (r5 <= r3) goto L25;
        long r9 = r3;
    L29:
        return new PlaybackStateCompat.Builder(r14).setState(r14.getState(), r9, r14.getPlaybackSpeed(), r12).build();
    L25:
        if (r5 >= 0) goto L27;
        r9 = 0;
        goto L29
    L27:
        r9 = r5;
        goto L29
    L32:
        return r14;
    L9:
        if (r14.getState() == 4) goto L12;
        if (r14.getState() == 5) goto L12;
        return r14;
    L30:
        return r14;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Bundle unparcelWithClassLoader(@Nullable Bundle r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        ensureClassLoader(r3);
        r3.isEmpty();     // Catch: BadParcelableException -> L8
        return r3;
    L8:
        Log.e(TAG, "Could not unparcel the data.");
        return null;
    }

    public void addOnActiveChangeListener(OnActiveChangeListener r3) {
        if (r3 == null) goto L6;
        this.mActiveListeners.add(r3);
        return;
    L6:
        throw new IllegalArgumentException("Listener may not be null");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String getCallingPackage() {
        return this.mImpl.getCallingPackage();
    }

    public MediaControllerCompat getController() {
        return this.mController;
    }

    @NonNull
    public final MediaSessionManager.RemoteUserInfo getCurrentControllerInfo() {
        return this.mImpl.getCurrentControllerInfo();
    }

    public Object getMediaSession() {
        return this.mImpl.getMediaSession();
    }

    public Object getRemoteControlClient() {
        return this.mImpl.getRemoteControlClient();
    }

    public Token getSessionToken() {
        return this.mImpl.getSessionToken();
    }

    public boolean isActive() {
        return this.mImpl.isActive();
    }

    public void release() {
        this.mImpl.release();
    }

    public void removeOnActiveChangeListener(OnActiveChangeListener r3) {
        if (r3 == null) goto L6;
        this.mActiveListeners.remove(r3);
        return;
    L6:
        throw new IllegalArgumentException("Listener may not be null");
    }

    public void sendSessionEvent(String r3, Bundle r4) {
        if (TextUtils.isEmpty(r3) == true) goto L7;
        this.mImpl.sendSessionEvent(r3, r4);
        return;
    L7:
        throw new IllegalArgumentException("event cannot be null or empty");
    }

    public void setActive(boolean r3) {
        this.mImpl.setActive(r3);
        Iterator<OnActiveChangeListener> r4 = this.mActiveListeners.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().onActiveChanged();
        goto L4
    }

    public void setCallback(Callback r3) {
        setCallback(r3, null);
    }

    public void setCaptioningEnabled(boolean r3) {
        this.mImpl.setCaptioningEnabled(r3);
    }

    public void setExtras(Bundle r3) {
        this.mImpl.setExtras(r3);
    }

    public void setFlags(int r3) {
        this.mImpl.setFlags(r3);
    }

    public void setMediaButtonReceiver(PendingIntent r3) {
        this.mImpl.setMediaButtonReceiver(r3);
    }

    public void setMetadata(MediaMetadataCompat r3) {
        this.mImpl.setMetadata(r3);
    }

    public void setPlaybackState(PlaybackStateCompat r3) {
        this.mImpl.setPlaybackState(r3);
    }

    public void setPlaybackToLocal(int r3) {
        this.mImpl.setPlaybackToLocal(r3);
    }

    public void setPlaybackToRemote(VolumeProviderCompat r3) {
        if (r3 == null) goto L6;
        this.mImpl.setPlaybackToRemote(r3);
        return;
    L6:
        throw new IllegalArgumentException("volumeProvider may not be null!");
    }

    public void setQueue(List<QueueItem> r7) {
        if (r7 == null) goto L14;
        HashSet r3 = new HashSet();
        Iterator<QueueItem> r4 = r7.iterator();
    L5:
        if (r4.hasNext() == false) goto L14;
        QueueItem r5 = r4.next();
        if (r5 == null) goto L13;
        if (r3.contains(Long.valueOf(r5.getQueueId())) == false) goto L11;
        Log.e(TAG, "Found duplicate queue id: " + r5.getQueueId(), new IllegalArgumentException("id of each queue item should be unique"));
    L11:
        r3.add(Long.valueOf(r5.getQueueId()));
        goto L5
    L13:
        throw new IllegalArgumentException("queue shouldn't have null items");
    L14:
        this.mImpl.setQueue(r7);
    }

    public void setQueueTitle(CharSequence r3) {
        this.mImpl.setQueueTitle(r3);
    }

    public void setRatingType(int r3) {
        this.mImpl.setRatingType(r3);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setRegistrationCallback(@Nullable RegistrationCallback r3, @NonNull Handler r4) {
        this.mImpl.setRegistrationCallback(r3, r4);
    }

    public void setRepeatMode(int r3) {
        this.mImpl.setRepeatMode(r3);
    }

    public void setSessionActivity(PendingIntent r3) {
        this.mImpl.setSessionActivity(r3);
    }

    public void setShuffleMode(int r3) {
        this.mImpl.setShuffleMode(r3);
    }

    public MediaSessionCompat(@NonNull Context r7, @NonNull String r8, @Nullable ComponentName r9, @Nullable PendingIntent r10) {
        this(r7, r8, r9, r10, null);
    }

    public void setCallback(Callback r3, Handler r4) {
        if (r3 != null) goto L5;
        this.mImpl.setCallback(null, null);
        return;
    L5:
        MediaSessionImpl r5 = this.mImpl;
        if (r4 != null) goto L9;
        r4 = new Handler();
    L9:
        r5.setCallback(r3, r4);
    }

    public MediaSessionCompat(@NonNull Context r8, @NonNull String r9, @Nullable ComponentName r10, @Nullable PendingIntent r11, @Nullable Bundle r12) {
        this(r8, r9, r10, r11, r12, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public MediaSessionCompat(@NonNull Context r3, @NonNull String r4, @Nullable ComponentName r5, @Nullable PendingIntent r6, @Nullable Bundle r7, @Nullable VersionedParcelable r8) {
        this.mActiveListeners = new ArrayList();
        if (r3 == null) goto L35;
        if (TextUtils.isEmpty(r4) == true) goto L33;
        if (r5 != null) goto L10;
        r5 = MediaButtonReceiver.getMediaButtonReceiverComponent(r3);
        if (r5 != null) goto L10;
        Log.w(TAG, "Couldn't find a unique registered media button receiver in the given context.");
    L10:
        if (r5 == null) goto L17;
        if (r6 != null) goto L17;
        Intent r9 = new Intent("android.intent.action.MEDIA_BUTTON");
        r9.setComponent(r5);
        if (Build.VERSION.SDK_INT < 31) goto L15;
        int r10 = 33554432;
    L16:
        r6 = PendingIntent.getBroadcast(r3, 0, r9, r10);
        goto L17
    L15:
        r10 = 0;
    L17:
        int r11 = Build.VERSION.SDK_INT;
        if (r11 < 29) goto L21;
        this.mImpl = new MediaSessionImplApi29(r3, r4, r8, r7);
    L25:
        if (Looper.myLooper() == null) goto L27;
        Looper r12 = Looper.myLooper();
    L28:
        setCallback(new AnonymousClass1(this), new Handler(r12));
        this.mImpl.setMediaButtonReceiver(r6);
        this.mController = new MediaControllerCompat(r3, this);
        if (sMaxBitmapSize != 0) goto L36;
        sMaxBitmapSize = (int) (TypedValue.applyDimension(1, 320.0f, r3.getResources().getDisplayMetrics()) + 0.5f);
        return;
    L36:
        return;
    L27:
        r12 = Looper.getMainLooper();
        goto L28
    L21:
        if (r11 < 28) goto L23;
        this.mImpl = new MediaSessionImplApi28(r3, r4, r8, r7);
        goto L25
    L23:
        this.mImpl = new MediaSessionImplApi22(r3, r4, r8, r7);
        goto L25
    L33:
        throw new IllegalArgumentException("tag must not be null or empty");
    L35:
        throw new IllegalArgumentException("context must not be null");
    }

    private MediaSessionCompat(Context r3, MediaSessionImpl r4) {
        this.mActiveListeners = new ArrayList();
        this.mImpl = r4;
        this.mController = new MediaControllerCompat(r3, this);
    }
}
