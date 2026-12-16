package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ActionProvider;

/* JADX INFO: loaded from: classes.dex */
public class ShareActionProvider extends ActionProvider {
    private static final int DEFAULT_INITIAL_ACTIVITY_COUNT = 4;
    public static final String DEFAULT_SHARE_HISTORY_FILE_NAME = "share_history.xml";
    final Context mContext;
    private int mMaxShownActivityCount;
    private ActivityChooserModel.OnChooseActivityListener mOnChooseActivityListener;
    private final ShareMenuItemOnMenuItemClickListener mOnMenuItemClickListener;
    OnShareTargetSelectedListener mOnShareTargetSelectedListener;
    String mShareHistoryFileName;

    public interface OnShareTargetSelectedListener {
        boolean onShareTargetSelected(ShareActionProvider r3, Intent r4);
    }

    private class ShareActivityChooserModelPolicy implements ActivityChooserModel.OnChooseActivityListener {
        final /* synthetic */ ShareActionProvider this$0;

        ShareActivityChooserModelPolicy(ShareActionProvider r3) {
            this.this$0 = r3;
        }

        @Override // androidx.appcompat.widget.ActivityChooserModel.OnChooseActivityListener
        public boolean onChooseActivity(ActivityChooserModel r3, Intent r4) {
            ShareActionProvider r5 = this.this$0;
            OnShareTargetSelectedListener r6 = r5.mOnShareTargetSelectedListener;
            if (r6 == null) goto L7;
            r6.onShareTargetSelected(r5, r4);
            return false;
        L7:
            return false;
        }
    }

    private class ShareMenuItemOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {
        final /* synthetic */ ShareActionProvider this$0;

        ShareMenuItemOnMenuItemClickListener(ShareActionProvider r3) {
            this.this$0 = r3;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem r3) {
            ShareActionProvider r4 = this.this$0;
            Intent r5 = ActivityChooserModel.get(r4.mContext, r4.mShareHistoryFileName).chooseActivity(r3.getItemId());
            if (r5 == null) goto L12;
            String r6 = r5.getAction();
            if ("android.intent.action.SEND".equals(r6) == false) goto L7;
        L8:
            this.this$0.updateIntent(r5);
        L9:
            this.this$0.mContext.startActivity(r5);
            return true;
        L7:
            if ("android.intent.action.SEND_MULTIPLE".equals(r6) == false) goto L9;
        L12:
            return true;
        }
    }

    public ShareActionProvider(Context r3) {
        super(r3);
        this.mMaxShownActivityCount = 4;
        this.mOnMenuItemClickListener = new ShareMenuItemOnMenuItemClickListener(this);
        this.mShareHistoryFileName = DEFAULT_SHARE_HISTORY_FILE_NAME;
        this.mContext = r3;
    }

    private void setActivityChooserPolicyIfNeeded() {
        if (this.mOnShareTargetSelectedListener != null) goto L6;
        return;
    L6:
        if (this.mOnChooseActivityListener != null) goto L8;
        this.mOnChooseActivityListener = new ShareActivityChooserModelPolicy(this);
    L8:
        ActivityChooserModel.get(this.mContext, this.mShareHistoryFileName).setOnChooseActivityListener(this.mOnChooseActivityListener);
    }

    @Override // androidx.core.view.ActionProvider
    public boolean hasSubMenu() {
        return true;
    }

    @Override // androidx.core.view.ActionProvider
    public View onCreateActionView() {
        ActivityChooserView r3 = new ActivityChooserView(this.mContext);
        if (r3.isInEditMode() == true) goto L5;
        r3.setActivityChooserModel(ActivityChooserModel.get(this.mContext, this.mShareHistoryFileName));
    L5:
        TypedValue r4 = new TypedValue();
        this.mContext.getTheme().resolveAttribute(R.attr.actionModeShareDrawable, r4, true);
        r3.setExpandActivityOverflowButtonDrawable(AppCompatResources.getDrawable(this.mContext, r4.resourceId));
        r3.setProvider(this);
        r3.setDefaultActionButtonContentDescription(R.string.abc_shareactionprovider_share_with_application);
        r3.setExpandActivityOverflowButtonContentDescription(R.string.abc_shareactionprovider_share_with);
        return r3;
    }

    @Override // androidx.core.view.ActionProvider
    public void onPrepareSubMenu(SubMenu r9) {
        r9.clear();
        ActivityChooserModel r3 = ActivityChooserModel.get(this.mContext, this.mShareHistoryFileName);
        PackageManager r4 = this.mContext.getPackageManager();
        int r5 = r3.getActivityCount();
        int r6 = Math.min(r5, this.mMaxShownActivityCount);
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L5;
        ResolveInfo r8 = r3.getActivity(r7);
        r9.add(0, r7, r7, r8.loadLabel(r4)).setIcon(r8.loadIcon(r4)).setOnMenuItemClickListener(this.mOnMenuItemClickListener);
        r7 = r7 + 1;
        goto L3
    L5:
        if (r6 >= r5) goto L9;
        SubMenu r10 = r9.addSubMenu(0, r6, r6, this.mContext.getString(R.string.abc_activity_chooser_view_see_all));
        int r11 = 0;
    L7:
        if (r11 >= r5) goto L12;
        ResolveInfo r12 = r3.getActivity(r11);
        r10.add(0, r11, r11, r12.loadLabel(r4)).setIcon(r12.loadIcon(r4)).setOnMenuItemClickListener(this.mOnMenuItemClickListener);
        r11 = r11 + 1;
        goto L7
    L12:
        return;
    }

    public void setOnShareTargetSelectedListener(OnShareTargetSelectedListener r3) {
        this.mOnShareTargetSelectedListener = r3;
        setActivityChooserPolicyIfNeeded();
    }

    public void setShareHistoryFileName(String r3) {
        this.mShareHistoryFileName = r3;
        setActivityChooserPolicyIfNeeded();
    }

    public void setShareIntent(Intent r3) {
        if (r3 == null) goto L8;
        String r4 = r3.getAction();
        if ("android.intent.action.SEND".equals(r4) == false) goto L6;
    L7:
        updateIntent(r3);
        goto L8
    L6:
        if ("android.intent.action.SEND_MULTIPLE".equals(r4) == true) goto L7;
    L8:
        ActivityChooserModel.get(this.mContext, this.mShareHistoryFileName).setIntent(r3);
    }

    void updateIntent(Intent r3) {
        r3.addFlags(134742016);
    }
}
