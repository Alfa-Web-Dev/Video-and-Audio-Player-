package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.ViewTreeOnBackPressedDispatcherOwner;
import androidx.annotation.CallSuper;
import androidx.annotation.ContentView;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.VectorEnabledTintResources;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NavUtils;
import androidx.core.app.TaskStackBuilder;
import androidx.core.os.LocaleListCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements AppCompatCallback, TaskStackBuilder.SupportParentable, ActionBarDrawerToggle.DelegateProvider {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private AppCompatDelegate mDelegate;
    private Resources mResources;

    public AppCompatActivity() {
        initDelegate();
    }

    private void initDelegate() {
        getSavedStateRegistry().registerSavedStateProvider(DELEGATE_TAG, new AnonymousClass1(this));
        addOnContextAvailableListener(new AnonymousClass2(this));
    }

    private void initViewTreeOwners() {
        ViewTreeLifecycleOwner.set(getWindow().getDecorView(), this);
        ViewTreeViewModelStoreOwner.set(getWindow().getDecorView(), this);
        ViewTreeSavedStateRegistryOwner.set(getWindow().getDecorView(), this);
        ViewTreeOnBackPressedDispatcherOwner.set(getWindow().getDecorView(), this);
    }

    private boolean performMenuItemShortcut(KeyEvent r3) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        return false;
    L5:
        if (r3.isCtrlPressed() == false) goto L7;
        return false;
    L7:
        if (KeyEvent.metaStateHasNoModifiers(r3.getMetaState()) == false) goto L9;
        return false;
    L9:
        if (r3.getRepeatCount() == 0) goto L11;
        return false;
    L11:
        if (KeyEvent.isModifierKey(r3.getKeyCode()) == true) goto L25;
        Window r4 = getWindow();
        if (r4 != null) goto L15;
        return false;
    L15:
        if (r4.getDecorView() != null) goto L17;
        return false;
    L17:
        if (r4.getDecorView().dispatchKeyShortcutEvent(r3) == false) goto L28;
        return true;
    L28:
        return false;
    L25:
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View r3, ViewGroup.LayoutParams r4) {
        initViewTreeOwners();
        getDelegate().addContentView(r3, r4);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context r3) {
        super.attachBaseContext(getDelegate().attachBaseContext2(r3));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar r3 = getSupportActionBar();
        if (getWindow().hasFeature(0) == false) goto L9;
        if (r3 != null) goto L6;
    L7:
        super.closeOptionsMenu();
        return;
    L6:
        if (r3.closeOptionsMenu() == false) goto L7;
        return;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent r4) {
        int r3 = r4.getKeyCode();
        ActionBar r5 = getSupportActionBar();
        if (r3 != 82) goto L10;
        if (r5 == null) goto L10;
        if (r5.onMenuKeyEvent(r4) == false) goto L10;
        return true;
    L10:
        return super.dispatchKeyEvent(r4);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(@IdRes int r3) {
        return (T) getDelegate().findViewById(r3);
    }

    @NonNull
    public AppCompatDelegate getDelegate() {
        if (this.mDelegate != null) goto L6;
        this.mDelegate = AppCompatDelegate.create(this, this);
    L6:
        return this.mDelegate;
    }

    @Override // androidx.appcompat.app.ActionBarDrawerToggle.DelegateProvider
    @Nullable
    public ActionBarDrawerToggle.Delegate getDrawerToggleDelegate() {
        return getDelegate().getDrawerToggleDelegate();
    }

    @Override // android.app.Activity
    @NonNull
    public MenuInflater getMenuInflater() {
        return getDelegate().getMenuInflater();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mResources == null) goto L5;
    L7:
        Resources r3 = this.mResources;
        if (r3 == null) goto L10;
        return r3;
    L10:
        return super.getResources();
    L5:
        if (VectorEnabledTintResources.shouldBeUsed() == false) goto L7;
        this.mResources = new VectorEnabledTintResources(this, super.getResources());
        goto L7
    }

    @Nullable
    public ActionBar getSupportActionBar() {
        return getDelegate().getSupportActionBar();
    }

    @Override // androidx.core.app.TaskStackBuilder.SupportParentable
    @Nullable
    public Intent getSupportParentActivityIntent() {
        return NavUtils.getParentActivityIntent(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().invalidateOptionsMenu();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration r3) {
        super.onConfigurationChanged(r3);
        getDelegate().onConfigurationChanged(r3);
        if (this.mResources == null) goto L6;
        Configuration r4 = super.getResources().getConfiguration();
        DisplayMetrics r5 = super.getResources().getDisplayMetrics();
        this.mResources.updateConfiguration(r4, r5);
        return;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(@NonNull TaskStackBuilder r3) {
        r3.addParentStack(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        getDelegate().onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r3, KeyEvent r4) {
        if (performMenuItemShortcut(r4) == false) goto L7;
        return true;
    L7:
        return super.onKeyDown(r3, r4);
    }

    protected void onLocalesChanged(@NonNull LocaleListCompat r3) {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int r3, @NonNull MenuItem r4) {
        if (super.onMenuItemSelected(r3, r4) == false) goto L6;
        return true;
    L6:
        ActionBar r5 = getSupportActionBar();
        if (r4.getItemId() != 16908332) goto L13;
        if (r5 != null) goto L10;
        return false;
    L10:
        if ((r5.getDisplayOptions() & 4) != 0) goto L12;
        return false;
    L12:
        return onSupportNavigateUp();
    L13:
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int r3, Menu r4) {
        return super.onMenuOpened(r3, r4);
    }

    protected void onNightModeChanged(int r3) {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int r3, @NonNull Menu r4) {
        super.onPanelClosed(r3, r4);
    }

    @Override // android.app.Activity
    protected void onPostCreate(@Nullable Bundle r3) {
        super.onPostCreate(r3);
        getDelegate().onPostCreate(r3);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        getDelegate().onPostResume();
    }

    public void onPrepareSupportNavigateUpTaskStack(@NonNull TaskStackBuilder r3) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        getDelegate().onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        getDelegate().onStop();
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    @CallSuper
    public void onSupportActionModeFinished(@NonNull ActionMode r3) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    @CallSuper
    public void onSupportActionModeStarted(@NonNull ActionMode r3) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent r3 = getSupportParentActivityIntent();
        if (r3 != null) goto L5;
        return false;
    L5:
        if (supportShouldUpRecreateTask(r3) == false) goto L10;
        TaskStackBuilder r4 = TaskStackBuilder.create(this);
        onCreateSupportNavigateUpTaskStack(r4);
        onPrepareSupportNavigateUpTaskStack(r4);
        r4.startActivities();
        ActivityCompat.finishAffinity(this);     // Catch: IllegalStateException -> L9
        return true;
    L9:
        finish();
        return true;
    L10:
        supportNavigateUpTo(r3);
        return true;
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence r3, int r4) {
        super.onTitleChanged(r3, r4);
        getDelegate().setTitle(r3);
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    @Nullable
    public ActionMode onWindowStartingSupportActionMode(@NonNull ActionMode.Callback r3) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar r3 = getSupportActionBar();
        if (getWindow().hasFeature(0) == false) goto L9;
        if (r3 != null) goto L6;
    L7:
        super.openOptionsMenu();
        return;
    L6:
        if (r3.openOptionsMenu() == false) goto L7;
        return;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(@LayoutRes int r3) {
        initViewTreeOwners();
        getDelegate().setContentView(r3);
    }

    public void setSupportActionBar(@Nullable Toolbar r3) {
        getDelegate().setSupportActionBar(r3);
    }

    @Deprecated
    public void setSupportProgress(int r3) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean r3) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean r3) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean r3) {
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(@StyleRes int r3) {
        super.setTheme(r3);
        getDelegate().setTheme(r3);
    }

    @Nullable
    public ActionMode startSupportActionMode(@NonNull ActionMode.Callback r3) {
        return getDelegate().startSupportActionMode(r3);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        getDelegate().invalidateOptionsMenu();
    }

    public void supportNavigateUpTo(@NonNull Intent r3) {
        NavUtils.navigateUpTo(this, r3);
    }

    public boolean supportRequestWindowFeature(int r3) {
        return getDelegate().requestWindowFeature(r3);
    }

    public boolean supportShouldUpRecreateTask(@NonNull Intent r3) {
        return NavUtils.shouldUpRecreateTask(this, r3);
    }

    @ContentView
    public AppCompatActivity(@LayoutRes int r3) {
        super(r3);
        initDelegate();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View r3) {
        initViewTreeOwners();
        getDelegate().setContentView(r3);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View r3, ViewGroup.LayoutParams r4) {
        initViewTreeOwners();
        getDelegate().setContentView(r3, r4);
    }
}
