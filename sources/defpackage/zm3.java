package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zm3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ValueAnimator b;
    public final /* synthetic */ an3 c;

    public /* synthetic */ zm3(ValueAnimator valueAnimator, an3 an3Var, int i) {
        this.a = i;
        this.b = valueAnimator;
        this.c = an3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        an3 an3Var = this.c;
        ValueAnimator valueAnimator2 = this.b;
        switch (i) {
            case 0:
                valueAnimator.getClass();
                Object animatedValue = valueAnimator2.getAnimatedValue();
                animatedValue.getClass();
                float fFloatValue = ((Float) animatedValue).floatValue();
                an3Var.b().setScaleX(fFloatValue);
                an3Var.b().setScaleY(fFloatValue);
                break;
            default:
                valueAnimator.getClass();
                Object animatedValue2 = valueAnimator2.getAnimatedValue();
                animatedValue2.getClass();
                float fFloatValue2 = ((Float) animatedValue2).floatValue();
                an3Var.b().setScaleX(fFloatValue2);
                an3Var.b().setScaleY(fFloatValue2);
                break;
        }
    }
}
