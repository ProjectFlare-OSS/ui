package com.tombayley.volumepanel.service.ui.panels;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import com.tombayley.volumepanel.R;
import defpackage.bc1;
import defpackage.ei4;
import defpackage.km2;
import defpackage.lv2;
import defpackage.pl0;
import defpackage.q74;
import defpackage.um1;
import defpackage.ut3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelAndroid16RGB extends PanelAndroid16 {
    public static final /* synthetic */ int l0 = 0;
    public final ut3 e0;
    public final int f0;
    public final LinkedList g0;
    public final LinkedList h0;
    public float i0;
    public long j0;
    public ArrayList k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelAndroid16RGB(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.e0 = ut3.A;
        this.f0 = R.layout.volume_wrapper_android_16;
        this.g0 = new LinkedList();
        this.h0 = new LinkedList();
        this.i0 = q74.w(context);
        this.j0 = q74.v(context);
    }

    @Override // defpackage.bp2, defpackage.dp2, defpackage.vo2
    public final void C() {
        super.C();
        LinkedList linkedList = this.g0;
        linkedList.clear();
        LinkedList<ValueAnimator> linkedList2 = this.h0;
        for (ValueAnimator valueAnimator : linkedList2) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
        linkedList2.clear();
        bc1 bc1Var = new bc1();
        bc1Var.b(get_cornerRadius());
        bc1Var.d(this.i0);
        ArrayList arrayList = this.k0;
        if (arrayList == null) {
            um1.w("rgbColors");
            throw null;
        }
        bc1Var.a(arrayList);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        valueAnimatorOfFloat.setRepeatCount(-1);
        long j = this.j0;
        if (j < 0) {
            j = 0;
        }
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new km2(bc1Var, valueAnimatorOfFloat, 0));
        valueAnimatorOfFloat.start();
        linkedList.add(bc1Var);
        linkedList2.add(valueAnimatorOfFloat);
        getPanelCard().setForeground(bc1Var);
    }

    @Override // defpackage.vo2
    public final void G() {
        Context context = getContext();
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        String string = context.getString(R.string.key_android_16_rgb_colors);
        string.getClass();
        setRgbColors(um1.o(sharedPreferences, string, ei4.e(Integer.valueOf(context.getColor(R.color.android_16_rgb_color_1)), Integer.valueOf(context.getColor(R.color.android_16_rgb_color_2)), Integer.valueOf(context.getColor(R.color.android_16_rgb_color_3)))));
    }

    @Override // defpackage.vo2
    public final void d() {
        super.d();
        for (ValueAnimator valueAnimator : this.h0) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
    }

    public final long getRgbAnimSpeed() {
        return this.j0;
    }

    public final float getRgbBorderThickness() {
        return this.i0;
    }

    @Override // com.tombayley.volumepanel.service.ui.panels.PanelAndroid16, defpackage.vo2
    public ut3 getStyle() {
        return this.e0;
    }

    @Override // com.tombayley.volumepanel.service.ui.panels.PanelAndroid16, defpackage.bp2
    public int getWrapperLayout() {
        return this.f0;
    }

    @Override // defpackage.bp2, defpackage.dp2, defpackage.vo2
    public void setCornerRadiusPx(float f) {
        super.setCornerRadiusPx(f);
        Iterator it = this.g0.iterator();
        while (it.hasNext()) {
            ((bc1) it.next()).b(f);
        }
    }

    public final void setRgbAnimSpeed(long j) {
        if (j < 0) {
            j = 0;
        }
        this.j0 = j;
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).setDuration(j);
        }
    }

    public final void setRgbBorderThickness(float f) {
        this.i0 = f;
        Iterator it = this.g0.iterator();
        while (it.hasNext()) {
            ((bc1) it.next()).d(f);
        }
    }

    public final void setRgbColors(ArrayList<Integer> arrayList) {
        arrayList.getClass();
        this.k0 = arrayList;
        Iterator it = this.g0.iterator();
        while (it.hasNext()) {
            ((bc1) it.next()).a(arrayList);
        }
    }

    @Override // defpackage.dp2, defpackage.vo2
    public final void w(boolean z) {
        super.w(z);
        LinkedList linkedList = this.h0;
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
    public PanelAndroid16RGB(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelAndroid16RGB(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PanelAndroid16RGB(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
