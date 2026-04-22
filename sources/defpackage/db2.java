package defpackage;

import android.os.Bundle;
import androidx.preference.MultiSelectListPreference;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class db2 extends ev2 {
    public final HashSet t0 = new HashSet();
    public boolean u0;
    public CharSequence[] v0;
    public CharSequence[] w0;

    @Override // defpackage.ev2, defpackage.to0, defpackage.w61
    public final void F(Bundle bundle) {
        super.F(bundle);
        HashSet hashSet = this.t0;
        if (bundle != null) {
            hashSet.clear();
            hashSet.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
            this.u0 = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
            this.v0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.w0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) h0();
        CharSequence[] charSequenceArr = multiSelectListPreference.S;
        CharSequence[] charSequenceArr2 = multiSelectListPreference.T;
        if (charSequenceArr == null || charSequenceArr2 == null) {
            xw.p("MultiSelectListPreference requires an entries array and an entryValues array.");
            return;
        }
        hashSet.clear();
        hashSet.addAll(multiSelectListPreference.U);
        this.u0 = false;
        this.v0 = multiSelectListPreference.S;
        this.w0 = charSequenceArr2;
    }

    @Override // defpackage.ev2, defpackage.to0, defpackage.w61
    public final void P(Bundle bundle) {
        super.P(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.t0));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.u0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.v0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.w0);
    }

    @Override // defpackage.ev2
    public final void j0(boolean z) {
        if (z && this.u0) {
            MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) h0();
            multiSelectListPreference.getClass();
            multiSelectListPreference.L(this.t0);
        }
        this.u0 = false;
    }

    @Override // defpackage.ev2
    public final void k0(y75 y75Var) {
        int length = this.w0.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = this.t0.contains(this.w0[i].toString());
        }
        y75Var.l(this.v0, zArr, new cb2(this));
    }
}
