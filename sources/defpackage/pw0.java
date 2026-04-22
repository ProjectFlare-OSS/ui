package defpackage;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pw0 {
    public final /* synthetic */ rw0 a;

    public pw0(rw0 rw0Var) {
        this.a = rw0Var;
    }

    public final void a(TextInputLayout textInputLayout) {
        rw0 rw0Var = this.a;
        ow0 ow0Var = rw0Var.v;
        if (rw0Var.s == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = rw0Var.s;
        if (editText != null) {
            editText.removeTextChangedListener(ow0Var);
            if (rw0Var.s.getOnFocusChangeListener() == rw0Var.a().e()) {
                rw0Var.s.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        rw0Var.s = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(ow0Var);
        }
        rw0Var.a().l(rw0Var.s);
        rw0Var.j(rw0Var.a());
    }
}
