package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public abstract class CursorAdapter extends BaseAdapter implements Filterable, CursorFilter.CursorFilterClient {

    @Deprecated
    public static final int FLAG_AUTO_REQUERY = 1;
    public static final int FLAG_REGISTER_CONTENT_OBSERVER = 2;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected boolean mAutoRequery;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected ChangeObserver mChangeObserver;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected Context mContext;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected Cursor mCursor;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected CursorFilter mCursorFilter;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected DataSetObserver mDataSetObserver;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected boolean mDataValid;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected FilterQueryProvider mFilterQueryProvider;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected int mRowIDColumn;

    private class ChangeObserver extends ContentObserver {
        final /* synthetic */ CursorAdapter this$0;

        ChangeObserver(CursorAdapter r3) {
            this.this$0 = r3;
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean r3) {
            this.this$0.onContentChanged();
        }
    }

    private class MyDataSetObserver extends DataSetObserver {
        final /* synthetic */ CursorAdapter this$0;

        MyDataSetObserver(CursorAdapter r3) {
            this.this$0 = r3;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CursorAdapter r3 = this.this$0;
            r3.mDataValid = true;
            r3.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CursorAdapter r3 = this.this$0;
            r3.mDataValid = false;
            r3.notifyDataSetInvalidated();
        }
    }

    @Deprecated
    public CursorAdapter(Context r3, Cursor r4) {
        init(r3, r4, 1);
    }

    public abstract void bindView(View r3, Context r4, Cursor r5);

    public void changeCursor(Cursor r3) {
        Cursor r4 = swapCursor(r3);
        if (r4 == null) goto L6;
        r4.close();
        return;
    }

    public CharSequence convertToString(Cursor r3) {
        if (r3 != null) goto L6;
        return "";
    L6:
        return r3.toString();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.mDataValid == false) goto L8;
        Cursor r3 = this.mCursor;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.getCount();
    L8:
        return 0;
    }

    @Override // androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public Cursor getCursor() {
        return this.mCursor;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int r3, View r4, ViewGroup r5) {
        if (this.mDataValid == false) goto L9;
        this.mCursor.moveToPosition(r3);
        if (r4 != null) goto L7;
        r4 = newDropDownView(this.mContext, this.mCursor, r5);
    L7:
        bindView(r4, this.mContext, this.mCursor);
        return r4;
    L9:
        return null;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.mCursorFilter != null) goto L6;
        this.mCursorFilter = new CursorFilter(this);
    L6:
        return this.mCursorFilter;
    }

    public FilterQueryProvider getFilterQueryProvider() {
        return this.mFilterQueryProvider;
    }

    @Override // android.widget.Adapter
    public Object getItem(int r3) {
        if (this.mDataValid == false) goto L8;
        Cursor r4 = this.mCursor;
        if (r4 == null) goto L10;
        r4.moveToPosition(r3);
        return this.mCursor;
    L10:
        return null;
    L8:
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int r4) {
        if (this.mDataValid == false) goto L10;
        Cursor r3 = this.mCursor;
        if (r3 == null) goto L10;
        if (r3.moveToPosition(r4) == false) goto L10;
        return this.mCursor.getLong(this.mRowIDColumn);
    L10:
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int r3, View r4, ViewGroup r5) {
        if (this.mDataValid == false) goto L13;
        if (this.mCursor.moveToPosition(r3) == false) goto L11;
        if (r4 != null) goto L8;
        r4 = newView(this.mContext, this.mCursor, r5);
    L8:
        bindView(r4, this.mContext, this.mCursor);
        return r4;
    L11:
        throw new IllegalStateException("couldn't move cursor to position " + r3);
    L13:
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    @Deprecated
    protected void init(Context r3, Cursor r4, boolean r5) {
        if (r5 == false) goto L4;
        int r6 = 1;
    L5:
        init(r3, r4, r6);
        return;
    L4:
        r6 = 2;
        goto L5
    }

    public View newDropDownView(Context r3, Cursor r4, ViewGroup r5) {
        return newView(r3, r4, r5);
    }

    public abstract View newView(Context r3, Cursor r4, ViewGroup r5);

    protected void onContentChanged() {
        if (this.mAutoRequery == false) goto L10;
        Cursor r3 = this.mCursor;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.isClosed() == true) goto L12;
        this.mDataValid = this.mCursor.requery();
        return;
    L12:
        return;
    }

    public Cursor runQueryOnBackgroundThread(CharSequence r3) {
        FilterQueryProvider r4 = this.mFilterQueryProvider;
        if (r4 == null) goto L7;
        return r4.runQuery(r3);
    L7:
        return this.mCursor;
    }

    public void setFilterQueryProvider(FilterQueryProvider r3) {
        this.mFilterQueryProvider = r3;
    }

    public Cursor swapCursor(Cursor r3) {
        Cursor r4 = this.mCursor;
        if (r3 != r4) goto L6;
        return null;
    L6:
        if (r4 == null) goto L13;
        ChangeObserver r5 = this.mChangeObserver;
        if (r5 == null) goto L10;
        r4.unregisterContentObserver(r5);
    L10:
        DataSetObserver r6 = this.mDataSetObserver;
        if (r6 == null) goto L13;
        r4.unregisterDataSetObserver(r6);
    L13:
        this.mCursor = r3;
        if (r3 == null) goto L23;
        ChangeObserver r7 = this.mChangeObserver;
        if (r7 == null) goto L18;
        r3.registerContentObserver(r7);
    L18:
        DataSetObserver r8 = this.mDataSetObserver;
        if (r8 == null) goto L21;
        r3.registerDataSetObserver(r8);
    L21:
        this.mRowIDColumn = r3.getColumnIndexOrThrow("_id");
        this.mDataValid = true;
        notifyDataSetChanged();
        return r4;
    L23:
        this.mRowIDColumn = -1;
        this.mDataValid = false;
        notifyDataSetInvalidated();
        return r4;
    }

    void init(Context r4, Cursor r5, int r6) {
        boolean r3 = false;
        if ((r6 & 1) != 1) goto L5;
        r6 = r6 | 2;
        this.mAutoRequery = true;
    L6:
        if (r5 == null) goto L8;
        r3 = true;
    L8:
        this.mCursor = r5;
        this.mDataValid = r3;
        this.mContext = r4;
        if (r3 == false) goto L11;
        int r7 = r5.getColumnIndexOrThrow("_id");
    L12:
        this.mRowIDColumn = r7;
        if ((r6 & 2) != 2) goto L15;
        this.mChangeObserver = new ChangeObserver(this);
        this.mDataSetObserver = new MyDataSetObserver(this);
    L16:
        if (r3 == false) goto L24;
        ChangeObserver r8 = this.mChangeObserver;
        if (r8 == null) goto L20;
        r5.registerContentObserver(r8);
    L20:
        DataSetObserver r9 = this.mDataSetObserver;
        if (r9 == null) goto L25;
        r5.registerDataSetObserver(r9);
        return;
    L25:
        return;
    L24:
        return;
    L15:
        this.mChangeObserver = null;
        this.mDataSetObserver = null;
        goto L16
    L11:
        r7 = -1;
        goto L12
    L5:
        this.mAutoRequery = false;
        goto L6
    }

    public CursorAdapter(Context r3, Cursor r4, boolean r5) {
        if (r5 == false) goto L5;
        int r6 = 1;
    L6:
        init(r3, r4, r6);
        return;
    L5:
        r6 = 2;
        goto L6
    }

    public CursorAdapter(Context r3, Cursor r4, int r5) {
        init(r3, r4, r5);
    }
}
