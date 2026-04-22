package com.tombayley.volumepanel.app.ui.modules.preferences;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.preference.Preference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.ads.TemplatePreferenceSlim;
import defpackage.jd2;
import defpackage.ov2;
import defpackage.pl0;
import defpackage.yd2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class SingleAdPreference extends Preference {
    public jd2 M;
    public TemplatePreferenceSlim N;

    public /* synthetic */ SingleAdPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final void L() {
        if (this.N == null || this.M == null) {
            return;
        }
        Context context = this.a;
        context.getClass();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorText, typedValue, true);
        yd2 yd2Var = new yd2(typedValue.data, -1, ColorStateList.valueOf(context.getColor(R.color.colorPrimary)));
        TemplatePreferenceSlim templatePreferenceSlim = this.N;
        templatePreferenceSlim.getClass();
        templatePreferenceSlim.setStyles(yd2Var);
        jd2 jd2Var = this.M;
        jd2Var.getClass();
        templatePreferenceSlim.a(jd2Var);
    }

    @Override // androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        View view = ov2Var.a;
        view.getClass();
        this.N = (TemplatePreferenceSlim) view;
        L();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SingleAdPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SingleAdPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleAdPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        this.D = R.layout.preference_ad;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SingleAdPreference(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }
}
