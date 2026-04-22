package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yz3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ sz3 b;
    public final /* synthetic */ ValueAnimator c;

    public /* synthetic */ yz3(sz3 sz3Var, ValueAnimator valueAnimator, int i) {
        this.a = i;
        this.b = sz3Var;
        this.c = valueAnimator;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        ValueAnimator valueAnimator2 = this.c;
        sz3 sz3Var = this.b;
        switch (i) {
            case 0:
                valueAnimator.getClass();
                Object animatedValue = valueAnimator2.getAnimatedValue();
                animatedValue.getClass();
                sz3Var.b = ((Float) animatedValue).floatValue();
                sz3Var.b().invalidate();
                break;
            default:
                valueAnimator.getClass();
                Object animatedValue2 = valueAnimator2.getAnimatedValue();
                animatedValue2.getClass();
                sz3Var.b = ((Float) animatedValue2).floatValue();
                sz3Var.b().invalidate();
                break;
        }
    }
}
