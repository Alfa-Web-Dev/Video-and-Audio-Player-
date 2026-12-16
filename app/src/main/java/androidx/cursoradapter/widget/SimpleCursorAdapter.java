package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public class SimpleCursorAdapter extends ResourceCursorAdapter {
    private CursorToStringConverter mCursorToStringConverter;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected int[] mFrom;
    String[] mOriginalFrom;
    private int mStringConversionColumn;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected int[] mTo;
    private ViewBinder mViewBinder;

    public interface CursorToStringConverter {
        CharSequence convertToString(Cursor r3);
    }

    public interface ViewBinder {
        boolean setViewValue(View r3, Cursor r4, int r5);
    }

    @Deprecated
    public SimpleCursorAdapter(Context r3, int r4, Cursor r5, String[] r6, int[] r7) {
        super(r3, r4, r5);
        this.mStringConversionColumn = -1;
        this.mTo = r7;
        this.mOriginalFrom = r6;
        findColumns(r5, r6);
    }

    private void findColumns(Cursor r5, String[] r6) {
        if (r5 == null) goto L12;
        int r3 = r6.length;
        int[] r4 = this.mFrom;
        if (r4 != null) goto L6;
    L7:
        this.mFrom = new int[r3];
    L8:
        int r7 = 0;
    L9:
        if (r7 >= r3) goto L11;
        this.mFrom[r7] = r5.getColumnIndexOrThrow(r6[r7]);
        r7 = r7 + 1;
        goto L9
    L11:
        return;
    L6:
        if (r4.length == r3) goto L8;
    L12:
        this.mFrom = null;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public void bindView(View r9, Context r10, Cursor r11) {
        ViewBinder r12 = this.mViewBinder;
        int[] r3 = this.mTo;
        int r4 = r3.length;
        int[] r5 = this.mFrom;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L22;
        View r7 = r9.findViewById(r3[r6]);
        if (r7 == null) goto L21;
        if (r12 == null) goto L8;
        boolean r8 = r12.setViewValue(r7, r11, r5[r6]);
    L9:
        if (r8 == true) goto L21;
        String r13 = r11.getString(r5[r6]);
        if (r13 != null) goto L14;
        r13 = "";
    L14:
        if ((r7 instanceof TextView) == false) goto L17;
        setViewText((TextView) r7, r13);
        goto L21
    L17:
        if ((r7 instanceof ImageView) == false) goto L20;
        setViewImage((ImageView) r7, r13);
        goto L21
    L20:
        throw new IllegalStateException(r7.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
    L8:
        r8 = false;
    L21:
        r6 = r6 + 1;
        goto L3
    }

    public void changeCursorAndColumns(Cursor r3, String[] r4, int[] r5) {
        this.mOriginalFrom = r4;
        this.mTo = r5;
        findColumns(r3, r4);
        super.changeCursor(r3);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public CharSequence convertToString(Cursor r3) {
        CursorToStringConverter r4 = this.mCursorToStringConverter;
        if (r4 != null) goto L5;
        int r5 = this.mStringConversionColumn;
        if (r5 <= (-1)) goto L11;
        return r3.getString(r5);
    L11:
        return super.convertToString(r3);
    L5:
        return r4.convertToString(r3);
    }

    public CursorToStringConverter getCursorToStringConverter() {
        return this.mCursorToStringConverter;
    }

    public int getStringConversionColumn() {
        return this.mStringConversionColumn;
    }

    public ViewBinder getViewBinder() {
        return this.mViewBinder;
    }

    public void setCursorToStringConverter(CursorToStringConverter r3) {
        this.mCursorToStringConverter = r3;
    }

    public void setStringConversionColumn(int r3) {
        this.mStringConversionColumn = r3;
    }

    public void setViewBinder(ViewBinder r3) {
        this.mViewBinder = r3;
    }

    public void setViewImage(ImageView r3, String r4) {
        r3.setImageResource(Integer.parseInt(r4));     // Catch: NumberFormatException -> L4
        return;
    L4:
        r3.setImageURI(Uri.parse(r4));
    }

    public void setViewText(TextView r3, String r4) {
        r3.setText(r4);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public Cursor swapCursor(Cursor r3) {
        findColumns(r3, this.mOriginalFrom);
        return super.swapCursor(r3);
    }

    public SimpleCursorAdapter(Context r3, int r4, Cursor r5, String[] r6, int[] r7, int r8) {
        super(r3, r4, r5, r8);
        this.mStringConversionColumn = -1;
        this.mTo = r7;
        this.mOriginalFrom = r6;
        findColumns(r5, r6);
    }
}
