package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.mediarouter.R;
import androidx.mediarouter.media.MediaRouteSelector;
import androidx.mediarouter.media.MediaRouter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MediaRouteChooserDialog extends AppCompatDialog {
    static final int MSG_UPDATE_ROUTES = 1;
    static final String TAG = "MediaRouteChooserDialog";
    private static final long UPDATE_ROUTES_DELAY_MS = 300;
    private RouteAdapter mAdapter;
    private boolean mAttachedToWindow;
    private final MediaRouterCallback mCallback;
    private final Handler mHandler;
    private long mLastUpdateTime;
    private ListView mListView;
    private final MediaRouter mRouter;
    private ArrayList<MediaRouter.RouteInfo> mRoutes;
    private MediaRouteSelector mSelector;
    private TextView mTitleView;

    private final class MediaRouterCallback extends MediaRouter.Callback {
        final /* synthetic */ MediaRouteChooserDialog this$0;

        MediaRouterCallback(MediaRouteChooserDialog r3) {
            this.this$0 = r3;
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteAdded(@NonNull MediaRouter r3, @NonNull MediaRouter.RouteInfo r4) {
            this.this$0.refreshRoutes();
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteChanged(@NonNull MediaRouter r3, @NonNull MediaRouter.RouteInfo r4) {
            this.this$0.refreshRoutes();
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteRemoved(@NonNull MediaRouter r3, @NonNull MediaRouter.RouteInfo r4) {
            this.this$0.refreshRoutes();
        }

        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteSelected(@NonNull MediaRouter r3, @NonNull MediaRouter.RouteInfo r4) {
            this.this$0.dismiss();
        }
    }

    private static final class RouteAdapter extends ArrayAdapter<MediaRouter.RouteInfo> implements AdapterView.OnItemClickListener {
        private final Drawable mDefaultIcon;
        private final LayoutInflater mInflater;
        private final Drawable mSpeakerGroupIcon;
        private final Drawable mSpeakerIcon;
        private final Drawable mTvIcon;

        public RouteAdapter(Context r6, List<MediaRouter.RouteInfo> r7) {
            super(r6, 0, r7);
            this.mInflater = LayoutInflater.from(r6);
            TypedArray r8 = getContext().obtainStyledAttributes(new int[]{R.attr.mediaRouteDefaultIconDrawable, R.attr.mediaRouteTvIconDrawable, R.attr.mediaRouteSpeakerIconDrawable, R.attr.mediaRouteSpeakerGroupIconDrawable});
            this.mDefaultIcon = AppCompatResources.getDrawable(r6, r8.getResourceId(0, 0));
            this.mTvIcon = AppCompatResources.getDrawable(r6, r8.getResourceId(1, 0));
            this.mSpeakerIcon = AppCompatResources.getDrawable(r6, r8.getResourceId(2, 0));
            this.mSpeakerGroupIcon = AppCompatResources.getDrawable(r6, r8.getResourceId(3, 0));
            r8.recycle();
        }

        private Drawable getDefaultIconDrawable(MediaRouter.RouteInfo r3) {
            int r4 = r3.getDeviceType();
            if (r4 == 1) goto L15;
            if (r4 == 2) goto L13;
            if (r3.isGroup() == false) goto L11;
            return this.mSpeakerGroupIcon;
        L11:
            return this.mDefaultIcon;
        L13:
            return this.mSpeakerIcon;
        L15:
            return this.mTvIcon;
        }

        private Drawable getIconDrawable(MediaRouter.RouteInfo r5) {
            Uri r3 = r5.getIconUri();
            if (r3 == null) goto L10;
            Drawable r4 = Drawable.createFromStream(getContext().getContentResolver().openInputStream(r3), null);     // Catch: IOException -> L7
            if (r4 == null) goto L10;
            return r4;
        L7:
            e = move-exception;
            Log.w(MediaRouteChooserDialog.TAG, "Failed to load " + r3, e);
        L10:
            return getDefaultIconDrawable(r5);
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int r6, View r7, ViewGroup r8) {
            if (r7 != null) goto L5;
            r7 = this.mInflater.inflate(R.layout.mr_chooser_list_item, r8, false);
        L5:
            MediaRouter.RouteInfo r9 = (MediaRouter.RouteInfo) getItem(r6);
            TextView r10 = (TextView) r7.findViewById(R.id.mr_chooser_route_name);
            TextView r3 = (TextView) r7.findViewById(R.id.mr_chooser_route_desc);
            r10.setText(r9.getName());
            String r4 = r9.getDescription();
            if (r9.getConnectionState() == 2) goto L10;
            if (r9.getConnectionState() == 1) goto L10;
        L12:
            r10.setGravity(16);
            r3.setVisibility(8);
            r3.setText("");
        L13:
            r7.setEnabled(r9.isEnabled());
            ImageView r11 = (ImageView) r7.findViewById(R.id.mr_chooser_route_icon);
            if (r11 == null) goto L16;
            r11.setImageDrawable(getIconDrawable(r9));
        L16:
            return r7;
        L10:
            if (TextUtils.isEmpty(r4) == true) goto L12;
            r10.setGravity(80);
            r3.setVisibility(0);
            r3.setText(r4);
            goto L13
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int r3) {
            return ((MediaRouter.RouteInfo) getItem(r3)).isEnabled();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> r3, View r4, int r5, long r6) {
            MediaRouter.RouteInfo r7 = (MediaRouter.RouteInfo) getItem(r5);
            if (r7.isEnabled() == false) goto L10;
            ImageView r8 = (ImageView) r4.findViewById(R.id.mr_chooser_route_icon);
            ProgressBar r9 = (ProgressBar) r4.findViewById(R.id.mr_chooser_route_progress_bar);
            if (r8 == null) goto L8;
            if (r9 == null) goto L8;
            r8.setVisibility(8);
            r9.setVisibility(0);
        L8:
            r7.select();
            return;
        }
    }

    static final class RouteComparator implements Comparator<MediaRouter.RouteInfo> {
        public static final RouteComparator sInstance = null;

        static {
            sInstance = new RouteComparator();
        }

        RouteComparator() {
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(MediaRouter.RouteInfo r3, MediaRouter.RouteInfo r4) {
            return compare2(r3, r4);
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(MediaRouter.RouteInfo r3, MediaRouter.RouteInfo r4) {
            return r3.getName().compareToIgnoreCase(r4.getName());
        }
    }

    public MediaRouteChooserDialog(@NonNull Context r3) {
        this(r3, 0);
    }

    @NonNull
    public MediaRouteSelector getRouteSelector() {
        return this.mSelector;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mAttachedToWindow = true;
        this.mRouter.addCallback(this.mSelector, this.mCallback, 1);
        refreshRoutes();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    protected void onCreate(@Nullable Bundle r3) {
        super.onCreate(r3);
        setContentView(R.layout.mr_chooser_dialog);
        this.mRoutes = new ArrayList();
        this.mAdapter = new RouteAdapter(getContext(), this.mRoutes);
        ListView r4 = (ListView) findViewById(R.id.mr_chooser_list);
        this.mListView = r4;
        r4.setAdapter(this.mAdapter);
        this.mListView.setOnItemClickListener(this.mAdapter);
        this.mListView.setEmptyView(findViewById(android.R.id.empty));
        this.mTitleView = (TextView) findViewById(R.id.mr_chooser_title);
        updateLayout();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.mAttachedToWindow = false;
        this.mRouter.removeCallback(this.mCallback);
        this.mHandler.removeMessages(1);
        super.onDetachedFromWindow();
    }

    public boolean onFilterRoute(@NonNull MediaRouter.RouteInfo r3) {
        if (r3.isDefaultOrBluetooth() == false) goto L5;
        return false;
    L5:
        if (r3.isEnabled() == true) goto L7;
        return false;
    L7:
        if (r3.matchesSelector(this.mSelector) == false) goto L13;
        return true;
    L13:
        return false;
    }

    public void onFilterRoutes(@NonNull List<MediaRouter.RouteInfo> r3) {
        int r4 = r3.size();
    L3:
        int r5 = r4 - 1;
        if (r4 <= 0) goto L9;
        if (onFilterRoute(r3.get(r5)) == true) goto L8;
        r3.remove(r5);
    L8:
        r4 = r5;
        goto L3
    }

    public void refreshRoutes() {
        if (this.mAttachedToWindow == false) goto L10;
        ArrayList r3 = new ArrayList(this.mRouter.getRoutes());
        onFilterRoutes(r3);
        Collections.sort(r3, RouteComparator.sInstance);
        if ((SystemClock.uptimeMillis() - this.mLastUpdateTime) < UPDATE_ROUTES_DELAY_MS) goto L8;
        updateRoutes(r3);
        return;
    L8:
        this.mHandler.removeMessages(1);
        Handler r4 = this.mHandler;
        r4.sendMessageAtTime(r4.obtainMessage(1, r3), this.mLastUpdateTime + UPDATE_ROUTES_DELAY_MS);
        return;
    }

    public void setRouteSelector(@NonNull MediaRouteSelector r4) {
        if (r4 == null) goto L11;
        if (this.mSelector.equals(r4) == true) goto L12;
        this.mSelector = r4;
        if (this.mAttachedToWindow == false) goto L8;
        this.mRouter.removeCallback(this.mCallback);
        this.mRouter.addCallback(r4, this.mCallback, 1);
    L8:
        refreshRoutes();
        return;
    L12:
        return;
    L11:
        throw new IllegalArgumentException("selector must not be null");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(@Nullable CharSequence r3) {
        this.mTitleView.setText(r3);
    }

    void updateLayout() {
        getWindow().setLayout(MediaRouteDialogHelper.getDialogWidth(getContext()), -2);
    }

    void updateRoutes(List<MediaRouter.RouteInfo> r3) {
        this.mLastUpdateTime = SystemClock.uptimeMillis();
        this.mRoutes.clear();
        this.mRoutes.addAll(r3);
        this.mAdapter.notifyDataSetChanged();
    }

    public MediaRouteChooserDialog(@NonNull Context r3, int r4) {
        Context r5 = MediaRouterThemeHelper.createThemedDialogContext(r3, r4, false);
        super(r5, MediaRouterThemeHelper.createThemedDialogStyle(r5));
        this.mSelector = MediaRouteSelector.EMPTY;
        this.mHandler = new AnonymousClass1(this);
        this.mRouter = MediaRouter.getInstance(getContext());
        this.mCallback = new MediaRouterCallback(this);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(int r3) {
        this.mTitleView.setText(r3);
    }
}
