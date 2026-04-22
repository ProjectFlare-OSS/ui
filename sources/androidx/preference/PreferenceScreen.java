package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.tombayley.volumepanel.R;
import defpackage.gv2;
import defpackage.t83;
import defpackage.w61;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public final boolean U;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, t83.o(context, R.attr.preferenceScreenStyle, android.R.attr.preferenceScreenStyle), 0);
        this.U = true;
    }

    @Override // androidx.preference.Preference
    public final void v() {
        w61 w61Var;
        if (this.l != null || this.m != null || this.O.size() == 0 || (w61Var = (gv2) this.b.j) == null) {
            return;
        }
        for (w61Var = (gv2) this.b.j; w61Var != null; w61Var = w61Var.u) {
        }
    }
}
