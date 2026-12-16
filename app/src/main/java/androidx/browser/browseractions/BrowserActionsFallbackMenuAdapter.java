package androidx.browser.browseractions;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.browser.R;
import androidx.core.content.res.ResourcesCompat;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class BrowserActionsFallbackMenuAdapter extends BaseAdapter {
    private final Context mContext;
    private final List<BrowserActionItem> mMenuItems;

    static class ViewHolderItem {
        final ImageView mIcon;
        final TextView mText;

        ViewHolderItem(ImageView r3, TextView r4) {
            this.mIcon = r3;
            this.mText = r4;
        }
    }

    BrowserActionsFallbackMenuAdapter(List<BrowserActionItem> r3, Context r4) {
        this.mMenuItems = r3;
        this.mContext = r4;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mMenuItems.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int r3) {
        return this.mMenuItems.get(r3);
    }

    @Override // android.widget.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // android.widget.Adapter
    public View getView(int r4, View r5, ViewGroup r6) {
        BrowserActionItem r7 = this.mMenuItems.get(r4);
        if (r5 != null) goto L10;
        r5 = LayoutInflater.from(this.mContext).inflate(R.layout.browser_actions_context_menu_row, null);
        ImageView r3 = (ImageView) r5.findViewById(R.id.browser_actions_menu_item_icon);
        TextView r8 = (TextView) r5.findViewById(R.id.browser_actions_menu_item_text);
        if (r3 == null) goto L9;
        if (r8 == null) goto L9;
        final ViewHolderItem r9 = new ViewHolderItem(r3, r8);
        r5.setTag(r9);
    L11:
        final String r10 = r7.getTitle();
        r9.mText.setText(r10);
        if (r7.getIconId() == 0) goto L16;
        Drawable r11 = ResourcesCompat.getDrawable(this.mContext.getResources(), r7.getIconId(), null);
        r9.mIcon.setImageDrawable(r11);
        return r5;
    L16:
        if (r7.getIconUri() == null) goto L19;
        final ListenableFuture<Bitmap> r12 = BrowserServiceFileProvider.loadBitmap(this.mContext.getContentResolver(), r7.getIconUri());
        r12.addListener(new AnonymousClass1(this, r10, r9, r12), new AnonymousClass2(this));
        return r5;
    L19:
        r9.mIcon.setImageBitmap(null);
        r9.mIcon.setVisibility(4);
        return r5;
    L9:
        throw new IllegalStateException("Browser Actions fallback UI does not contain necessary Views.");
    L10:
        r9 = (ViewHolderItem) r5.getTag();
        goto L11
    }
}
