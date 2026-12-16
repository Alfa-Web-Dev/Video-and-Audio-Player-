package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActionMode {
    private Object mTag;
    private boolean mTitleOptionalHint;

    public interface Callback {
        boolean onActionItemClicked(ActionMode r3, MenuItem r4);

        boolean onCreateActionMode(ActionMode r3, Menu r4);

        void onDestroyActionMode(ActionMode r3);

        boolean onPrepareActionMode(ActionMode r3, Menu r4);
    }

    public ActionMode() {
    }

    public abstract void finish();

    public abstract View getCustomView();

    public abstract Menu getMenu();

    public abstract MenuInflater getMenuInflater();

    public abstract CharSequence getSubtitle();

    public Object getTag() {
        return this.mTag;
    }

    public abstract CharSequence getTitle();

    public boolean getTitleOptionalHint() {
        return this.mTitleOptionalHint;
    }

    public abstract void invalidate();

    public boolean isTitleOptional() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean isUiFocusable() {
        return true;
    }

    public abstract void setCustomView(View r3);

    public abstract void setSubtitle(int r3);

    public abstract void setSubtitle(CharSequence r3);

    public void setTag(Object r3) {
        this.mTag = r3;
    }

    public abstract void setTitle(int r3);

    public abstract void setTitle(CharSequence r3);

    public void setTitleOptionalHint(boolean r3) {
        this.mTitleOptionalHint = r3;
    }
}
