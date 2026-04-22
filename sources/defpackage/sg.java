package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sg {
    public eo a;
    public bk1 b;
    public xq c;
    public ak1 d;
    public float e;
    public boolean f;

    public final void a() {
        lr0 lr0Var;
        eo eoVar = this.a;
        ak1 ak1Var = this.d;
        switch (ak1Var.a().ordinal()) {
            case 0:
                this.b.w(null);
                break;
            case 1:
                int i = ak1Var.j;
                int i2 = ak1Var.i;
                long j = ak1Var.p;
                if (((t50) eoVar.b) == null) {
                    eoVar.b = new t50((bk1) eoVar.k);
                }
                t50 t50Var = (t50) eoVar.b;
                if (t50Var.c != null && (t50Var.e != i2 || t50Var.f != i)) {
                    t50Var.e = i2;
                    t50Var.f = i;
                    ((ValueAnimator) t50Var.c).setValues(t50Var.e(false), t50Var.e(true));
                }
                t50Var.b(j);
                if (this.f) {
                    t50Var.f(this.e);
                } else {
                    t50Var.c();
                }
                this.c = t50Var;
                break;
            case 2:
                int i3 = ak1Var.j;
                int i4 = ak1Var.i;
                int i5 = ak1Var.a;
                float f = ak1Var.h;
                long j2 = ak1Var.p;
                if (((bd3) eoVar.c) == null) {
                    eoVar.c = new bd3((bk1) eoVar.k);
                }
                bd3 bd3Var = (bd3) eoVar.c;
                bd3Var.h(i4, i3, i5, f);
                bd3Var.b(j2);
                if (this.f) {
                    bd3Var.f(this.e);
                } else {
                    bd3Var.c();
                }
                this.c = bd3Var;
                break;
            case 3:
                boolean z = ak1Var.k;
                int i6 = z ? ak1Var.r : ak1Var.t;
                int i7 = z ? ak1Var.s : ak1Var.r;
                int iK = um1.k(ak1Var, i6);
                int iK2 = um1.k(ak1Var, i7);
                boolean z2 = i7 > i6;
                int i8 = ak1Var.a;
                long j3 = ak1Var.p;
                if (((wg4) eoVar.d) == null) {
                    eoVar.d = new wg4((bk1) eoVar.k);
                }
                wg4 wg4Var = (wg4) eoVar.d;
                xg4 xg4Var = wg4Var.h;
                if (wg4Var.d != iK || wg4Var.e != iK2 || wg4Var.f != i8 || wg4Var.g != z2) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
                    wg4Var.c = animatorSet;
                    wg4Var.d = iK;
                    wg4Var.e = iK2;
                    wg4Var.f = i8;
                    wg4Var.g = z2;
                    xg4Var.a = iK - i8;
                    xg4Var.b = iK + i8;
                    ru ruVarD = wg4Var.d(z2);
                    long j4 = wg4Var.a / 2;
                    ((AnimatorSet) wg4Var.c).playSequentially(wg4Var.e(ruVarD.b, ruVarD.c, j4, false, xg4Var), wg4Var.e(ruVarD.d, ruVarD.e, j4, true, xg4Var));
                }
                wg4Var.b(j3);
                if (this.f) {
                    wg4Var.f(this.e);
                } else {
                    wg4Var.c();
                }
                this.c = wg4Var;
                break;
            case 4:
                boolean z3 = ak1Var.k;
                int i9 = z3 ? ak1Var.r : ak1Var.t;
                int i10 = z3 ? ak1Var.s : ak1Var.r;
                int iK3 = um1.k(ak1Var, i9);
                int iK4 = um1.k(ak1Var, i10);
                long j5 = ak1Var.p;
                if (((t50) eoVar.e) == null) {
                    t50 t50Var2 = new t50((bk1) eoVar.k, 1);
                    t50Var2.e = -1;
                    t50Var2.f = -1;
                    t50Var2.g = new jm3();
                    eoVar.e = t50Var2;
                }
                t50 t50Var3 = (t50) eoVar.e;
                if (t50Var3.c != null && (t50Var3.e != iK3 || t50Var3.f != iK4)) {
                    t50Var3.e = iK3;
                    t50Var3.f = iK4;
                    PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt("ANIMATION_COORDINATE", iK3, iK4);
                    propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
                    ((ValueAnimator) t50Var3.c).setValues(propertyValuesHolderOfInt);
                }
                t50Var3.b(j5);
                if (this.f) {
                    float f2 = this.e;
                    Animator animator = t50Var3.c;
                    if (animator != null) {
                        long j6 = (long) (f2 * t50Var3.a);
                        if (((ValueAnimator) animator).getValues() != null && ((ValueAnimator) t50Var3.c).getValues().length > 0) {
                            ((ValueAnimator) t50Var3.c).setCurrentPlayTime(j6);
                        }
                    }
                } else {
                    t50Var3.c();
                }
                this.c = t50Var3;
                break;
            case 5:
                int i11 = ak1Var.j;
                int i12 = ak1Var.i;
                int i13 = ak1Var.a;
                int i14 = ak1Var.g;
                long j7 = ak1Var.p;
                if (((b01) eoVar.f) == null) {
                    b01 b01Var = new b01((bk1) eoVar.k);
                    b01Var.h = new c01();
                    eoVar.f = b01Var;
                }
                b01 b01Var2 = (b01) eoVar.f;
                if (b01Var2.c != null && (b01Var2.e != i12 || b01Var2.f != i11 || b01Var2.i != i13 || b01Var2.j != i14)) {
                    b01Var2.e = i12;
                    b01Var2.f = i11;
                    b01Var2.i = i13;
                    b01Var2.j = i14;
                    PropertyValuesHolder propertyValuesHolderE = b01Var2.e(false);
                    PropertyValuesHolder propertyValuesHolderE2 = b01Var2.e(true);
                    PropertyValuesHolder propertyValuesHolderG = b01Var2.g(false);
                    PropertyValuesHolder propertyValuesHolderG2 = b01Var2.g(true);
                    PropertyValuesHolder propertyValuesHolderOfInt2 = PropertyValuesHolder.ofInt("ANIMATION_STROKE", 0, b01Var2.i);
                    propertyValuesHolderOfInt2.setEvaluator(new IntEvaluator());
                    PropertyValuesHolder propertyValuesHolderOfInt3 = PropertyValuesHolder.ofInt("ANIMATION_STROKE_REVERSE", b01Var2.i, 0);
                    propertyValuesHolderOfInt3.setEvaluator(new IntEvaluator());
                    ((ValueAnimator) b01Var2.c).setValues(propertyValuesHolderE, propertyValuesHolderE2, propertyValuesHolderG, propertyValuesHolderG2, propertyValuesHolderOfInt2, propertyValuesHolderOfInt3);
                }
                b01Var2.b(j7);
                if (this.f) {
                    b01Var2.f(this.e);
                } else {
                    b01Var2.c();
                }
                this.c = b01Var2;
                break;
            case 6:
                boolean z4 = ak1Var.k;
                int i15 = z4 ? ak1Var.r : ak1Var.t;
                int i16 = z4 ? ak1Var.s : ak1Var.r;
                int iK5 = um1.k(ak1Var, i15);
                int iK6 = um1.k(ak1Var, i16);
                boolean z5 = i16 > i15;
                int i17 = ak1Var.a;
                long j8 = ak1Var.p;
                if (((ez3) eoVar.g) == null) {
                    ez3 ez3Var = new ez3((bk1) eoVar.k);
                    ez3Var.i = new fz3();
                    eoVar.g = ez3Var;
                }
                ez3 ez3Var2 = (ez3) eoVar.g;
                if (ez3Var2.d != iK5 || ez3Var2.e != iK6 || ez3Var2.f != i17 || ez3Var2.g != z5) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
                    ez3Var2.c = animatorSet2;
                    ez3Var2.d = iK5;
                    ez3Var2.e = iK6;
                    ez3Var2.f = i17;
                    ez3Var2.g = z5;
                    int i18 = i17 * 2;
                    fz3 fz3Var = ez3Var2.i;
                    fz3Var.a = iK5 - i17;
                    fz3Var.b = iK5 + i17;
                    fz3Var.c = i18;
                    ru ruVarD2 = ez3Var2.d(z5);
                    double d = ez3Var2.a;
                    long j9 = (long) (0.8d * d);
                    long j10 = (long) (d * 0.2d);
                    long j11 = (long) (d * 0.5d);
                    ValueAnimator valueAnimatorE = ez3Var2.e(ruVarD2.b, ruVarD2.c, j9, false, ez3Var2.i);
                    ValueAnimator valueAnimatorE2 = ez3Var2.e(ruVarD2.d, ruVarD2.e, j9, true, ez3Var2.i);
                    valueAnimatorE2.setStartDelay(j10);
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i18, i17);
                    valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                    valueAnimatorOfInt.setDuration(j11);
                    valueAnimatorOfInt.addUpdateListener(new fv(14, ez3Var2));
                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i17, i18);
                    valueAnimatorOfInt2.setInterpolator(new AccelerateDecelerateInterpolator());
                    valueAnimatorOfInt2.setDuration(j11);
                    valueAnimatorOfInt2.addUpdateListener(new fv(14, ez3Var2));
                    valueAnimatorOfInt2.setStartDelay(j11);
                    ((AnimatorSet) ez3Var2.c).playTogether(valueAnimatorE, valueAnimatorE2, valueAnimatorOfInt, valueAnimatorOfInt2);
                }
                ez3Var2.b(j8);
                if (this.f) {
                    ez3Var2.g(this.e);
                } else {
                    ez3Var2.c();
                }
                this.c = ez3Var2;
                break;
            case 7:
                boolean z6 = ak1Var.k;
                int i19 = z6 ? ak1Var.r : ak1Var.t;
                int i20 = z6 ? ak1Var.s : ak1Var.r;
                int iK7 = um1.k(ak1Var, i19);
                int iK8 = um1.k(ak1Var, i20);
                int i21 = ak1Var.d;
                int i22 = ak1Var.c;
                if (ak1Var.b() != hl2.a) {
                    i21 = i22;
                }
                int i23 = ak1Var.a;
                int i24 = (i23 * 3) + i21;
                int i25 = i21 + i23;
                long j12 = ak1Var.p;
                if (((lr0) eoVar.h) == null) {
                    lr0 lr0Var2 = new lr0((bk1) eoVar.k);
                    lr0Var2.i = new mr0();
                    eoVar.h = lr0Var2;
                }
                lr0 lr0Var3 = (lr0) eoVar.h;
                lr0Var3.b(j12);
                if (lr0Var3.d == iK7 && lr0Var3.e == iK8 && lr0Var3.f == i24 && lr0Var3.g == i25 && lr0Var3.h == i23) {
                    lr0Var = lr0Var3;
                } else {
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    animatorSet3.setInterpolator(new AccelerateDecelerateInterpolator());
                    lr0Var3.c = animatorSet3;
                    lr0Var3.d = iK7;
                    lr0Var3.e = iK8;
                    lr0Var3.f = i24;
                    lr0Var3.g = i25;
                    lr0Var3.h = i23;
                    int i26 = (int) (((double) i23) / 1.5d);
                    long j13 = lr0Var3.a;
                    long j14 = j13 / 2;
                    ValueAnimator valueAnimatorD = lr0Var3.d(iK7, iK8, j13, 1);
                    lr0Var = lr0Var3;
                    ((AnimatorSet) lr0Var.c).play(lr0Var.d(i24, i25, j14, 2)).with(lr0Var.d(i23, i26, j14, 3)).with(valueAnimatorD).before(lr0Var.d(i25, i24, j14, 2)).before(lr0Var.d(i26, i23, j14, 3));
                }
                if (this.f) {
                    float f3 = this.e;
                    Animator animator2 = lr0Var.c;
                    if (animator2 != null) {
                        long j15 = (long) (f3 * lr0Var.a);
                        ArrayList<Animator> childAnimations = ((AnimatorSet) animator2).getChildAnimations();
                        int size = childAnimations.size();
                        int i27 = 0;
                        boolean z7 = false;
                        while (i27 < size) {
                            Animator animator3 = childAnimations.get(i27);
                            i27++;
                            ValueAnimator valueAnimator = (ValueAnimator) animator3;
                            long duration = valueAnimator.getDuration();
                            long j16 = z7 ? j15 - duration : j15;
                            if (j16 >= 0) {
                                if (j16 >= duration) {
                                    j16 = duration;
                                }
                                if (valueAnimator.getValues() != null && valueAnimator.getValues().length > 0) {
                                    valueAnimator.setCurrentPlayTime(j16);
                                }
                                if (!z7 && duration >= lr0Var.a) {
                                    z7 = true;
                                }
                            }
                        }
                    }
                } else {
                    lr0Var.c();
                }
                this.c = lr0Var;
                break;
            case 8:
                boolean z8 = ak1Var.k;
                int i28 = z8 ? ak1Var.r : ak1Var.t;
                int i29 = z8 ? ak1Var.s : ak1Var.r;
                int iK9 = um1.k(ak1Var, i28);
                int iK10 = um1.k(ak1Var, i29);
                long j17 = ak1Var.p;
                if (((t50) eoVar.i) == null) {
                    t50 t50Var4 = new t50((bk1) eoVar.k, 2);
                    t50Var4.e = -1;
                    t50Var4.f = -1;
                    t50Var4.g = new fv3();
                    eoVar.i = t50Var4;
                }
                t50 t50Var5 = (t50) eoVar.i;
                if (t50Var5.c != null && (t50Var5.e != iK9 || t50Var5.f != iK10)) {
                    t50Var5.e = iK9;
                    t50Var5.f = iK10;
                    PropertyValuesHolder propertyValuesHolderOfInt4 = PropertyValuesHolder.ofInt("ANIMATION_COORDINATE", iK9, iK10);
                    propertyValuesHolderOfInt4.setEvaluator(new IntEvaluator());
                    PropertyValuesHolder propertyValuesHolderOfInt5 = PropertyValuesHolder.ofInt("ANIMATION_COORDINATE_REVERSE", iK10, iK9);
                    propertyValuesHolderOfInt5.setEvaluator(new IntEvaluator());
                    ((ValueAnimator) t50Var5.c).setValues(propertyValuesHolderOfInt4, propertyValuesHolderOfInt5);
                }
                t50Var5.b(j17);
                if (this.f) {
                    float f4 = this.e;
                    Animator animator4 = t50Var5.c;
                    if (animator4 != null) {
                        long j18 = (long) (f4 * t50Var5.a);
                        if (((ValueAnimator) animator4).getValues() != null && ((ValueAnimator) t50Var5.c).getValues().length > 0) {
                            ((ValueAnimator) t50Var5.c).setCurrentPlayTime(j18);
                        }
                    }
                } else {
                    t50Var5.c();
                }
                this.c = t50Var5;
                break;
            case 9:
                int i30 = ak1Var.j;
                int i31 = ak1Var.i;
                int i32 = ak1Var.a;
                float f5 = ak1Var.h;
                long j19 = ak1Var.p;
                if (((dd3) eoVar.j) == null) {
                    eoVar.j = new dd3((bk1) eoVar.k);
                }
                dd3 dd3Var = (dd3) eoVar.j;
                dd3Var.h(i31, i30, i32, f5);
                dd3Var.b(j19);
                if (this.f) {
                    dd3Var.f(this.e);
                } else {
                    dd3Var.c();
                }
                this.c = dd3Var;
                break;
        }
    }
}
