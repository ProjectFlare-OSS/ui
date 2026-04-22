package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yg0 extends m30 {
    public final /* synthetic */ int F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yg0(int i) {
        super(1);
        this.F = i;
    }

    @Override // defpackage.aq3
    public final ValueAnimator d() {
        int i = this.F;
        zp3 zp3Var = aq3.v;
        zp3 zp3Var2 = aq3.t;
        switch (i) {
            case 0:
                Float fValueOf = Float.valueOf(1.0f);
                float[] fArr = {0.0f, 0.35f, 0.7f, 1.0f};
                u13 u13Var = new u13(this);
                u13Var.d(fArr, aq3.z, new Float[]{fValueOf, Float.valueOf(0.0f), fValueOf, fValueOf});
                u13Var.a = 1300L;
                u13Var.c(fArr);
                return u13Var.a();
            case 1:
                float[] fArr2 = {0.0f, 0.1f, 0.25f, 0.75f, 0.9f, 1.0f};
                u13 u13Var2 = new u13(this);
                u13Var2.e(fArr2, aq3.A, new Integer[]{0, 0, 255, 255, 0, 0});
                u13Var2.e(fArr2, zp3Var2, new Integer[]{-180, -180, 0, 0, 0, 0});
                u13Var2.e(fArr2, zp3Var, new Integer[]{0, 0, 0, 0, 180, 180});
                u13Var2.a = 2400L;
                u13Var2.d = new LinearInterpolator();
                return u13Var2.a();
            case 2:
                float[] fArr3 = {0.0f, 0.5f, 1.0f};
                u13 u13Var3 = new u13(this);
                u13Var3.e(fArr3, zp3Var2, new Integer[]{0, -180, -180});
                u13Var3.e(fArr3, zp3Var, new Integer[]{0, 0, -180});
                u13Var3.a = 1200L;
                u13Var3.c(fArr3);
                return u13Var3.a();
            default:
                Float fValueOf2 = Float.valueOf(0.4f);
                float[] fArr4 = {0.0f, 0.2f, 0.4f, 1.0f};
                u13 u13Var4 = new u13(this);
                u13Var4.d(fArr4, aq3.y, new Float[]{fValueOf2, Float.valueOf(1.0f), fValueOf2, fValueOf2});
                u13Var4.a = 1200L;
                u13Var4.c(fArr4);
                return u13Var4.a();
        }
    }

    @Override // defpackage.aq3, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        switch (this.F) {
            case 2:
                Rect rectA = aq3.a(rect);
                f(rectA.left, rectA.top, rectA.right, rectA.bottom);
                break;
            default:
                super.onBoundsChange(rect);
                break;
        }
    }
}
