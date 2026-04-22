package com.tombayley.volumepanel.app.ui.premium;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;
import defpackage.a74;
import defpackage.ov2;
import defpackage.pl0;
import defpackage.ql2;
import defpackage.rl2;
import defpackage.sl2;
import defpackage.um1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompatOverlay extends CustomSwitchPreference implements sl2 {
    public final ql2 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchPreferenceCompatOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0, 12, null);
        context.getClass();
        this.N = new ql2(null, rl2.a);
        c(context, attributeSet);
    }

    @Override // defpackage.sl2
    public final ql2 getOverlayData() {
        ql2 ql2Var = this.N;
        if (ql2Var != null) {
            return ql2Var;
        }
        um1.w("overlayData");
        throw null;
    }

    @Override // com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference, androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        a74.t(this, ov2Var);
    }

    @Override // com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference, androidx.preference.Preference
    public final void v() {
        Context context = this.a;
        context.getClass();
        Activity activity = (Activity) context;
        if (getOverlayData().a) {
            d(activity);
        } else {
            super.v();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SwitchPreferenceCompatOverlay(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ SwitchPreferenceCompatOverlay(Context context, AttributeSet attributeSet, int i, pl0 pl0Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
