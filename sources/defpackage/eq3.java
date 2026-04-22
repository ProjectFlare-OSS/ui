package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class eq3 extends aq3 {
    public final aq3[] B;
    public int C;

    public eq3() {
        aq3[] aq3VarArrL = l();
        this.B = aq3VarArrL;
        for (aq3 aq3Var : aq3VarArrL) {
            aq3Var.setCallback(this);
        }
        k(this.B);
    }

    @Override // defpackage.aq3
    public final void b(Canvas canvas) {
    }

    @Override // defpackage.aq3
    public final int c() {
        return this.C;
    }

    @Override // defpackage.aq3
    public ValueAnimator d() {
        return null;
    }

    @Override // defpackage.aq3, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        h(canvas);
    }

    @Override // defpackage.aq3
    public final void e(int i) {
        this.C = i;
        for (int i2 = 0; i2 < j(); i2++) {
            i(i2).e(i);
        }
    }

    public void h(Canvas canvas) {
        aq3[] aq3VarArr = this.B;
        if (aq3VarArr != null) {
            for (aq3 aq3Var : aq3VarArr) {
                int iSave = canvas.save();
                aq3Var.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
    }

    public final aq3 i(int i) {
        aq3[] aq3VarArr = this.B;
        if (aq3VarArr == null) {
            return null;
        }
        return aq3VarArr[i];
    }

    @Override // defpackage.aq3, android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return w22.r(this.B) || super.isRunning();
    }

    public final int j() {
        aq3[] aq3VarArr = this.B;
        if (aq3VarArr == null) {
            return 0;
        }
        return aq3VarArr.length;
    }

    public void k(aq3... aq3VarArr) {
    }

    public abstract aq3[] l();

    @Override // defpackage.aq3, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        for (aq3 aq3Var : this.B) {
            aq3Var.setBounds(rect);
        }
    }

    @Override // defpackage.aq3, android.graphics.drawable.Animatable
    public final void start() {
        super.start();
        for (aq3 aq3Var : this.B) {
            aq3Var.start();
        }
    }

    @Override // defpackage.aq3, android.graphics.drawable.Animatable
    public final void stop() {
        super.stop();
        for (aq3 aq3Var : this.B) {
            aq3Var.stop();
        }
    }
}
