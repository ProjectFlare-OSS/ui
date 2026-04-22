package defpackage;

import android.animation.ValueAnimator;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vm3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ValueAnimator b;
    public final /* synthetic */ ym3 c;
    public final /* synthetic */ float d;

    public /* synthetic */ vm3(ValueAnimator valueAnimator, ym3 ym3Var, float f, int i) {
        this.a = i;
        this.b = valueAnimator;
        this.c = ym3Var;
        this.d = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        float f = this.d;
        ym3 ym3Var = this.c;
        ValueAnimator valueAnimator2 = this.b;
        switch (i) {
            case 0:
                valueAnimator.getClass();
                Object animatedValue = valueAnimator2.getAnimatedValue();
                animatedValue.getClass();
                float fFloatValue = ((Float) animatedValue).floatValue();
                ym3Var.b().setThickness(fFloatValue);
                int i2 = (int) (f - fFloatValue);
                int iOrdinal = ym3Var.e.ordinal();
                if (iOrdinal == 0) {
                    SliderMaster sliderMasterB = ym3Var.b();
                    sliderMasterB.setPadding(sliderMasterB.getPaddingLeft(), sliderMasterB.getPaddingTop(), i2, sliderMasterB.getPaddingBottom());
                } else if (iOrdinal != 1) {
                    ki4.a();
                } else {
                    SliderMaster sliderMasterB2 = ym3Var.b();
                    sliderMasterB2.setPadding(i2, sliderMasterB2.getPaddingTop(), sliderMasterB2.getPaddingRight(), sliderMasterB2.getPaddingBottom());
                }
                break;
            default:
                valueAnimator.getClass();
                Object animatedValue2 = valueAnimator2.getAnimatedValue();
                animatedValue2.getClass();
                float fFloatValue2 = ((Float) animatedValue2).floatValue();
                ym3Var.b().setThickness(fFloatValue2);
                int i3 = (int) (f - fFloatValue2);
                int iOrdinal2 = ym3Var.e.ordinal();
                if (iOrdinal2 == 0) {
                    SliderMaster sliderMasterB3 = ym3Var.b();
                    sliderMasterB3.setPadding(sliderMasterB3.getPaddingLeft(), sliderMasterB3.getPaddingTop(), i3, sliderMasterB3.getPaddingBottom());
                } else if (iOrdinal2 != 1) {
                    ki4.a();
                } else {
                    SliderMaster sliderMasterB4 = ym3Var.b();
                    sliderMasterB4.setPadding(i3, sliderMasterB4.getPaddingTop(), sliderMasterB4.getPaddingRight(), sliderMasterB4.getPaddingBottom());
                }
                break;
        }
    }
}
