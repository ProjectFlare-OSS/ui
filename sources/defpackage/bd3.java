package defpackage;

import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class bd3 extends t50 {
    public int h;
    public float i;
    public final cd3 j;

    public bd3(bk1 bk1Var) {
        super(bk1Var);
        this.j = new cd3();
    }

    @Override // defpackage.t50, defpackage.xq
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final ValueAnimator a() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(350L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.addUpdateListener(new fv(7, this));
        return valueAnimator;
    }

    public PropertyValuesHolder g(boolean z) {
        String str;
        int i;
        int i2 = this.h;
        float f = this.i;
        if (z) {
            i = (int) (i2 * f);
            str = "ANIMATION_SCALE_REVERSE";
        } else {
            str = "ANIMATION_SCALE";
            i2 = (int) (i2 * f);
            i = i2;
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i2, i);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }

    public final void h(int i, int i2, int i3, float f) {
        if (this.c != null) {
            if (this.e == i && this.f == i2 && this.h == i3 && this.i == f) {
                return;
            }
            this.e = i;
            this.f = i2;
            this.h = i3;
            this.i = f;
            ((ValueAnimator) this.c).setValues(e(false), e(true), g(false), g(true));
        }
    }
}
