package defpackage;

import android.R;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.preference.EditTextPreference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class lu0 extends ev2 {
    public EditText t0;
    public CharSequence u0;
    public final cd v0 = new cd(9, this);
    public long w0 = -1;

    @Override // defpackage.ev2, defpackage.to0, defpackage.w61
    public final void F(Bundle bundle) {
        super.F(bundle);
        if (bundle == null) {
            this.u0 = ((EditTextPreference) h0()).S;
        } else {
            this.u0 = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // defpackage.ev2, defpackage.to0, defpackage.w61
    public final void P(Bundle bundle) {
        super.P(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.u0);
    }

    @Override // defpackage.ev2
    public final void i0(View view) {
        super.i0(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.t0 = editText;
        if (editText == null) {
            xw.p("Dialog view must contain an EditText with id @android:id/edit");
            return;
        }
        editText.requestFocus();
        this.t0.setText(this.u0);
        EditText editText2 = this.t0;
        editText2.setSelection(editText2.getText().length());
        ((EditTextPreference) h0()).getClass();
    }

    @Override // defpackage.ev2
    public final void j0(boolean z) {
        if (z) {
            String string = this.t0.getText().toString();
            EditTextPreference editTextPreference = (EditTextPreference) h0();
            editTextPreference.getClass();
            editTextPreference.L(string);
        }
    }

    public final void l0() {
        long j = this.w0;
        if (j == -1 || j + 1000 <= SystemClock.currentThreadTimeMillis()) {
            return;
        }
        EditText editText = this.t0;
        if (editText == null || !editText.isFocused()) {
            this.w0 = -1L;
            return;
        }
        if (((InputMethodManager) this.t0.getContext().getSystemService("input_method")).showSoftInput(this.t0, 0)) {
            this.w0 = -1L;
            return;
        }
        EditText editText2 = this.t0;
        cd cdVar = this.v0;
        editText2.removeCallbacks(cdVar);
        this.t0.postDelayed(cdVar, 50L);
    }
}
