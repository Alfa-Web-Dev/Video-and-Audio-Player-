package com.rocks.music.selected;

import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.facebook.internal.AnalyticsEvents;
import com.rocks.music.fragment.TrackFragment;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.AllowFolderFragment;
import com.rocks.themelibrary.ThemeUtils;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.File;
import java.util.List;
import query.HeaderType;
import query.QueryType;

/* JADX INFO: loaded from: classes6.dex */
@AndroidEntryPoint
public class SelectedVideoActivity extends Hilt_SelectedVideoActivity implements SelectVideoFragment.OnFragmentInteractionListener, AllowFolderFragment.OnAllowPermissionFragmentInteractionListener, ActivityCompat.OnRequestPermissionsResultCallback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f67864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f67865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f67866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f67867h;

    public SelectedVideoActivity() {
        this.f67864e = false;
        this.f67865f = false;
        this.f67866g = 0;
    }

    private void N5() {
        if (ThemeUtils.w(getApplicationContext()) == false) goto L6;
        TrackFragment r3 = TrackFragment.V2(QueryType.f99861a, 0, null, HeaderType.f99827c, false);
        r3.f63449b = true;
        FragmentTransaction r4 = getSupportFragmentManager().beginTransaction();
        r4.replace(R.id.container, r3, "Music");
        r4.commitAllowingStateLoss();
        setResult(-1);
        return;
    L6:
        FragmentTransaction r5 = getSupportFragmentManager().beginTransaction();
        AllowFolderFragment r6 = AllowFolderFragment.h1(getResources().getString(com.rocks.themelibrary.R.string.allow_audio_text), ThemeUtils.Z(), false);
        r5.replace(R.id.container, r6, "allowedPermission");
        r5.commitAllowingStateLoss();
        setResult(-1);
    }

    private void O5() {
        if (ThemeUtils.M(getApplicationContext()) == false) goto L6;
        FragmentTransaction r3 = getSupportFragmentManager().beginTransaction();
        SelectPhotoFragment r4 = SelectPhotoFragment.H1(getIntent().getExtras());
        r3.replace(R.id.container, r4, AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO);
        r3.commitAllowingStateLoss();
        setResult(-1);
        return;
    L6:
        FragmentTransaction r5 = getSupportFragmentManager().beginTransaction();
        AllowFolderFragment r6 = AllowFolderFragment.h1(getResources().getString(com.rocks.themelibrary.R.string.allow_text), ThemeUtils.y0(), true);
        r5.replace(R.id.container, r6, "allowedPermission");
        r5.commitAllowingStateLoss();
        setResult(-1);
    }

    private void P5() {
        if (ThemeUtils.M(getApplicationContext()) == false) goto L6;
        File r3 = Environment.getExternalStorageDirectory();
        FragmentTransaction r4 = getSupportFragmentManager().beginTransaction();
        SelectVideoFragment r5 = SelectVideoFragment.i2(getIntent().getExtras(), r3.getPath(), true, this.f67864e, this.f67865f, this.f67867h);
        r4.replace(R.id.container, r5, "video1");
        r4.commitAllowingStateLoss();
        setResult(-1);
        return;
    L6:
        FragmentTransaction r6 = getSupportFragmentManager().beginTransaction();
        AllowFolderFragment r7 = AllowFolderFragment.h1(getResources().getString(com.rocks.themelibrary.R.string.allow_text), ThemeUtils.y0(), true);
        r6.replace(R.id.container, r7, "allowedPermission");
        r6.commitAllowingStateLoss();
        setResult(-1);
    }

    @Override // com.rocks.themelibrary.AllowFolderFragment.OnAllowPermissionFragmentInteractionListener
    public void o2() {
        int r3 = this.f67866g;
        if (r3 != 0) goto L7;
        P5();
        return;
    L7:
        if (r3 != 1) goto L10;
        O5();
        return;
    L10:
        N5();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int r3, int r4, Intent r5) {
        super.onActivityResult(r3, r4, r5);
        Fragment r6 = getCurrentFragment();
        if (r6 == null) goto L6;
        r6.onActivityResult(r3, r4, r5);
        return;
    }

    @Override // com.rocks.themelibrary.BaseActivityParent, com.rocks.systemcompat.BackCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment r3 = getCurrentFragment();
        if ((r3 instanceof SelectVideoFragment) == false) goto L10;
        SelectVideoFragment r4 = (SelectVideoFragment) r3;
        if (r4.I1() == false) goto L8;
        r4.U1();
        return;
    L8:
        setResult(-1);
        finish();
        return;
    L10:
        setResult(-1);
        finish();
    }

    @Override // com.rocks.music.selected.Hilt_SelectedVideoActivity, com.rocks.themelibrary.BaseActivityParent, com.rocks.systemcompat.BackCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle r3) {
        ThemeUtils.f1(this);
        super.onCreate(r3);
        setContentView(R.layout.activity_selected_video);
        if (getIntent() == null) goto L5;
        this.f67864e = getIntent().getBooleanExtra("IS_FROM_PLAYLIST", false);
        this.f67867h = getIntent().getStringExtra("PLAYLIST_NAME");
        this.f67865f = getIntent().getBooleanExtra("IS_FROM_FAV", false);
        this.f67866g = getIntent().getIntExtra("MEDIA_TYPE", 0);
    L5:
        int r4 = this.f67866g;
        if (r4 != 0) goto L10;
        P5();
        return;
    L10:
        if (r4 != 1) goto L13;
        O5();
        return;
    L13:
        Toolbar r5 = (Toolbar) findViewById(R.id.select_video_toolbar);
        setSupportActionBar(r5);
        r5.setVisibility(8);
        N5();
    }

    @Override // com.rocks.music.selected.SelectVideoFragment.OnFragmentInteractionListener
    public void onListFragmentInteraction(List r3, int r4) {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int r3, String[] r4, int[] r5) {
        super.onRequestPermissionsResult(r3, r4, r5);
        if (r5 != null) goto L5;
    L18:
        Fragment r6 = getSupportFragmentManager().findFragmentById(R.id.container);
        if ((r6 instanceof AllowFolderFragment) == false) goto L22;
        r6.onRequestPermissionsResult(r3, r4, r5);
        return;
    L22:
        return;
    L5:
        if (r5.length <= 0) goto L18;
        if (r5[0] != 0) goto L18;
        int r7 = this.f67866g;
        if (r7 != 0) goto L13;
        P5();
        return;
    L13:
        if (r7 != 1) goto L16;
        O5();
        return;
    L16:
        N5();
    }
}
