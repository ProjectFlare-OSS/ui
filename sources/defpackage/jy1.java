package defpackage;

import android.os.Bundle;
import androidx.preference.ListPreference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class jy1 extends ev2 {
    public int t0;
    public CharSequence[] u0;
    public CharSequence[] v0;

    @Override // defpackage.ev2, defpackage.to0, defpackage.w61
    public final void F(Bundle bundle) {
        super.F(bundle);
        if (bundle != null) {
            this.t0 = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.u0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.v0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) h0();
        CharSequence[] charSequenceArr = listPreference.S;
        CharSequence[] charSequenceArr2 = listPreference.T;
        if (charSequenceArr == null || charSequenceArr2 == null) {
            xw.p("ListPreference requires an entries array and an entryValues array.");
            return;
        }
        this.t0 = listPreference.L(listPreference.U);
        this.u0 = listPreference.S;
        this.v0 = charSequenceArr2;
    }

    @Override // defpackage.ev2, defpackage.to0, defpackage.w61
    public final void P(Bundle bundle) {
        super.P(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.t0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.u0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.v0);
    }

    @Override // defpackage.ev2
    public final void j0(boolean z) {
        int i;
        if (!z || (i = this.t0) < 0) {
            return;
        }
        String string = this.v0[i].toString();
        ListPreference listPreference = (ListPreference) h0();
        listPreference.getClass();
        listPreference.M(string);
    }

    @Override // defpackage.ev2
    public final void k0(y75 y75Var) {
        y75Var.n(this.u0, this.t0, new j60(this, 1));
        y75Var.m(null, null);
    }
}
