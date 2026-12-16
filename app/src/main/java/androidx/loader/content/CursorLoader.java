package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContentResolverCompat;
import androidx.core.os.CancellationSignal;
import androidx.core.os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class CursorLoader extends AsyncTaskLoader<Cursor> {
    private CancellationSignal mCancellationSignal;
    private Cursor mCursor;
    private final Loader<Cursor>.ForceLoadContentObserver mObserver;
    private String[] mProjection;
    private String mSelection;
    private String[] mSelectionArgs;
    private String mSortOrder;
    private Uri mUri;

    public CursorLoader(@NonNull Context r3) {
        super(r3);
        this.mObserver = new Loader.ForceLoadContentObserver(this);
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    public void cancelLoadInBackground() {
        super.cancelLoadInBackground();
        monitor-enter(this);
        CancellationSignal r3 = this.mCancellationSignal;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.cancel();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.loader.content.Loader
    public /* bridge */ /* synthetic */ void deliverResult(Object r3) {
        deliverResult((Cursor) r3);
    }

    @Override // androidx.loader.content.AsyncTaskLoader, androidx.loader.content.Loader
    @Deprecated
    public void dump(String r3, FileDescriptor r4, PrintWriter r5, String[] r6) {
        super.dump(r3, r4, r5, r6);
        r5.print(r3);
        r5.print("mUri=");
        r5.println(this.mUri);
        r5.print(r3);
        r5.print("mProjection=");
        r5.println(Arrays.toString(this.mProjection));
        r5.print(r3);
        r5.print("mSelection=");
        r5.println(this.mSelection);
        r5.print(r3);
        r5.print("mSelectionArgs=");
        r5.println(Arrays.toString(this.mSelectionArgs));
        r5.print(r3);
        r5.print("mSortOrder=");
        r5.println(this.mSortOrder);
        r5.print(r3);
        r5.print("mCursor=");
        r5.println(this.mCursor);
    }

    @Nullable
    public String[] getProjection() {
        return this.mProjection;
    }

    @Nullable
    public String getSelection() {
        return this.mSelection;
    }

    @Nullable
    public String[] getSelectionArgs() {
        return this.mSelectionArgs;
    }

    @Nullable
    public String getSortOrder() {
        return this.mSortOrder;
    }

    @NonNull
    public Uri getUri() {
        return this.mUri;
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    public /* bridge */ /* synthetic */ Cursor loadInBackground() {
        return loadInBackground();
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    public /* bridge */ /* synthetic */ void onCanceled(Cursor r3) {
        onCanceled2(r3);
    }

    @Override // androidx.loader.content.Loader
    protected void onReset() {
        super.onReset();
        onStopLoading();
        Cursor r3 = this.mCursor;
        if (r3 != null) goto L5;
    L7:
        this.mCursor = null;
        return;
    L5:
        if (r3.isClosed() == true) goto L7;
        this.mCursor.close();
        goto L7
    }

    @Override // androidx.loader.content.Loader
    protected void onStartLoading() {
        Cursor r3 = this.mCursor;
        if (r3 == null) goto L6;
        deliverResult(r3);
    L6:
        if (takeContentChanged() == false) goto L8;
    L11:
        forceLoad();
        return;
    L8:
        if (this.mCursor == null) goto L11;
    }

    @Override // androidx.loader.content.Loader
    protected void onStopLoading() {
        cancelLoad();
    }

    public void setProjection(@Nullable String[] r3) {
        this.mProjection = r3;
    }

    public void setSelection(@Nullable String r3) {
        this.mSelection = r3;
    }

    public void setSelectionArgs(@Nullable String[] r3) {
        this.mSelectionArgs = r3;
    }

    public void setSortOrder(@Nullable String r3) {
        this.mSortOrder = r3;
    }

    public void setUri(@NonNull Uri r3) {
        this.mUri = r3;
    }

    public void deliverResult(Cursor r3) {
        if (isReset() == false) goto L7;
        if (r3 == null) goto L16;
        r3.close();
        return;
    L16:
        return;
    L7:
        Cursor r4 = this.mCursor;
        this.mCursor = r3;
        if (isStarted() == false) goto L10;
        super.deliverResult(r3);
    L10:
        if (r4 == null) goto L17;
        if (r4 != r3) goto L13;
        return;
    L13:
        if (r4.isClosed() == true) goto L19;
        r4.close();
        return;
    L19:
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.loader.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        monitor-enter(this);
    L31:
        th = move-exception;
        throw th;
    L4:
        if (isLoadInBackgroundCanceled() == true) goto L34;
        this.mCancellationSignal = new CancellationSignal();     // Catch: Throwable -> L31
        monitor-exit(this);     // Catch: Throwable -> L31
        Cursor r3 = ContentResolverCompat.query(getContext().getContentResolver(), this.mUri, this.mProjection, this.mSelection, this.mSelectionArgs, this.mSortOrder, this.mCancellationSignal);     // Catch: Throwable -> L12
        if (r3 != null) goto L37;
    L17:
        monitor-enter(this);
        this.mCancellationSignal = null;     // Catch: Throwable -> L21
        monitor-exit(this);     // Catch: Throwable -> L21
        return r3;
    L21:
        th = move-exception;
        throw th;
    L37:
        r3.getCount();     // Catch: Throwable -> L12 RuntimeException -> L14
        r3.registerContentObserver(this.mObserver);     // Catch: Throwable -> L12 RuntimeException -> L14
    L14:
        e = move-exception;
        r3.close();     // Catch: Throwable -> L12
        throw e;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        monitor-enter(this);
        this.mCancellationSignal = null;     // Catch: Throwable -> L28
        throw th;
    L28:
        th = move-exception;
        throw th;
    L34:
        throw new OperationCanceledException();     // Catch: Throwable -> L31
    }

    /* JADX INFO: renamed from: onCanceled, reason: avoid collision after fix types in other method */
    public void onCanceled2(Cursor r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isClosed() == true) goto L8;
        r3.close();
        return;
    }

    public CursorLoader(@NonNull Context r3, @NonNull Uri r4, @Nullable String[] r5, @Nullable String r6, @Nullable String[] r7, @Nullable String r8) {
        super(r3);
        this.mObserver = new Loader.ForceLoadContentObserver(this);
        this.mUri = r4;
        this.mProjection = r5;
        this.mSelection = r6;
        this.mSelectionArgs = r7;
        this.mSortOrder = r8;
    }
}
