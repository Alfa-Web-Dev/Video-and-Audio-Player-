package com.rocks.themelibrary.search;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

/* JADX INFO: loaded from: classes6.dex */
public class SuggestionViewModel extends ViewModel {
    public SuggestionViewModel() {
    }

    public LiveData t() {
        return SuggestionRepository.a().f76472c;
    }

    public void u(String r3) {
        SuggestionRepository.a().b(r3);
    }
}
