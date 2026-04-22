package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class wg4 extends xq {
    public int d;
    public int e;
    public int f;
    public boolean g;
    public final xg4 h;

    public wg4(bk1 bk1Var) {
        super(bk1Var);
        this.h = new xg4();
    }

    @Override // defpackage.xq
    public final Animator a() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        return animatorSet;
    }

    public final ru d(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.d;
        int i6 = this.f;
        if (z) {
            i = i5 + i6;
            int i7 = this.e;
            i2 = i7 + i6;
            i3 = i5 - i6;
            i4 = i7 - i6;
        } else {
            i = i5 - i6;
            int i8 = this.e;
            i2 = i8 - i6;
            i3 = i5 + i6;
            i4 = i8 + i6;
        }
        return new ru(i, i2, i3, i4);
    }

    public final ValueAnimator e(int i, int i2, long j, boolean z, xg4 xg4Var) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new vg4(this, xg4Var, z));
        return valueAnimatorOfInt;
    }

    public wg4 f(float f) {
        Animator animator = this.c;
        if (animator != null) {
            long j = (long) (f * this.a);
            ArrayList<Animator> childAnimations = ((AnimatorSet) animator).getChildAnimations();
            int size = childAnimations.size();
            int i = 0;
            while (i < size) {
                Animator animator2 = childAnimations.get(i);
                i++;
                ValueAnimator valueAnimator = (ValueAnimator) animator2;
                long duration = valueAnimator.getDuration();
                if (j <= duration) {
                    duration = j;
                }
                valueAnimator.setCurrentPlayTime(duration);
                j -= duration;
            }
        }
        return this;
    }
}
