package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class be3 extends yd3 {
    public final /* synthetic */ int b;

    public /* synthetic */ be3(int i) {
        this.b = i;
    }

    @Override // defpackage.yd3
    public final void a(PanelCustom panelCustom) {
        switch (this.b) {
            case 0:
                panelCustom.setTranslationX(0.0f);
                panelCustom.setTranslationY(0.0f);
                panelCustom.setAlpha(1.0f);
                break;
            case 1:
                panelCustom.setTranslationX(0.0f);
                panelCustom.setTranslationY(0.0f);
                panelCustom.setAlpha(1.0f);
                break;
            case 2:
                panelCustom.setTranslationX(0.0f);
                panelCustom.setTranslationY(0.0f);
                panelCustom.setScaleX(1.0f);
                panelCustom.setScaleY(1.0f);
                break;
            default:
                panelCustom.setTranslationX(0.0f);
                panelCustom.setTranslationY(0.0f);
                panelCustom.setScaleX(1.0f);
                panelCustom.setScaleY(1.0f);
                break;
        }
    }

    @Override // defpackage.yd3
    public final yd3 b() {
        switch (this.b) {
            case 0:
                return new be3(0);
            case 1:
                return new be3(1);
            case 2:
                return new be3(2);
            default:
                return new be3(3);
        }
    }

    @Override // defpackage.yd3
    public final void c(View view, vd3 vd3Var) {
        int i = this.b;
        wd3 wd3Var = wd3.a;
        view.getClass();
        switch (i) {
            case 0:
                float f = vd3Var.a;
                int iOrdinal = vd3Var.c.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    view.setTranslationX(f);
                    view.setTranslationY(0.0f);
                } else if (iOrdinal == 2 || iOrdinal == 3) {
                    view.setTranslationX(0.0f);
                    view.setTranslationY(f);
                } else {
                    ki4.a();
                }
                if (vd3Var.d == wd3Var) {
                    view.setAlpha(0.0f);
                }
                break;
            case 1:
                float f2 = vd3Var.a;
                int iOrdinal2 = vd3Var.c.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                    view.setTranslationX(f2);
                    view.setTranslationY(0.0f);
                } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
                    view.setTranslationX(0.0f);
                    view.setTranslationY(f2);
                } else {
                    ki4.a();
                }
                if (vd3Var.d == wd3Var) {
                    view.setAlpha(0.0f);
                }
                break;
            case 2:
                wd3 wd3Var2 = vd3Var.d;
                float f3 = vd3Var.a;
                int iOrdinal3 = vd3Var.c.ordinal();
                if (iOrdinal3 == 0 || iOrdinal3 == 1) {
                    view.setTranslationX(f3);
                    view.setTranslationY(0.0f);
                } else if (iOrdinal3 == 2 || iOrdinal3 == 3) {
                    view.setTranslationX(0.0f);
                    view.setTranslationY(f3);
                } else {
                    ki4.a();
                }
                if (wd3Var2 == wd3Var) {
                    view.setScaleX(0.5f);
                }
                if (wd3Var2 == wd3Var) {
                    view.setScaleY(0.5f);
                }
                break;
            default:
                wd3 wd3Var3 = vd3Var.d;
                float f4 = vd3Var.a;
                int iOrdinal4 = vd3Var.c.ordinal();
                if (iOrdinal4 == 0 || iOrdinal4 == 1) {
                    view.setTranslationX(f4);
                    view.setTranslationY(0.0f);
                } else if (iOrdinal4 == 2 || iOrdinal4 == 3) {
                    view.setTranslationX(0.0f);
                    view.setTranslationY(f4);
                } else {
                    ki4.a();
                }
                if (wd3Var3 == wd3Var) {
                    view.setScaleX(0.5f);
                }
                if (wd3Var3 == wd3Var) {
                    view.setScaleY(0.5f);
                }
                break;
        }
    }

    @Override // defpackage.yd3
    public final void d(final View view, final vd3 vd3Var, Animator.AnimatorListener animatorListener) {
        TimeInterpolator decelerateInterpolator;
        TimeInterpolator overshootInterpolator;
        int i = this.b;
        wd3 wd3Var = wd3.a;
        final int i2 = 1;
        final int i3 = 2;
        view.getClass();
        vd3Var.getClass();
        switch (i) {
            case 0:
                ValueAnimator valueAnimator = this.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                }
                ValueAnimator valueAnimator2 = this.a;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                }
                ValueAnimator valueAnimator3 = this.a;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                this.a = null;
                TimeInterpolator overshootInterpolator2 = vd3Var.d == wd3Var ? new OvershootInterpolator(1.5f) : new AccelerateInterpolator(1.4f);
                final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(450L);
                valueAnimatorOfFloat.setInterpolator(overshootInterpolator2);
                final int i4 = 0;
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zd3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                        float fPow;
                        float fPow2;
                        int i5 = i4;
                        View view2 = view;
                        vd3 vd3Var2 = vd3Var;
                        ValueAnimator valueAnimator5 = valueAnimatorOfFloat;
                        switch (i5) {
                            case 0:
                                valueAnimator4.getClass();
                                float animatedFraction = valueAnimator5.getAnimatedFraction();
                                float f = vd3Var2.a;
                                float fD = nm4.d(vd3Var2.b, f, animatedFraction, f);
                                int iOrdinal = vd3Var2.c.ordinal();
                                if (iOrdinal == 0 || iOrdinal == 1) {
                                    view2.setTranslationX(fD);
                                } else if (iOrdinal == 2 || iOrdinal == 3) {
                                    view2.setTranslationY(fD);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal2 = vd3Var2.d.ordinal();
                                if (iOrdinal2 != 0) {
                                    if (iOrdinal2 != 1) {
                                        ki4.a();
                                    } else {
                                        animatedFraction = 1.0f - animatedFraction;
                                    }
                                }
                                view2.setAlpha(animatedFraction);
                                break;
                            case 1:
                                valueAnimator4.getClass();
                                float animatedFraction2 = valueAnimator5.getAnimatedFraction();
                                float f2 = vd3Var2.a;
                                float fD2 = nm4.d(vd3Var2.b, f2, animatedFraction2, f2);
                                int iOrdinal3 = vd3Var2.c.ordinal();
                                if (iOrdinal3 == 0 || iOrdinal3 == 1) {
                                    view2.setTranslationX(fD2);
                                } else if (iOrdinal3 == 2 || iOrdinal3 == 3) {
                                    view2.setTranslationY(fD2);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal4 = vd3Var2.d.ordinal();
                                if (iOrdinal4 != 0) {
                                    if (iOrdinal4 != 1) {
                                        ki4.a();
                                    } else {
                                        animatedFraction2 = 1.0f - animatedFraction2;
                                    }
                                }
                                view2.setAlpha(animatedFraction2);
                                break;
                            case 2:
                                valueAnimator4.getClass();
                                float animatedFraction3 = valueAnimator5.getAnimatedFraction();
                                float f3 = vd3Var2.a;
                                float fD3 = nm4.d(vd3Var2.b, f3, animatedFraction3, f3);
                                int iOrdinal5 = vd3Var2.c.ordinal();
                                if (iOrdinal5 == 0 || iOrdinal5 == 1) {
                                    view2.setTranslationX(fD3);
                                } else if (iOrdinal5 == 2 || iOrdinal5 == 3) {
                                    view2.setTranslationY(fD3);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal6 = vd3Var2.d.ordinal();
                                if (iOrdinal6 == 0) {
                                    fPow = (((float) Math.pow(animatedFraction3, 3.0d)) * 0.5f) + 0.5f;
                                } else if (iOrdinal6 != 1) {
                                    ki4.a();
                                } else {
                                    fPow = 1.0f - (0.5f * ((float) Math.sqrt(animatedFraction3)));
                                }
                                view2.setScaleX(fPow);
                                view2.setScaleY(fPow);
                                break;
                            default:
                                valueAnimator4.getClass();
                                float animatedFraction4 = valueAnimator5.getAnimatedFraction();
                                float f4 = vd3Var2.a;
                                float fD4 = nm4.d(vd3Var2.b, f4, animatedFraction4, f4);
                                int iOrdinal7 = vd3Var2.c.ordinal();
                                if (iOrdinal7 == 0 || iOrdinal7 == 1) {
                                    view2.setTranslationX(fD4);
                                } else if (iOrdinal7 == 2 || iOrdinal7 == 3) {
                                    view2.setTranslationY(fD4);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal8 = vd3Var2.d.ordinal();
                                if (iOrdinal8 == 0) {
                                    fPow2 = (((float) Math.pow(animatedFraction4, 3.0d)) * 0.5f) + 0.5f;
                                } else if (iOrdinal8 != 1) {
                                    ki4.a();
                                } else {
                                    fPow2 = 1.0f - (0.5f * ((float) Math.sqrt(animatedFraction4)));
                                }
                                view2.setScaleX(fPow2);
                                view2.setScaleY(fPow2);
                                break;
                        }
                    }
                });
                valueAnimatorOfFloat.addListener(new ae3(animatorListener, 0));
                valueAnimatorOfFloat.start();
                this.a = valueAnimatorOfFloat;
                break;
            case 1:
                ValueAnimator valueAnimator4 = this.a;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllUpdateListeners();
                }
                ValueAnimator valueAnimator5 = this.a;
                if (valueAnimator5 != null) {
                    valueAnimator5.removeAllListeners();
                }
                ValueAnimator valueAnimator6 = this.a;
                if (valueAnimator6 != null) {
                    valueAnimator6.cancel();
                }
                this.a = null;
                TimeInterpolator decelerateInterpolator2 = vd3Var.d == wd3Var ? new DecelerateInterpolator(4.0f) : new AccelerateInterpolator(2.0f);
                final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(300L);
                valueAnimatorOfFloat2.setInterpolator(decelerateInterpolator2);
                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zd3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                        float fPow;
                        float fPow2;
                        int i5 = i2;
                        View view2 = view;
                        vd3 vd3Var2 = vd3Var;
                        ValueAnimator valueAnimator52 = valueAnimatorOfFloat2;
                        switch (i5) {
                            case 0:
                                valueAnimator42.getClass();
                                float animatedFraction = valueAnimator52.getAnimatedFraction();
                                float f = vd3Var2.a;
                                float fD = nm4.d(vd3Var2.b, f, animatedFraction, f);
                                int iOrdinal = vd3Var2.c.ordinal();
                                if (iOrdinal == 0 || iOrdinal == 1) {
                                    view2.setTranslationX(fD);
                                } else if (iOrdinal == 2 || iOrdinal == 3) {
                                    view2.setTranslationY(fD);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal2 = vd3Var2.d.ordinal();
                                if (iOrdinal2 != 0) {
                                    if (iOrdinal2 != 1) {
                                        ki4.a();
                                    } else {
                                        animatedFraction = 1.0f - animatedFraction;
                                    }
                                }
                                view2.setAlpha(animatedFraction);
                                break;
                            case 1:
                                valueAnimator42.getClass();
                                float animatedFraction2 = valueAnimator52.getAnimatedFraction();
                                float f2 = vd3Var2.a;
                                float fD2 = nm4.d(vd3Var2.b, f2, animatedFraction2, f2);
                                int iOrdinal3 = vd3Var2.c.ordinal();
                                if (iOrdinal3 == 0 || iOrdinal3 == 1) {
                                    view2.setTranslationX(fD2);
                                } else if (iOrdinal3 == 2 || iOrdinal3 == 3) {
                                    view2.setTranslationY(fD2);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal4 = vd3Var2.d.ordinal();
                                if (iOrdinal4 != 0) {
                                    if (iOrdinal4 != 1) {
                                        ki4.a();
                                    } else {
                                        animatedFraction2 = 1.0f - animatedFraction2;
                                    }
                                }
                                view2.setAlpha(animatedFraction2);
                                break;
                            case 2:
                                valueAnimator42.getClass();
                                float animatedFraction3 = valueAnimator52.getAnimatedFraction();
                                float f3 = vd3Var2.a;
                                float fD3 = nm4.d(vd3Var2.b, f3, animatedFraction3, f3);
                                int iOrdinal5 = vd3Var2.c.ordinal();
                                if (iOrdinal5 == 0 || iOrdinal5 == 1) {
                                    view2.setTranslationX(fD3);
                                } else if (iOrdinal5 == 2 || iOrdinal5 == 3) {
                                    view2.setTranslationY(fD3);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal6 = vd3Var2.d.ordinal();
                                if (iOrdinal6 == 0) {
                                    fPow = (((float) Math.pow(animatedFraction3, 3.0d)) * 0.5f) + 0.5f;
                                } else if (iOrdinal6 != 1) {
                                    ki4.a();
                                } else {
                                    fPow = 1.0f - (0.5f * ((float) Math.sqrt(animatedFraction3)));
                                }
                                view2.setScaleX(fPow);
                                view2.setScaleY(fPow);
                                break;
                            default:
                                valueAnimator42.getClass();
                                float animatedFraction4 = valueAnimator52.getAnimatedFraction();
                                float f4 = vd3Var2.a;
                                float fD4 = nm4.d(vd3Var2.b, f4, animatedFraction4, f4);
                                int iOrdinal7 = vd3Var2.c.ordinal();
                                if (iOrdinal7 == 0 || iOrdinal7 == 1) {
                                    view2.setTranslationX(fD4);
                                } else if (iOrdinal7 == 2 || iOrdinal7 == 3) {
                                    view2.setTranslationY(fD4);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal8 = vd3Var2.d.ordinal();
                                if (iOrdinal8 == 0) {
                                    fPow2 = (((float) Math.pow(animatedFraction4, 3.0d)) * 0.5f) + 0.5f;
                                } else if (iOrdinal8 != 1) {
                                    ki4.a();
                                } else {
                                    fPow2 = 1.0f - (0.5f * ((float) Math.sqrt(animatedFraction4)));
                                }
                                view2.setScaleX(fPow2);
                                view2.setScaleY(fPow2);
                                break;
                        }
                    }
                });
                valueAnimatorOfFloat2.addListener(new ae3(animatorListener, 1));
                valueAnimatorOfFloat2.start();
                this.a = valueAnimatorOfFloat2;
                break;
            case 2:
                ValueAnimator valueAnimator7 = this.a;
                if (valueAnimator7 != null) {
                    valueAnimator7.removeAllUpdateListeners();
                }
                ValueAnimator valueAnimator8 = this.a;
                if (valueAnimator8 != null) {
                    valueAnimator8.removeAllListeners();
                }
                ValueAnimator valueAnimator9 = this.a;
                if (valueAnimator9 != null) {
                    valueAnimator9.cancel();
                }
                this.a = null;
                int iOrdinal = vd3Var.d.ordinal();
                if (iOrdinal == 0) {
                    decelerateInterpolator = new DecelerateInterpolator(3.0f);
                } else if (iOrdinal != 1) {
                    ki4.a();
                } else {
                    decelerateInterpolator = new AccelerateInterpolator(3.0f);
                }
                final ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat3.setDuration(600L);
                valueAnimatorOfFloat3.setInterpolator(decelerateInterpolator);
                valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zd3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                        float fPow;
                        float fPow2;
                        int i5 = i3;
                        View view2 = view;
                        vd3 vd3Var2 = vd3Var;
                        ValueAnimator valueAnimator52 = valueAnimatorOfFloat3;
                        switch (i5) {
                            case 0:
                                valueAnimator42.getClass();
                                float animatedFraction = valueAnimator52.getAnimatedFraction();
                                float f = vd3Var2.a;
                                float fD = nm4.d(vd3Var2.b, f, animatedFraction, f);
                                int iOrdinal2 = vd3Var2.c.ordinal();
                                if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                                    view2.setTranslationX(fD);
                                } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
                                    view2.setTranslationY(fD);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal22 = vd3Var2.d.ordinal();
                                if (iOrdinal22 != 0) {
                                    if (iOrdinal22 != 1) {
                                        ki4.a();
                                    } else {
                                        animatedFraction = 1.0f - animatedFraction;
                                    }
                                }
                                view2.setAlpha(animatedFraction);
                                break;
                            case 1:
                                valueAnimator42.getClass();
                                float animatedFraction2 = valueAnimator52.getAnimatedFraction();
                                float f2 = vd3Var2.a;
                                float fD2 = nm4.d(vd3Var2.b, f2, animatedFraction2, f2);
                                int iOrdinal3 = vd3Var2.c.ordinal();
                                if (iOrdinal3 == 0 || iOrdinal3 == 1) {
                                    view2.setTranslationX(fD2);
                                } else if (iOrdinal3 == 2 || iOrdinal3 == 3) {
                                    view2.setTranslationY(fD2);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal4 = vd3Var2.d.ordinal();
                                if (iOrdinal4 != 0) {
                                    if (iOrdinal4 != 1) {
                                        ki4.a();
                                    } else {
                                        animatedFraction2 = 1.0f - animatedFraction2;
                                    }
                                }
                                view2.setAlpha(animatedFraction2);
                                break;
                            case 2:
                                valueAnimator42.getClass();
                                float animatedFraction3 = valueAnimator52.getAnimatedFraction();
                                float f3 = vd3Var2.a;
                                float fD3 = nm4.d(vd3Var2.b, f3, animatedFraction3, f3);
                                int iOrdinal5 = vd3Var2.c.ordinal();
                                if (iOrdinal5 == 0 || iOrdinal5 == 1) {
                                    view2.setTranslationX(fD3);
                                } else if (iOrdinal5 == 2 || iOrdinal5 == 3) {
                                    view2.setTranslationY(fD3);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal6 = vd3Var2.d.ordinal();
                                if (iOrdinal6 == 0) {
                                    fPow = (((float) Math.pow(animatedFraction3, 3.0d)) * 0.5f) + 0.5f;
                                } else if (iOrdinal6 != 1) {
                                    ki4.a();
                                } else {
                                    fPow = 1.0f - (0.5f * ((float) Math.sqrt(animatedFraction3)));
                                }
                                view2.setScaleX(fPow);
                                view2.setScaleY(fPow);
                                break;
                            default:
                                valueAnimator42.getClass();
                                float animatedFraction4 = valueAnimator52.getAnimatedFraction();
                                float f4 = vd3Var2.a;
                                float fD4 = nm4.d(vd3Var2.b, f4, animatedFraction4, f4);
                                int iOrdinal7 = vd3Var2.c.ordinal();
                                if (iOrdinal7 == 0 || iOrdinal7 == 1) {
                                    view2.setTranslationX(fD4);
                                } else if (iOrdinal7 == 2 || iOrdinal7 == 3) {
                                    view2.setTranslationY(fD4);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal8 = vd3Var2.d.ordinal();
                                if (iOrdinal8 == 0) {
                                    fPow2 = (((float) Math.pow(animatedFraction4, 3.0d)) * 0.5f) + 0.5f;
                                } else if (iOrdinal8 != 1) {
                                    ki4.a();
                                } else {
                                    fPow2 = 1.0f - (0.5f * ((float) Math.sqrt(animatedFraction4)));
                                }
                                view2.setScaleX(fPow2);
                                view2.setScaleY(fPow2);
                                break;
                        }
                    }
                });
                valueAnimatorOfFloat3.addListener(new ae3(animatorListener, 2));
                valueAnimatorOfFloat3.start();
                this.a = valueAnimatorOfFloat3;
                break;
            default:
                ValueAnimator valueAnimator10 = this.a;
                if (valueAnimator10 != null) {
                    valueAnimator10.removeAllUpdateListeners();
                }
                ValueAnimator valueAnimator11 = this.a;
                if (valueAnimator11 != null) {
                    valueAnimator11.removeAllListeners();
                }
                ValueAnimator valueAnimator12 = this.a;
                if (valueAnimator12 != null) {
                    valueAnimator12.cancel();
                }
                this.a = null;
                int iOrdinal2 = vd3Var.d.ordinal();
                if (iOrdinal2 == 0) {
                    overshootInterpolator = new OvershootInterpolator(0.7f);
                } else if (iOrdinal2 != 1) {
                    ki4.a();
                } else {
                    overshootInterpolator = new AccelerateInterpolator(2.0f);
                }
                final ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat4.setDuration(600L);
                valueAnimatorOfFloat4.setInterpolator(overshootInterpolator);
                final int i5 = 3;
                valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zd3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                        float fPow;
                        float fPow2;
                        int i52 = i5;
                        View view2 = view;
                        vd3 vd3Var2 = vd3Var;
                        ValueAnimator valueAnimator52 = valueAnimatorOfFloat4;
                        switch (i52) {
                            case 0:
                                valueAnimator42.getClass();
                                float animatedFraction = valueAnimator52.getAnimatedFraction();
                                float f = vd3Var2.a;
                                float fD = nm4.d(vd3Var2.b, f, animatedFraction, f);
                                int iOrdinal22 = vd3Var2.c.ordinal();
                                if (iOrdinal22 == 0 || iOrdinal22 == 1) {
                                    view2.setTranslationX(fD);
                                } else if (iOrdinal22 == 2 || iOrdinal22 == 3) {
                                    view2.setTranslationY(fD);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal222 = vd3Var2.d.ordinal();
                                if (iOrdinal222 != 0) {
                                    if (iOrdinal222 != 1) {
                                        ki4.a();
                                    } else {
                                        animatedFraction = 1.0f - animatedFraction;
                                    }
                                }
                                view2.setAlpha(animatedFraction);
                                break;
                            case 1:
                                valueAnimator42.getClass();
                                float animatedFraction2 = valueAnimator52.getAnimatedFraction();
                                float f2 = vd3Var2.a;
                                float fD2 = nm4.d(vd3Var2.b, f2, animatedFraction2, f2);
                                int iOrdinal3 = vd3Var2.c.ordinal();
                                if (iOrdinal3 == 0 || iOrdinal3 == 1) {
                                    view2.setTranslationX(fD2);
                                } else if (iOrdinal3 == 2 || iOrdinal3 == 3) {
                                    view2.setTranslationY(fD2);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal4 = vd3Var2.d.ordinal();
                                if (iOrdinal4 != 0) {
                                    if (iOrdinal4 != 1) {
                                        ki4.a();
                                    } else {
                                        animatedFraction2 = 1.0f - animatedFraction2;
                                    }
                                }
                                view2.setAlpha(animatedFraction2);
                                break;
                            case 2:
                                valueAnimator42.getClass();
                                float animatedFraction3 = valueAnimator52.getAnimatedFraction();
                                float f3 = vd3Var2.a;
                                float fD3 = nm4.d(vd3Var2.b, f3, animatedFraction3, f3);
                                int iOrdinal5 = vd3Var2.c.ordinal();
                                if (iOrdinal5 == 0 || iOrdinal5 == 1) {
                                    view2.setTranslationX(fD3);
                                } else if (iOrdinal5 == 2 || iOrdinal5 == 3) {
                                    view2.setTranslationY(fD3);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal6 = vd3Var2.d.ordinal();
                                if (iOrdinal6 == 0) {
                                    fPow = (((float) Math.pow(animatedFraction3, 3.0d)) * 0.5f) + 0.5f;
                                } else if (iOrdinal6 != 1) {
                                    ki4.a();
                                } else {
                                    fPow = 1.0f - (0.5f * ((float) Math.sqrt(animatedFraction3)));
                                }
                                view2.setScaleX(fPow);
                                view2.setScaleY(fPow);
                                break;
                            default:
                                valueAnimator42.getClass();
                                float animatedFraction4 = valueAnimator52.getAnimatedFraction();
                                float f4 = vd3Var2.a;
                                float fD4 = nm4.d(vd3Var2.b, f4, animatedFraction4, f4);
                                int iOrdinal7 = vd3Var2.c.ordinal();
                                if (iOrdinal7 == 0 || iOrdinal7 == 1) {
                                    view2.setTranslationX(fD4);
                                } else if (iOrdinal7 == 2 || iOrdinal7 == 3) {
                                    view2.setTranslationY(fD4);
                                } else {
                                    ki4.a();
                                }
                                int iOrdinal8 = vd3Var2.d.ordinal();
                                if (iOrdinal8 == 0) {
                                    fPow2 = (((float) Math.pow(animatedFraction4, 3.0d)) * 0.5f) + 0.5f;
                                } else if (iOrdinal8 != 1) {
                                    ki4.a();
                                } else {
                                    fPow2 = 1.0f - (0.5f * ((float) Math.sqrt(animatedFraction4)));
                                }
                                view2.setScaleX(fPow2);
                                view2.setScaleY(fPow2);
                                break;
                        }
                    }
                });
                valueAnimatorOfFloat4.addListener(new ae3(animatorListener, 3));
                valueAnimatorOfFloat4.start();
                this.a = valueAnimatorOfFloat4;
                break;
        }
    }
}
