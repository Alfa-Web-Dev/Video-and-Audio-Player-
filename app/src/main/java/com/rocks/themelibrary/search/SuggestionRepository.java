package com.rocks.themelibrary.search;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.rocks.themelibrary.Constants;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes6.dex */
public class SuggestionRepository {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static SuggestionRepository f76469d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f76470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SuggestionService f76471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final MutableLiveData f76472c;

    SuggestionRepository() {
        this.f76470a = SuggestionRepository.class.getName();
        this.f76472c = new MutableLiveData();
        this.f76471b = (SuggestionService) new Retrofit.Builder().b(Constants.f74337i).a(ScalarsConverterFactory.f()).d().b(SuggestionService.class);
    }

    public static SuggestionRepository a() {
        if (f76469d != null) goto L6;
        f76469d = new SuggestionRepository();
    L6:
        return f76469d;
    }

    public LiveData b(String r5) {
        this.f76471b.getSuggestions(Constants.f74338j, Constants.f74339k, Constants.f74340l, r5).d(new AnonymousClass1(this));
        return this.f76472c;
    }
}
