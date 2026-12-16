package androidx.cursoradapter.widget;

import android.database.Cursor;
import android.widget.Filter;

/* JADX INFO: loaded from: classes.dex */
class CursorFilter extends Filter {
    CursorFilterClient mClient;

    interface CursorFilterClient {
        void changeCursor(Cursor r3);

        CharSequence convertToString(Cursor r3);

        Cursor getCursor();

        Cursor runQueryOnBackgroundThread(CharSequence r3);
    }

    CursorFilter(CursorFilterClient r3) {
        this.mClient = r3;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object r3) {
        return this.mClient.convertToString((Cursor) r3);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence r3) {
        Cursor r4 = this.mClient.runQueryOnBackgroundThread(r3);
        Filter.FilterResults r5 = new Filter.FilterResults();
        if (r4 == null) goto L6;
        r5.count = r4.getCount();
        r5.values = r4;
        return r5;
    L6:
        r5.count = 0;
        r5.values = null;
        return r5;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence r3, Filter.FilterResults r4) {
        Cursor r5 = this.mClient.getCursor();
        Object r6 = r4.values;
        if (r6 == null) goto L7;
        if (r6 == r5) goto L8;
        this.mClient.changeCursor((Cursor) r6);
        return;
    L8:
        return;
    }
}
