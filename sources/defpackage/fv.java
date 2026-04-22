package defpackage;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.tombayley.switchbutton.SwitchButton;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fv implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fv(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j52 j52Var = ((BottomSheetBehavior) obj).j;
                if (j52Var != null) {
                    j52Var.t(fFloatValue);
                }
                break;
            case 1:
                ((CollapsingToolbarLayout) obj).setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 2:
                t50 t50Var = (t50) obj;
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR")).intValue();
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR_REVERSE")).intValue();
                u50 u50Var = (u50) t50Var.g;
                u50Var.a = iIntValue;
                u50Var.b = iIntValue2;
                bk1 bk1Var = t50Var.b;
                if (bk1Var != null) {
                    bk1Var.w(u50Var);
                }
                break;
            case 3:
                hx0 hx0Var = (hx0) obj;
                hx0Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hx0Var.e.invalidate();
                break;
            case 4:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                ez0 ez0Var = (ez0) obj;
                ez0Var.c.setAlpha(iFloatValue);
                ez0Var.d.setAlpha(iFloatValue);
                ez0Var.s.invalidate();
                break;
            case 5:
                b01 b01Var = (b01) obj;
                int iIntValue3 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR")).intValue();
                int iIntValue4 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR_REVERSE")).intValue();
                int iIntValue5 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_RADIUS")).intValue();
                int iIntValue6 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_RADIUS_REVERSE")).intValue();
                int iIntValue7 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_STROKE")).intValue();
                int iIntValue8 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_STROKE_REVERSE")).intValue();
                c01 c01Var = b01Var.h;
                c01Var.a = iIntValue3;
                c01Var.b = iIntValue4;
                c01Var.c = iIntValue5;
                c01Var.d = iIntValue6;
                c01Var.e = iIntValue7;
                c01Var.f = iIntValue8;
                bk1 bk1Var2 = b01Var.b;
                if (bk1Var2 != null) {
                    bk1Var2.w(c01Var);
                }
                break;
            case 6:
                ((pn1) obj).m = valueAnimator.getAnimatedFraction();
                break;
            case 7:
                bd3 bd3Var = (bd3) obj;
                int iIntValue9 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR")).intValue();
                int iIntValue10 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR_REVERSE")).intValue();
                int iIntValue11 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_SCALE")).intValue();
                int iIntValue12 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_SCALE_REVERSE")).intValue();
                cd3 cd3Var = bd3Var.j;
                cd3Var.a = iIntValue9;
                cd3Var.b = iIntValue10;
                cd3Var.c = iIntValue11;
                cd3Var.d = iIntValue12;
                bk1 bk1Var3 = bd3Var.b;
                if (bk1Var3 != null) {
                    bk1Var3.w(cd3Var);
                }
                break;
            case 8:
                ((vk3) obj).invalidateSelf();
                break;
            case 9:
                t50 t50Var2 = (t50) obj;
                int iIntValue13 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COORDINATE")).intValue();
                jm3 jm3Var = (jm3) t50Var2.g;
                jm3Var.a = iIntValue13;
                bk1 bk1Var4 = t50Var2.b;
                if (bk1Var4 != null) {
                    bk1Var4.w(jm3Var);
                }
                break;
            case 10:
                t50 t50Var3 = (t50) obj;
                int iIntValue14 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COORDINATE")).intValue();
                int iIntValue15 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COORDINATE_REVERSE")).intValue();
                fv3 fv3Var = (fv3) t50Var3.g;
                fv3Var.a = iIntValue14;
                fv3Var.b = iIntValue15;
                bk1 bk1Var5 = t50Var3.b;
                if (bk1Var5 != null) {
                    bk1Var5.w(fv3Var);
                }
                break;
            case 11:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                SwitchButton switchButton = (SwitchButton) obj;
                ArgbEvaluator argbEvaluator = switchButton.D;
                int i2 = switchButton.B;
                if (i2 == 1 || i2 == 3 || i2 == 4) {
                    switchButton.y.c = ((Integer) argbEvaluator.evaluate(fFloatValue2, Integer.valueOf(switchButton.z.c), Integer.valueOf(switchButton.A.c))).intValue();
                    rv3 rv3Var = switchButton.y;
                    rv3 rv3Var2 = switchButton.z;
                    float f = rv3Var2.d;
                    rv3 rv3Var3 = switchButton.A;
                    rv3Var.d = nm4.d(rv3Var3.d, f, fFloatValue2, f);
                    if (switchButton.B != 1) {
                        float f2 = rv3Var2.a;
                        rv3Var.a = nm4.d(rv3Var3.a, f2, fFloatValue2, f2);
                    }
                    rv3Var.b = ((Integer) argbEvaluator.evaluate(fFloatValue2, Integer.valueOf(rv3Var2.b), Integer.valueOf(switchButton.A.b))).intValue();
                } else if (i2 == 5) {
                    rv3 rv3Var4 = switchButton.y;
                    float f3 = switchButton.z.a;
                    float fD = nm4.d(switchButton.A.a, f3, fFloatValue2, f3);
                    rv3Var4.a = fD;
                    float f4 = switchButton.u;
                    float f5 = (fD - f4) / (switchButton.v - f4);
                    rv3Var4.b = ((Integer) argbEvaluator.evaluate(f5, Integer.valueOf(switchButton.l), Integer.valueOf(switchButton.m))).intValue();
                    rv3 rv3Var5 = switchButton.y;
                    rv3Var5.d = switchButton.d * f5;
                    rv3Var5.c = ((Integer) argbEvaluator.evaluate(f5, 0, Integer.valueOf(switchButton.o))).intValue();
                }
                switchButton.postInvalidate();
                break;
            case 12:
                ((TabLayout) obj).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            case 13:
                ((TextInputLayout) obj).w0.A(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ez3 ez3Var = (ez3) obj;
                fz3 fz3Var = ez3Var.i;
                fz3Var.c = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                bk1 bk1Var6 = ez3Var.b;
                if (bk1Var6 != null) {
                    bk1Var6.w(fz3Var);
                }
                break;
        }
    }
}
