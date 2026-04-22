package com.tombayley.volumepanel.app.ui.preferences;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.preference.Preference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.extensions.SwitcherXNoTouch;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.ov2;
import defpackage.pl0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class CustomSwitchPreference extends Preference {
    public boolean M;

    public /* synthetic */ CustomSwitchPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    @Override // androidx.preference.Preference
    public final void A(Object obj) {
        Boolean bool = (Boolean) obj;
        this.M = k(bool != null ? bool.booleanValue() : false);
    }

    public final void L(boolean z) {
        this.M = z;
        C(z);
        q();
    }

    @Override // androidx.preference.Preference
    public void u(ov2 ov2Var) {
        super.u(ov2Var);
        View view = ov2Var.a;
        int i = R.id.custom_switch;
        SwitcherXNoTouch switcherXNoTouch = (SwitcherXNoTouch) jg0.l(view, R.id.custom_switch);
        if (switcherXNoTouch != null) {
            i = android.R.id.icon;
            if (((AppCompatImageView) jg0.l(view, android.R.id.icon)) != null) {
                i = R.id.radial_fade;
                View viewL = jg0.l(view, R.id.radial_fade);
                if (viewL != null) {
                    i = android.R.id.summary;
                    if (((TextView) jg0.l(view, android.R.id.summary)) != null) {
                        i = android.R.id.title;
                        if (((TextView) jg0.l(view, android.R.id.title)) != null) {
                            i = R.id.widget_frame;
                            if (((FrameLayout) jg0.l(view, R.id.widget_frame)) != null) {
                                viewL.getBackground().setTint(this.a.getColor(R.color.colorAccent));
                                viewL.setVisibility(this.M ? 0 : 4);
                                switcherXNoTouch.b(this.M);
                                return;
                            }
                        }
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.preference.Preference
    public void v() {
        L(!this.M);
    }

    @Override // androidx.preference.Preference
    public final Object x(TypedArray typedArray, int i) {
        return Boolean.valueOf(typedArray.getBoolean(i, false));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomSwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomSwitchPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomSwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        this.D = R.layout.preference_custom_switch;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomSwitchPreference(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }
}
