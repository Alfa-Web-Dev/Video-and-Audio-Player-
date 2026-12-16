package androidx.core.app;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class TaskStackBuilder implements Iterable<Intent> {
    private static final String TAG = "TaskStackBuilder";
    private final ArrayList<Intent> mIntents;
    private final Context mSourceContext;

    public interface SupportParentable {
        @Nullable
        Intent getSupportParentActivityIntent();
    }

    private TaskStackBuilder(Context r3) {
        this.mIntents = new ArrayList();
        this.mSourceContext = r3;
    }

    @NonNull
    public static TaskStackBuilder create(@NonNull Context r3) {
        return new TaskStackBuilder(r3);
    }

    @Deprecated
    public static TaskStackBuilder from(Context r3) {
        return create(r3);
    }

    @NonNull
    public TaskStackBuilder addNextIntent(@NonNull Intent r3) {
        this.mIntents.add(r3);
        return this;
    }

    @NonNull
    public TaskStackBuilder addNextIntentWithParentStack(@NonNull Intent r3) {
        ComponentName r4 = r3.getComponent();
        if (r4 != null) goto L5;
        r4 = r3.resolveActivity(this.mSourceContext.getPackageManager());
    L5:
        if (r4 == null) goto L7;
        addParentStack(r4);
    L7:
        addNextIntent(r3);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public TaskStackBuilder addParentStack(@NonNull Activity r3) {
        if ((r3 instanceof SupportParentable) == false) goto L5;
        Intent r4 = ((SupportParentable) r3).getSupportParentActivityIntent();
    L6:
        if (r4 != null) goto L8;
        r4 = NavUtils.getParentActivityIntent(r3);
    L8:
        if (r4 == null) goto L13;
        ComponentName r5 = r4.getComponent();
        if (r5 != null) goto L12;
        r5 = r4.resolveActivity(this.mSourceContext.getPackageManager());
    L12:
        addParentStack(r5);
        addNextIntent(r4);
    L13:
        return this;
    L5:
        r4 = null;
        goto L6
    }

    @Nullable
    public Intent editIntentAt(int r3) {
        return this.mIntents.get(r3);
    }

    @Deprecated
    public Intent getIntent(int r3) {
        return editIntentAt(r3);
    }

    public int getIntentCount() {
        return this.mIntents.size();
    }

    @NonNull
    public Intent[] getIntents() {
        int r3 = this.mIntents.size();
        Intent[] r4 = new Intent[r3];
        if (r3 == 0) goto L8;
        r4[0] = new Intent(this.mIntents.get(0)).addFlags(268484608);
        int r5 = 1;
    L6:
        if (r5 >= r3) goto L8;
        r4[r5] = new Intent(this.mIntents.get(r5));
        r5 = r5 + 1;
    L8:
        return r4;
    }

    @Nullable
    public PendingIntent getPendingIntent(int r3, int r4) {
        return getPendingIntent(r3, r4, null);
    }

    @Override // java.lang.Iterable
    @NonNull
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.mIntents.iterator();
    }

    public void startActivities() {
        startActivities(null);
    }

    @Nullable
    public PendingIntent getPendingIntent(int r5, int r6, @Nullable Bundle r7) {
        if (this.mIntents.isEmpty() == true) goto L7;
        Intent[] r3 = (Intent[]) this.mIntents.toArray(new Intent[0]);
        r3[0] = new Intent(r3[0]).addFlags(268484608);
        return PendingIntent.getActivities(this.mSourceContext, r5, r3, r6, r7);
    L7:
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
    }

    public void startActivities(@Nullable Bundle r5) {
        if (this.mIntents.isEmpty() == true) goto L9;
        Intent[] r3 = (Intent[]) this.mIntents.toArray(new Intent[0]);
        r3[0] = new Intent(r3[0]).addFlags(268484608);
        if (ContextCompat.startActivities(this.mSourceContext, r3, r5) == true) goto L10;
        Intent r6 = new Intent(r3[r3.length - 1]);
        r6.addFlags(268435456);
        this.mSourceContext.startActivity(r6);
        return;
    L10:
        return;
    L9:
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    @NonNull
    public TaskStackBuilder addParentStack(@NonNull Class<?> r3) {
        return addParentStack(new ComponentName(this.mSourceContext, r3));
    }

    @NonNull
    public TaskStackBuilder addParentStack(@NonNull ComponentName r3) {
        int r4 = this.mIntents.size();
        Intent r5 = NavUtils.getParentActivityIntent(this.mSourceContext, r3);     // Catch: PackageManager.NameNotFoundException -> L7
    L4:
        if (r5 == null) goto L9;
        this.mIntents.add(r4, r5);     // Catch: PackageManager.NameNotFoundException -> L7
        r5 = NavUtils.getParentActivityIntent(this.mSourceContext, r5.getComponent());     // Catch: PackageManager.NameNotFoundException -> L7
        goto L4
    L9:
        return this;
    L7:
        e = move-exception;
        Log.e(TAG, "Bad ComponentName while traversing activity parent metadata");
        throw new IllegalArgumentException(e);
    }
}
