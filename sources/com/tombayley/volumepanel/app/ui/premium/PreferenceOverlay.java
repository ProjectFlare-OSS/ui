package com.tombayley.volumepanel.app.ui.premium;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.Preference;
import defpackage.a74;
import defpackage.ov2;
import defpackage.ql2;
import defpackage.rl2;
import defpackage.sl2;
import defpackage.um1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceOverlay extends Preference implements sl2 {
    public ql2 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceOverlay(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        context.getClass();
        L(attributeSet);
    }

    public final void L(AttributeSet attributeSet) {
        Context context = this.a;
        context.getClass();
        this.M = new ql2(null, rl2.a);
        c(context, attributeSet);
    }

    @Override // defpackage.sl2
    public final ql2 getOverlayData() {
        ql2 ql2Var = this.M;
        if (ql2Var != null) {
            return ql2Var;
        }
        um1.w("overlayData");
        throw null;
    }

    @Override // androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        a74.t(this, ov2Var);
    }

    @Override // androidx.preference.Preference
    public final void v() {
        Context context = this.a;
        context.getClass();
        Activity activity = (Activity) context;
        if (getOverlayData().a) {
            d(activity);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceOverlay(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        L(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        L(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceOverlay(Context context) {
        super(context, null);
        context.getClass();
        L(null);
    }
}
