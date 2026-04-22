package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f20 extends m30 {
    public final /* synthetic */ int F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f20(int i) {
        super(0);
        this.F = i;
        switch (i) {
            case 2:
                super(0);
                setAlpha(153);
                g(0.0f);
                break;
            case 3:
            case 5:
            default:
                g(0.0f);
                break;
            case 4:
                super(0);
                g(0.0f);
                break;
            case 6:
                super(0);
                g(0.0f);
                break;
        }
    }

    @Override // defpackage.aq3
    public final ValueAnimator d() {
        int i = this.F;
        zp3 zp3Var = aq3.A;
        yp3 yp3Var = aq3.z;
        switch (i) {
            case 0:
                Float fValueOf = Float.valueOf(0.0f);
                float[] fArr = {0.0f, 0.5f, 1.0f};
                u13 u13Var = new u13(this);
                u13Var.d(fArr, yp3Var, new Float[]{fValueOf, Float.valueOf(1.0f), fValueOf});
                u13Var.a = 2000L;
                u13Var.c(fArr);
                return u13Var.a();
            case 1:
                Float fValueOf2 = Float.valueOf(0.0f);
                float[] fArr2 = {0.0f, 0.5f, 1.0f};
                u13 u13Var2 = new u13(this);
                u13Var2.d(fArr2, yp3Var, new Float[]{fValueOf2, Float.valueOf(1.0f), fValueOf2});
                u13Var2.a = 1200L;
                u13Var2.c(fArr2);
                return u13Var2.a();
            case 2:
                Float fValueOf3 = Float.valueOf(0.0f);
                float[] fArr3 = {0.0f, 0.5f, 1.0f};
                u13 u13Var3 = new u13(this);
                u13Var3.d(fArr3, yp3Var, new Float[]{fValueOf3, Float.valueOf(1.0f), fValueOf3});
                u13Var3.a = 2000L;
                u13Var3.c(fArr3);
                return u13Var3.a();
            case 3:
                float[] fArr4 = {0.0f, 0.39f, 0.4f, 1.0f};
                u13 u13Var4 = new u13(this);
                u13Var4.e(fArr4, zp3Var, new Integer[]{0, 0, 255, 0});
                u13Var4.a = 1200L;
                u13Var4.c(fArr4);
                return u13Var4.a();
            case 4:
                float[] fArr5 = {0.0f, 1.0f};
                u13 u13Var5 = new u13(this);
                u13Var5.d(fArr5, yp3Var, new Float[]{Float.valueOf(0.0f), Float.valueOf(1.0f)});
                u13Var5.e(fArr5, zp3Var, new Integer[]{255, 0});
                u13Var5.a = 1000L;
                u13Var5.c(fArr5);
                return u13Var5.a();
            case 5:
                float[] fArr6 = {0.0f, 0.5f, 1.0f};
                u13 u13Var6 = new u13(this);
                u13Var6.e(fArr6, aq3.t, new Integer[]{0, -180, -180});
                u13Var6.e(fArr6, aq3.v, new Integer[]{0, 0, -180});
                u13Var6.a = 1200L;
                u13Var6.c(fArr6);
                return u13Var6.a();
            default:
                Float fValueOf4 = Float.valueOf(0.0f);
                float[] fArr7 = {0.0f, 0.4f, 0.8f, 1.0f};
                u13 u13Var7 = new u13(this);
                u13Var7.d(fArr7, yp3Var, new Float[]{fValueOf4, Float.valueOf(1.0f), fValueOf4, fValueOf4});
                u13Var7.a = 1400L;
                u13Var7.c(fArr7);
                return u13Var7.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f20(int i, boolean z) {
        super(0);
        this.F = i;
    }
}
