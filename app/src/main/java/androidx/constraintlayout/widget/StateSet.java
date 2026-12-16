package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class StateSet {
    private static final boolean DEBUG = false;
    public static final String TAG = "ConstraintLayoutStates";
    private ConstraintsChangedListener mConstraintsChangedListener;
    int mCurrentConstraintNumber;
    int mCurrentStateId;
    int mDefaultState;
    private SparseArray<State> mStateList;

    static class State {
        int mConstraintID;
        int mId;
        boolean mIsLayout;
        ArrayList<Variant> mVariants;

        State(Context r6, XmlPullParser r7) {
            this.mVariants = new ArrayList();
            this.mConstraintID = -1;
            int r3 = 0;
            this.mIsLayout = false;
            TypedArray r8 = r6.obtainStyledAttributes(Xml.asAttributeSet(r7), R.styleable.State);
            int r4 = r8.getIndexCount();
        L3:
            if (r3 >= r4) goto L13;
            int r5 = r8.getIndex(r3);
            if (r5 != R.styleable.State_android_id) goto L8;
            this.mId = r8.getResourceId(r5, this.mId);
        L12:
            r3 = r3 + 1;
            goto L3
        L8:
            if (r5 != R.styleable.State_constraints) goto L12;
            this.mConstraintID = r8.getResourceId(r5, this.mConstraintID);
            String r9 = r6.getResources().getResourceTypeName(this.mConstraintID);
            r6.getResources().getResourceName(this.mConstraintID);
            if ("layout".equals(r9) == false) goto L12;
            this.mIsLayout = true;
            goto L12
        L13:
            r8.recycle();
        }

        void add(Variant r3) {
            this.mVariants.add(r3);
        }

        public int findMatch(float r3, float r4) {
            int r5 = 0;
        L4:
            if (r5 >= this.mVariants.size()) goto L9;
            if (this.mVariants.get(r5).match(r3, r4) == true) goto L7;
            r5 = r5 + 1;
            goto L4
        L7:
            return r5;
        L9:
            return -1;
        }
    }

    static class Variant {
        int mConstraintID;
        int mId;
        boolean mIsLayout;
        float mMaxHeight;
        float mMaxWidth;
        float mMinHeight;
        float mMinWidth;

        Variant(Context r6, XmlPullParser r7) {
            this.mMinWidth = Float.NaN;
            this.mMinHeight = Float.NaN;
            this.mMaxWidth = Float.NaN;
            this.mMaxHeight = Float.NaN;
            this.mConstraintID = -1;
            int r3 = 0;
            this.mIsLayout = false;
            TypedArray r8 = r6.obtainStyledAttributes(Xml.asAttributeSet(r7), R.styleable.Variant);
            int r4 = r8.getIndexCount();
        L3:
            if (r3 >= r4) goto L23;
            int r5 = r8.getIndex(r3);
            if (r5 != R.styleable.Variant_constraints) goto L10;
            this.mConstraintID = r8.getResourceId(r5, this.mConstraintID);
            String r9 = r6.getResources().getResourceTypeName(this.mConstraintID);
            r6.getResources().getResourceName(this.mConstraintID);
            if ("layout".equals(r9) == false) goto L22;
            this.mIsLayout = true;
        L22:
            r3 = r3 + 1;
            goto L3
        L10:
            if (r5 != R.styleable.Variant_region_heightLessThan) goto L13;
            this.mMaxHeight = r8.getDimension(r5, this.mMaxHeight);
            goto L22
        L13:
            if (r5 != R.styleable.Variant_region_heightMoreThan) goto L16;
            this.mMinHeight = r8.getDimension(r5, this.mMinHeight);
            goto L22
        L16:
            if (r5 != R.styleable.Variant_region_widthLessThan) goto L19;
            this.mMaxWidth = r8.getDimension(r5, this.mMaxWidth);
            goto L22
        L19:
            if (r5 != R.styleable.Variant_region_widthMoreThan) goto L21;
            this.mMinWidth = r8.getDimension(r5, this.mMinWidth);
            goto L22
        L21:
            Log.v("ConstraintLayoutStates", "Unknown tag");
            goto L22
        L23:
            r8.recycle();
        }

        boolean match(float r3, float r4) {
            if (Float.isNaN(this.mMinWidth) == true) goto L8;
            if (r3 >= this.mMinWidth) goto L8;
            return false;
        L8:
            if (Float.isNaN(this.mMinHeight) == true) goto L13;
            if (r4 >= this.mMinHeight) goto L13;
            return false;
        L13:
            if (Float.isNaN(this.mMaxWidth) == true) goto L18;
            if (r3 <= this.mMaxWidth) goto L18;
            return false;
        L18:
            if (Float.isNaN(this.mMaxHeight) == false) goto L20;
            return true;
        L20:
            if (r4 <= this.mMaxHeight) goto L24;
            return false;
        L24:
            return true;
        }
    }

    public StateSet(Context r3, XmlPullParser r4) {
        this.mDefaultState = -1;
        this.mCurrentStateId = -1;
        this.mCurrentConstraintNumber = -1;
        this.mStateList = new SparseArray();
        this.mConstraintsChangedListener = null;
        load(r3, r4);
    }

    private void load(Context r8, XmlPullParser r9) {
        TypedArray r3 = r8.obtainStyledAttributes(Xml.asAttributeSet(r9), R.styleable.StateSet);
        int r4 = r3.getIndexCount();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        int r6 = r3.getIndex(r5);
        if (r6 != R.styleable.StateSet_defaultState) goto L7;
        this.mDefaultState = r3.getResourceId(r6, this.mDefaultState);
    L7:
        r5 = r5 + 1;
        goto L3
    L8:
        r3.recycle();
        int r7 = r9.getEventType();     // Catch: IOException -> L21 XmlPullParserException -> L23
        State r10 = null;
    L12:
        if (r7 == 1) goto L62;
        if (r7 != 2) goto L16;
        String r11 = r9.getName();     // Catch: IOException -> L21 XmlPullParserException -> L23
        switch(r11.hashCode()) {
            case 80204913: goto L36;
            case 1301459538: goto L34;
            case 1382829617: goto L33;
            case 1901439077: goto L29;
            default: goto L38;
        };     // Catch: IOException -> L21 XmlPullParserException -> L23
    L33:
        r11.equals("StateSet");     // Catch: IOException -> L21 XmlPullParserException -> L23
        goto L38
    L34:
        r11.equals("LayoutDescription");     // Catch: IOException -> L21 XmlPullParserException -> L23
    L38:
        r7 = r9.next();     // Catch: IOException -> L21 XmlPullParserException -> L23
        goto L12
    L29:
        if (r11.equals("Variant") == false) goto L38;
        Variant r12 = new Variant(r8, r9);     // Catch: IOException -> L21 XmlPullParserException -> L23
        if (r10 == null) goto L38;
        r10.add(r12);     // Catch: IOException -> L21 XmlPullParserException -> L23
        goto L38
    L36:
        if (r11.equals("State") == false) goto L38;
        r10 = new State(r8, r9);     // Catch: IOException -> L21 XmlPullParserException -> L23
        this.mStateList.put(r10.mId, r10);     // Catch: IOException -> L21 XmlPullParserException -> L23
        goto L38
    L16:
        if (r7 != 3) goto L38;
        if ("StateSet".equals(r9.getName()) == false) goto L38;
        return;
    L62:
        return;
    L21:
        e = move-exception;
        Log.e("ConstraintLayoutStates", "Error parsing XML resource", e);
        return;
    L23:
        e = move-exception;
        Log.e("ConstraintLayoutStates", "Error parsing XML resource", e);
    }

    public int convertToConstraintSet(int r5, int r6, float r7, float r8) {
        State r3 = this.mStateList.get(r6);
        if (r3 != null) goto L6;
        return r6;
    L6:
        if (r7 == (-1.0f)) goto L25;
        if (r8 == (-1.0f)) goto L25;
        Iterator<Variant> r9 = r3.mVariants.iterator();
        Variant r4 = null;
    L12:
        if (r9.hasNext() == false) goto L19;
        Variant r10 = r9.next();
        if (r10.match(r7, r8) == false) goto L12;
        if (r5 == r10.mConstraintID) goto L32;
        r4 = r10;
    L32:
        return r5;
    L19:
        if (r4 == null) goto L23;
        return r4.mConstraintID;
    L23:
        return r3.mConstraintID;
    L25:
        if (r3.mConstraintID == r5) goto L32;
        Iterator<Variant> r11 = r3.mVariants.iterator();
    L29:
        if (r11.hasNext() == false) goto L34;
        if (r5 != r11.next().mConstraintID) goto L29;
    L34:
        return r3.mConstraintID;
    }

    public boolean needsToChange(int r5, float r6, float r7) {
        int r3 = this.mCurrentStateId;
        if (r3 == r5) goto L6;
        return true;
    L6:
        if (r5 != (-1)) goto L9;
        State r8 = this.mStateList.valueAt(0);
    L8:
        State r9 = r8;
        int r4 = this.mCurrentConstraintNumber;
        if (r4 == (-1)) goto L16;
        if (r9.mVariants.get(r4).match(r6, r7) == false) goto L16;
        return false;
    L16:
        if (this.mCurrentConstraintNumber != r9.findMatch(r6, r7)) goto L18;
        return false;
    L18:
        return true;
    L9:
        r8 = this.mStateList.get(r3);
        goto L8
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener r3) {
        this.mConstraintsChangedListener = r3;
    }

    public int stateGetConstraintID(int r3, int r4, int r5) {
        return updateConstraints(-1, r3, r4, r5);
    }

    public int updateConstraints(int r3, int r4, float r5, float r6) {
        if (r3 != r4) goto L22;
        if (r4 != (-1)) goto L6;
        State r7 = this.mStateList.valueAt(0);
    L7:
        if (r7 != null) goto L10;
        return -1;
    L10:
        if (this.mCurrentConstraintNumber != (-1)) goto L12;
    L14:
        int r8 = r7.findMatch(r5, r6);
        if (r3 != r8) goto L17;
    L16:
        return r3;
    L17:
        if (r8 != (-1)) goto L21;
        return r7.mConstraintID;
    L21:
        return r7.mVariants.get(r8).mConstraintID;
    L12:
        if (r7.mVariants.get(r3).match(r5, r6) == false) goto L14;
    L6:
        r7 = this.mStateList.get(this.mCurrentStateId);
        goto L7
    L22:
        State r9 = this.mStateList.get(r4);
        if (r9 != null) goto L25;
        return -1;
    L25:
        int r10 = r9.findMatch(r5, r6);
        if (r10 != (-1)) goto L30;
        return r9.mConstraintID;
    L30:
        return r9.mVariants.get(r10).mConstraintID;
    }
}
