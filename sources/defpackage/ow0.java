package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ow0 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ ow0(View view, int i) {
        this.a = i;
        this.b = view;
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                ((rw0) this.b).a().a();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                ((rw0) this.b).a().b();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.a;
        View view = this.b;
        switch (i4) {
            case 0:
                break;
            case 1:
                view.setVisibility(i3 == 0 ? 4 : 0);
                break;
            default:
                SearchView searchView = (SearchView) view;
                Editable text = searchView.p.getText();
                searchView.a0 = text;
                boolean zIsEmpty = TextUtils.isEmpty(text);
                searchView.u(!zIsEmpty);
                if (searchView.V && !searchView.O && zIsEmpty) {
                    searchView.u.setVisibility(8);
                } else {
                    i = 8;
                }
                searchView.w.setVisibility(i);
                searchView.q();
                searchView.t();
                if (searchView.K != null && !TextUtils.equals(charSequence, searchView.W)) {
                    searchView.K.a(charSequence.toString());
                }
                searchView.W = charSequence.toString();
                break;
        }
    }
}
