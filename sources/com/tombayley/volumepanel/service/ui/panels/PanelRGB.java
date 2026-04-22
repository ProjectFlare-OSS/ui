package com.tombayley.volumepanel.service.ui.panels;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperAndroid;
import defpackage.bc1;
import defpackage.el3;
import defpackage.k85;
import defpackage.km2;
import defpackage.mi1;
import defpackage.pl0;
import defpackage.um1;
import defpackage.ut3;
import defpackage.vm2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelRGB extends PanelAndroid {
    public static final /* synthetic */ int h0 = 0;
    public final ut3 a0;
    public final LinkedList b0;
    public final LinkedList c0;
    public float d0;
    public long e0;
    public ArrayList f0;
    public final vm2 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelRGB(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a0 = ut3.o;
        this.b0 = new LinkedList();
        this.c0 = new LinkedList();
        this.d0 = k85.n(context);
        this.e0 = k85.m(context);
        this.g0 = new vm2(3, this);
    }

    @Override // com.tombayley.volumepanel.service.ui.panels.PanelAndroid, defpackage.dp2, defpackage.vo2
    public final void C() {
        super.C();
        this.b0.clear();
        LinkedList<ValueAnimator> linkedList = this.c0;
        for (ValueAnimator valueAnimator : linkedList) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
        linkedList.clear();
        for (mi1 mi1Var : getWrappers()) {
            bc1 bc1VarQ = Q();
            mi1Var.getClass();
            ViewGroup viewGroup = (ViewGroup) ((WrapperAndroid) mi1Var).findViewById(R.id.wrapper_content);
            viewGroup.getClass();
            viewGroup.setForeground(bc1VarQ);
        }
    }

    @Override // defpackage.vo2
    public final void G() {
        Context context = getContext();
        context.getClass();
        setRgbColors(k85.o(context));
    }

    public final bc1 Q() {
        bc1 bc1Var = new bc1();
        bc1Var.b(get_cornerRadius());
        bc1Var.d(this.d0);
        ArrayList arrayList = this.f0;
        if (arrayList == null) {
            um1.w("rgbColors");
            throw null;
        }
        bc1Var.a(arrayList);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        valueAnimatorOfFloat.setRepeatCount(-1);
        long j = this.e0;
        if (j < 0) {
            j = 0;
        }
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new km2(bc1Var, valueAnimatorOfFloat, 1));
        valueAnimatorOfFloat.start();
        this.b0.add(bc1Var);
        this.c0.add(valueAnimatorOfFloat);
        return bc1Var;
    }

    @Override // defpackage.vo2
    public final void d() {
        super.d();
        for (ValueAnimator valueAnimator : this.c0) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
    }

    public final long getRgbAnimSpeed() {
        return this.e0;
    }

    public final float getRgbBorderThickness() {
        return this.d0;
    }

    @Override // defpackage.vo2
    public el3 getShortcutCreatedListener() {
        return this.g0;
    }

    @Override // com.tombayley.volumepanel.service.ui.panels.PanelAndroid, defpackage.vo2
    public ut3 getStyle() {
        return this.a0;
    }

    @Override // defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        Iterator it = this.b0.iterator();
        while (it.hasNext()) {
            ((bc1) it.next()).b(f);
        }
    }

    public final void setRgbAnimSpeed(long j) {
        if (j < 0) {
            j = 0;
        }
        this.e0 = j;
        Iterator it = this.c0.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).setDuration(j);
        }
    }

    public final void setRgbBorderThickness(float f) {
        this.d0 = f;
        Iterator it = this.b0.iterator();
        while (it.hasNext()) {
            ((bc1) it.next()).d(f);
        }
    }

    public final void setRgbColors(ArrayList<Integer> arrayList) {
        arrayList.getClass();
        this.f0 = arrayList;
        Iterator it = this.b0.iterator();
        while (it.hasNext()) {
            ((bc1) it.next()).a(arrayList);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void w(boolean z) {
        super.w(z);
        LinkedList linkedList = this.c0;
        if (z) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((ValueAnimator) it.next()).start();
            }
        } else {
            Iterator it2 = linkedList.iterator();
            while (it2.hasNext()) {
                ((ValueAnimator) it2.next()).cancel();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelRGB(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelRGB(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelRGB(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
