package defpackage;

import android.animation.ValueAnimator;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ cn3 b;
    public final /* synthetic */ ValueAnimator c;

    public /* synthetic */ bn3(cn3 cn3Var, ValueAnimator valueAnimator, int i) {
        this.a = i;
        this.b = cn3Var;
        this.c = valueAnimator;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        ValueAnimator valueAnimator2 = this.c;
        cn3 cn3Var = this.b;
        switch (i) {
            case 0:
                valueAnimator.getClass();
                SliderMaster sliderMasterB = cn3Var.b();
                Object animatedValue = valueAnimator2.getAnimatedValue();
                animatedValue.getClass();
                sliderMasterB.setThickness(((Float) animatedValue).floatValue());
                break;
            default:
                valueAnimator.getClass();
                SliderMaster sliderMasterB2 = cn3Var.b();
                Object animatedValue2 = valueAnimator2.getAnimatedValue();
                animatedValue2.getClass();
                sliderMasterB2.setThickness(((Float) animatedValue2).floatValue());
                break;
        }
    }
}
