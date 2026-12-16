package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class StreamLocalUriFetcher extends LocalUriFetcher<InputStream> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final UriMatcher f24602d = null;

    static {
        UriMatcher r3 = new UriMatcher(-1);
        f24602d = r3;
        r3.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        r3.addURI("com.android.contacts", "contacts/lookup/*", 1);
        r3.addURI("com.android.contacts", "contacts/#/photo", 2);
        r3.addURI("com.android.contacts", "contacts/#", 3);
        r3.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        r3.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public StreamLocalUriFetcher(ContentResolver r3, Uri r4) {
        super(r3, r4);
    }

    private InputStream h(Uri r3, ContentResolver r4) {
        int r5 = f24602d.match(r3);
        if (r5 != 1) goto L5;
    L12:
        Uri r6 = ContactsContract.Contacts.lookupContact(r4, r3);
        if (r6 == null) goto L17;
        return i(r4, r6);
    L17:
        throw new FileNotFoundException("Contact cannot be found");
    L5:
        if (r5 == 3) goto L11;
        if (r5 == 5) goto L12;
        return r4.openInputStream(r3);
    L11:
        return i(r4, r3);
    }

    private InputStream i(ContentResolver r3, Uri r4) {
        return ContactsContract.Contacts.openContactPhotoInputStream(r3, r4, true);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.LocalUriFetcher
    protected /* bridge */ /* synthetic */ void d(Object r3) {
        f((InputStream) r3);
    }

    @Override // com.bumptech.glide.load.data.LocalUriFetcher
    protected /* bridge */ /* synthetic */ Object e(Uri r3, ContentResolver r4) {
        return g(r3, r4);
    }

    protected void f(InputStream r3) {
        r3.close();
    }

    protected InputStream g(Uri r3, ContentResolver r4) {
        InputStream r5 = h(r3, r4);
        if (r5 == null) goto L6;
        return r5;
    L6:
        throw new FileNotFoundException("InputStream is null for " + r3);
    }
}
