package com.tombayley.volumepanel.app.ui.extensions;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tombayley.volumepanel.R;
import defpackage.j03;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.pl0;
import defpackage.ps3;
import defpackage.q81;
import defpackage.um1;
import defpackage.vv;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class SwitcherXLayout extends ConstraintLayout {
    public ps3 q;
    public final String r;
    public boolean s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitcherXLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        LayoutInflater.from(context).inflate(R.layout.switcherx_layout, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j03.d);
        typedArrayObtainStyledAttributes.getClass();
        this.r = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void setValue(boolean z) {
        ps3 ps3Var = this.q;
        if (ps3Var != null) {
            ((SwitcherXNoTouch) ps3Var.c).b(z);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = R.id.switcherx;
        SwitcherXNoTouch switcherXNoTouch = (SwitcherXNoTouch) jg0.l(this, R.id.switcherx);
        if (switcherXNoTouch != null) {
            i = R.id.title;
            AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(this, R.id.title);
            if (appCompatTextView != null) {
                this.q = new ps3(this, switcherXNoTouch, appCompatTextView);
                appCompatTextView.setText(this.r);
                ps3 ps3Var = this.q;
                if (ps3Var != null) {
                    ((SwitcherXLayout) ps3Var.b).setOnClickListener(new vv(28, this));
                    return;
                } else {
                    um1.w("binding");
                    throw null;
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(getResources().getResourceName(i)));
    }

    public final void setChecked(boolean z) {
        this.s = z;
        setValue(z);
    }

    public final void setOnCheckedChangeListener(q81 q81Var) {
        q81Var.getClass();
        ps3 ps3Var = this.q;
        if (ps3Var != null) {
            ((SwitcherXNoTouch) ps3Var.c).setOnCheckedChangeListener(q81Var);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwitcherXLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwitcherXLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SwitcherXLayout(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
