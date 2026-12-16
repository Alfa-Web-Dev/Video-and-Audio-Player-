package androidx.loader.content;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public class Loader<D> {
    private boolean mAbandoned;
    private boolean mContentChanged;
    private Context mContext;
    private int mId;
    private OnLoadCompleteListener<D> mListener;
    private OnLoadCanceledListener<D> mOnLoadCanceledListener;
    private boolean mProcessingChange;
    private boolean mReset;
    private boolean mStarted;

    public final class ForceLoadContentObserver extends ContentObserver {
        final /* synthetic */ Loader this$0;

        public ForceLoadContentObserver(Loader r3) {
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

    public interface OnLoadCanceledListener<D> {
        void onLoadCanceled(@NonNull Loader<D> r3);
    }

    public interface OnLoadCompleteListener<D> {
        void onLoadComplete(@NonNull Loader<D> r3, @Nullable D r4);
    }

    public Loader(@NonNull Context r3) {
        this.mStarted = false;
        this.mAbandoned = false;
        this.mReset = true;
        this.mContentChanged = false;
        this.mProcessingChange = false;
        this.mContext = r3.getApplicationContext();
    }

    @MainThread
    public void abandon() {
        this.mAbandoned = true;
        onAbandon();
    }

    @MainThread
    public boolean cancelLoad() {
        return onCancelLoad();
    }

    public void commitContentChanged() {
        this.mProcessingChange = false;
    }

    @NonNull
    public String dataToString(@Nullable D r3) {
        StringBuilder r4 = new StringBuilder(64);
        if (r3 != null) goto L5;
        r4.append("null");
    L7:
        return r4.toString();
    L5:
        Class<?> r5 = r3.getClass();
        r4.append(r5.getSimpleName());
        r4.append("{");
        r4.append(Integer.toHexString(System.identityHashCode(r5)));
        r4.append("}");
        goto L7
    }

    @MainThread
    public void deliverCancellation() {
        OnLoadCanceledListener<D> r3 = this.mOnLoadCanceledListener;
        if (r3 == null) goto L6;
        r3.onLoadCanceled(this);
        return;
    }

    @MainThread
    public void deliverResult(@Nullable D r3) {
        OnLoadCompleteListener<D> r4 = this.mListener;
        if (r4 == null) goto L6;
        r4.onLoadComplete(this, r3);
        return;
    }

    @Deprecated
    public void dump(String r3, FileDescriptor r4, PrintWriter r5, String[] r6) {
        r5.print(r3);
        r5.print("mId=");
        r5.print(this.mId);
        r5.print(" mListener=");
        r5.println(this.mListener);
        if (this.mStarted == false) goto L5;
    L8:
        r5.print(r3);
        r5.print("mStarted=");
        r5.print(this.mStarted);
        r5.print(" mContentChanged=");
        r5.print(this.mContentChanged);
        r5.print(" mProcessingChange=");
        r5.println(this.mProcessingChange);
    L10:
        if (this.mAbandoned == false) goto L12;
    L15:
        r5.print(r3);
        r5.print("mAbandoned=");
        r5.print(this.mAbandoned);
        r5.print(" mReset=");
        r5.println(this.mReset);
        return;
    L12:
        if (this.mReset == true) goto L15;
        return;
    L5:
        if (this.mContentChanged == true) goto L8;
        if (this.mProcessingChange == false) goto L10;
        goto L8
    }

    @MainThread
    public void forceLoad() {
        onForceLoad();
    }

    @NonNull
    public Context getContext() {
        return this.mContext;
    }

    public int getId() {
        return this.mId;
    }

    public boolean isAbandoned() {
        return this.mAbandoned;
    }

    public boolean isReset() {
        return this.mReset;
    }

    public boolean isStarted() {
        return this.mStarted;
    }

    @MainThread
    protected void onAbandon() {
    }

    @MainThread
    protected boolean onCancelLoad() {
        return false;
    }

    @MainThread
    public void onContentChanged() {
        if (this.mStarted == false) goto L6;
        forceLoad();
        return;
    L6:
        this.mContentChanged = true;
    }

    @MainThread
    protected void onForceLoad() {
    }

    @MainThread
    protected void onReset() {
    }

    @MainThread
    protected void onStartLoading() {
    }

    @MainThread
    protected void onStopLoading() {
    }

    @MainThread
    public void registerListener(int r3, @NonNull OnLoadCompleteListener<D> r4) {
        if (this.mListener != null) goto L7;
        this.mListener = r4;
        this.mId = r3;
        return;
    L7:
        throw new IllegalStateException("There is already a listener registered");
    }

    @MainThread
    public void registerOnLoadCanceledListener(@NonNull OnLoadCanceledListener<D> r3) {
        if (this.mOnLoadCanceledListener != null) goto L7;
        this.mOnLoadCanceledListener = r3;
        return;
    L7:
        throw new IllegalStateException("There is already a listener registered");
    }

    @MainThread
    public void reset() {
        onReset();
        this.mReset = true;
        this.mStarted = false;
        this.mAbandoned = false;
        this.mContentChanged = false;
        this.mProcessingChange = false;
    }

    public void rollbackContentChanged() {
        if (this.mProcessingChange == false) goto L6;
        onContentChanged();
        return;
    }

    @MainThread
    public final void startLoading() {
        this.mStarted = true;
        this.mReset = false;
        this.mAbandoned = false;
        onStartLoading();
    }

    @MainThread
    public void stopLoading() {
        this.mStarted = false;
        onStopLoading();
    }

    public boolean takeContentChanged() {
        boolean r3 = this.mContentChanged;
        this.mContentChanged = false;
        this.mProcessingChange |= r3;
        return r3;
    }

    @NonNull
    public String toString() {
        StringBuilder r3 = new StringBuilder(64);
        Class<?> r4 = getClass();
        r3.append(r4.getSimpleName());
        r3.append("{");
        r3.append(Integer.toHexString(System.identityHashCode(r4)));
        r3.append(" id=");
        r3.append(this.mId);
        r3.append("}");
        return r3.toString();
    }

    @MainThread
    public void unregisterListener(@NonNull OnLoadCompleteListener<D> r3) {
        OnLoadCompleteListener<D> r4 = this.mListener;
        if (r4 == null) goto L10;
        if (r4 != r3) goto L8;
        this.mListener = null;
        return;
    L8:
        throw new IllegalArgumentException("Attempting to unregister the wrong listener");
    L10:
        throw new IllegalStateException("No listener register");
    }

    @MainThread
    public void unregisterOnLoadCanceledListener(@NonNull OnLoadCanceledListener<D> r3) {
        OnLoadCanceledListener<D> r4 = this.mOnLoadCanceledListener;
        if (r4 == null) goto L10;
        if (r4 != r3) goto L8;
        this.mOnLoadCanceledListener = null;
        return;
    L8:
        throw new IllegalArgumentException("Attempting to unregister the wrong listener");
    L10:
        throw new IllegalStateException("No listener register");
    }
}
