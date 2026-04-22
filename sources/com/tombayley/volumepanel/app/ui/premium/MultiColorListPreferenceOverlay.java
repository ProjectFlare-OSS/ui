package com.tombayley.volumepanel.app.ui.premium;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.modules.preferences.MultiColorListPreference;
import defpackage.ov2;
import defpackage.pl0;
import defpackage.ql2;
import defpackage.rl2;
import defpackage.sl2;
import defpackage.um1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class MultiColorListPreferenceOverlay extends MultiColorListPreference implements sl2 {
    public final ql2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiColorListPreferenceOverlay(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        this.U = new ql2(null, rl2.a);
        c(context, attributeSet);
    }

    @Override // defpackage.sl2
    public final ql2 getOverlayData() {
        ql2 ql2Var = this.U;
        if (ql2Var != null) {
            return ql2Var;
        }
        um1.w("overlayData");
        throw null;
    }

    @Override // com.tombayley.volumepanel.app.ui.modules.preferences.MultiColorListPreference, androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        View view = ov2Var.a;
        if (view.findViewById(R.id.premium_overlay_widget) != null) {
            return;
        }
        getOverlayData().b = (ViewGroup) view;
        e();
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiColorListPreferenceOverlay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiColorListPreferenceOverlay(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiColorListPreferenceOverlay(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ MultiColorListPreferenceOverlay(Context context, AttributeSet attributeSet, int i, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
