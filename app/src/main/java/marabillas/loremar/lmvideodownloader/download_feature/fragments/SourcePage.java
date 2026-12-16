package marabillas.loremar.lmvideodownloader.download_feature.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewFragment;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import marabillas.loremar.lmvideodownloader.safety.DownloaderPolicy;

/* JADX INFO: loaded from: classes7.dex */
public class SourcePage extends WebViewFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f95185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f95186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OnUpdateLinkListener f95187c;

    /* JADX INFO: renamed from: marabillas.loremar.lmvideodownloader.download_feature.fragments.SourcePage$1, reason: invalid class name */
    class AnonymousClass1 extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SourcePage f95188a;

        /* JADX INFO: renamed from: marabillas.loremar.lmvideodownloader.download_feature.fragments.SourcePage$1$1, reason: invalid class name and collision with other inner class name */
        class C04541 extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f95189a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AnonymousClass1 f95190b;

            C04541(AnonymousClass1 r3, String r4) {
                this.f95190b = r3;
                this.f95189a = r4;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String r3 = this.f95189a.toLowerCase();
                if (r3.contains("mp4") == false) goto L5;
            L6:
                Log.i("loremarTest", "retreiving headers from " + this.f95189a);
                URLConnection r4 = new URL(this.f95189a).openConnection();     // Catch: IOException -> L9
            L11:
                if (r4 == null) goto L40;
                String r5 = r4.getHeaderField("content-type");
                if (r5 == null) goto L39;
                String r6 = r5.toLowerCase();
                String r7 = r4.getHeaderField("Location");
                if (r7 != null) goto L44;
                r7 = r4.getURL().toString();
            L44:
            L26:
                e = move-exception;
                e.printStackTrace();
                return;
            L18:
                if (r6.contains("video") == true) goto L21;
                Log.i("loremarTest", "not a video");     // Catch: IOException -> L26
                return;
            L21:
                if (new URL(SourcePage.b(this.f95190b.f95188a)).getHost().contains("youtube.com") == false) goto L23;
            L28:
                int r8 = r7.lastIndexOf("&range");     // Catch: IOException -> L26
                if (r8 <= 0) goto L31;
                r7 = r7.substring(0, r8);     // Catch: IOException -> L26
            L31:
                URLConnection r9 = new URL(r7).openConnection();     // Catch: IOException -> L26
                r9.connect();     // Catch: IOException -> L26
                String r10 = r9.getHeaderField("content-length");     // Catch: IOException -> L26
            L32:
                if (r10 != null) goto L34;
                return;
            L34:
                if (Long.parseLong(r10) != SourcePage.c(this.f95190b.f95188a)) goto L47;
                Log.i("loremarTest", "video with same size found");     // Catch: IOException -> L26
                SourcePage.a(this.f95190b.f95188a).a(r7);     // Catch: IOException -> L26
                this.f95190b.f95188a.getActivity().runOnUiThread(new RunnableC04551(this));     // Catch: IOException -> L26
                return;
            L47:
                return;
            L23:
                if (new URL(r7).getHost().contains("googlevideo.com") == true) goto L28;
                r10 = r4.getHeaderField("content-length");     // Catch: IOException -> L26
                goto L32
            L39:
                Log.i("loremarTest", "no content type");
                return;
            L40:
                Log.i("loremarTest", "no connection");
                return;
            L9:
                e = move-exception;
                e.printStackTrace();
                r4 = null;
                goto L11
            L5:
                if (r3.contains("video") == true) goto L6;
            }
        }

        AnonymousClass1(SourcePage r3) {
            this.f95188a = r3;
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView r3, String r4) {
            new C04541(this, r4).start();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r3, WebResourceRequest r4) {
            return true;
        }
    }

    interface OnUpdateLinkListener {
        void a(String r3);
    }

    public SourcePage() {
    }

    static /* bridge */ /* synthetic */ OnUpdateLinkListener a(SourcePage r3) {
        return r3.f95187c;
    }

    static /* bridge */ /* synthetic */ String b(SourcePage r3) {
        return r3.f95186b;
    }

    static /* bridge */ /* synthetic */ long c(SourcePage r3) {
        return r3.f95185a;
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle r3) {
        super.onCreate(r3);
        this.f95185a = getArguments().getLong("size");
        this.f95186b = getArguments().getString("page");
    }

    @Override // android.app.Fragment
    public void onViewCreated(View r3, Bundle r4) {
        getWebView().getSettings().setJavaScriptEnabled(true);
        getWebView().setWebViewClient(new AnonymousClass1(this));
        if (DownloaderPolicy.p(this.f95186b) == true) goto L6;
        getWebView().loadUrl(this.f95186b);
        return;
    }
}
