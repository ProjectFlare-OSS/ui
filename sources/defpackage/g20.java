package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g20 extends eq3 {
    public final /* synthetic */ int D;

    private final void m(aq3... aq3VarArr) {
    }

    @Override // defpackage.eq3, defpackage.aq3
    public ValueAnimator d() {
        switch (this.D) {
            case 0:
                u13 u13Var = new u13(this);
                u13Var.e(new float[]{0.0f, 1.0f}, aq3.u, new Integer[]{0, 360});
                u13Var.a = 2000L;
                u13Var.d = new LinearInterpolator();
                return u13Var.a();
            default:
                return super.d();
        }
    }

    @Override // defpackage.eq3
    public void h(Canvas canvas) {
        switch (this.D) {
            case 3:
                Rect rectA = aq3.a(getBounds());
                for (int i = 0; i < j(); i++) {
                    int iSave = canvas.save();
                    canvas.rotate((i * 90) + 45, rectA.centerX(), rectA.centerY());
                    i(i).draw(canvas);
                    canvas.restoreToCount(iSave);
                }
                break;
            default:
                super.h(canvas);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.eq3
    public void k(aq3... aq3VarArr) {
        int i = 0;
        switch (this.D) {
            case 0:
                aq3VarArr[1].f = 1000;
                break;
            case 2:
                aq3VarArr[1].f = 1000;
                break;
            case 4:
                while (i < aq3VarArr.length) {
                    aq3 aq3Var = aq3VarArr[i];
                    i++;
                    aq3Var.f = i * 200;
                }
                break;
            case 5:
                while (i < aq3VarArr.length) {
                    aq3 aq3Var2 = aq3VarArr[i];
                    i++;
                    aq3Var2.f = i * 200;
                }
                break;
            case 6:
                aq3VarArr[1].f = 160;
                aq3VarArr[2].f = 320;
                break;
        }
    }

    @Override // defpackage.eq3
    public final aq3[] l() {
        switch (this.D) {
            case 0:
                return new aq3[]{new f20(0), new f20(0)};
            case 1:
                int[] iArr = {200, 300, 400, 100, 200, 300, 0, 100, 200};
                yg0[] yg0VarArr = new yg0[9];
                for (int i = 0; i < 9; i++) {
                    yg0 yg0Var = new yg0(0);
                    yg0VarArr[i] = yg0Var;
                    yg0Var.f = iArr[i];
                }
                return yg0VarArr;
            case 2:
                return new aq3[]{new f20(2), new f20(2)};
            case 3:
                yg0[] yg0VarArr2 = new yg0[4];
                for (int i2 = 0; i2 < 4; i2++) {
                    yg0 yg0Var2 = new yg0(1);
                    yg0Var2.setAlpha(0);
                    yg0Var2.g = -180;
                    yg0VarArr2[i2] = yg0Var2;
                    yg0Var2.f = i2 * 300;
                }
                return yg0VarArr2;
            case 4:
                return new aq3[]{new f20(4), new f20(4), new f20(4)};
            case 5:
                return new aq3[]{new gz2(), new gz2(), new gz2()};
            case 6:
                return new aq3[]{new f20(6), new f20(6), new f20(6)};
            case 7:
                return new aq3[]{new oc4(0), new oc4(3)};
            default:
                yg0[] yg0VarArr3 = new yg0[5];
                for (int i3 = 0; i3 < 5; i3++) {
                    yg0 yg0Var3 = new yg0(3);
                    yg0Var3.c = 0.4f;
                    yg0VarArr3[i3] = yg0Var3;
                    yg0Var3.f = (i3 * 100) + 600;
                }
                return yg0VarArr3;
        }
    }

    @Override // defpackage.eq3, defpackage.aq3, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        int i = 0;
        switch (this.D) {
            case 0:
                super.onBoundsChange(rect);
                Rect rectA = aq3.a(rect);
                int iWidth = (int) (rectA.width() * 0.6f);
                aq3 aq3VarI = i(0);
                int i2 = rectA.right;
                int i3 = rectA.top;
                aq3VarI.f(i2 - iWidth, i3, i2, i3 + iWidth);
                aq3 aq3VarI2 = i(1);
                int i4 = rectA.right;
                int i5 = rectA.bottom;
                aq3VarI2.f(i4 - iWidth, i5 - iWidth, i4, i5);
                break;
            case 1:
                super.onBoundsChange(rect);
                Rect rectA2 = aq3.a(rect);
                int iWidth2 = (int) (rectA2.width() * 0.33f);
                int iHeight = (int) (rectA2.height() * 0.33f);
                while (i < j()) {
                    int i6 = ((i % 3) * iWidth2) + rectA2.left;
                    int i7 = ((i / 3) * iHeight) + rectA2.top;
                    i(i).f(i6, i7, i6 + iWidth2, i7 + iHeight);
                    i++;
                }
                break;
            case 2:
            case 4:
            case 5:
            default:
                super.onBoundsChange(rect);
                break;
            case 3:
                super.onBoundsChange(rect);
                Rect rectA3 = aq3.a(rect);
                int iMin = Math.min(rectA3.width(), rectA3.height()) / 2;
                int i8 = rectA3.left + iMin + 1;
                int i9 = rectA3.top + iMin + 1;
                while (i < j()) {
                    aq3 aq3VarI3 = i(i);
                    aq3VarI3.f(rectA3.left, rectA3.top, i8, i9);
                    Rect rect2 = aq3VarI3.p;
                    aq3VarI3.d = rect2.right;
                    aq3VarI3.e = rect2.bottom;
                    i++;
                }
                break;
            case 6:
                super.onBoundsChange(rect);
                Rect rectA4 = aq3.a(rect);
                int iWidth3 = rectA4.width() / 8;
                int iCenterY = rectA4.centerY() - iWidth3;
                int iCenterY2 = rectA4.centerY() + iWidth3;
                while (i < j()) {
                    int iWidth4 = ((rectA4.width() * i) / 3) + rectA4.left;
                    i(i).f(iWidth4, iCenterY, (iWidth3 * 2) + iWidth4, iCenterY2);
                    i++;
                }
                break;
            case 7:
                Rect rectA5 = aq3.a(rect);
                super.onBoundsChange(rectA5);
                while (i < j()) {
                    aq3 aq3VarI4 = i(i);
                    int i10 = rectA5.left;
                    aq3VarI4.f(i10, rectA5.top, (rectA5.width() / 4) + i10, (rectA5.height() / 4) + rectA5.top);
                    i++;
                }
                break;
            case 8:
                super.onBoundsChange(rect);
                Rect rectA6 = aq3.a(rect);
                int iWidth5 = rectA6.width() / j();
                int iWidth6 = ((rectA6.width() / 5) * 3) / 5;
                while (i < j()) {
                    aq3 aq3VarI5 = i(i);
                    int i11 = (iWidth5 / 5) + (i * iWidth5) + rectA6.left;
                    aq3VarI5.f(i11, rectA6.top, i11 + iWidth6, rectA6.bottom);
                    i++;
                }
                break;
        }
    }
}
