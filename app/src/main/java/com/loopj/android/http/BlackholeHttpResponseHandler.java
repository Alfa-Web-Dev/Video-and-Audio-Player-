package com.loopj.android.http;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpResponse;

/* JADX INFO: loaded from: classes5.dex */
public class BlackholeHttpResponseHandler extends AsyncHttpResponseHandler {
    public BlackholeHttpResponseHandler() {
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onCancel() {
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onFailure(int r3, Header[] r4, byte[] r5, Throwable r6) {
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onFinish() {
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler, com.loopj.android.http.ResponseHandlerInterface
    public void onPostProcessResponse(ResponseHandlerInterface r3, HttpResponse r4) {
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler, com.loopj.android.http.ResponseHandlerInterface
    public void onPreProcessResponse(ResponseHandlerInterface r3, HttpResponse r4) {
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onProgress(long r3, long r4) {
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onRetry(int r3) {
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onStart() {
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onSuccess(int r3, Header[] r4, byte[] r5) {
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onUserException(Throwable r3) {
    }
}
