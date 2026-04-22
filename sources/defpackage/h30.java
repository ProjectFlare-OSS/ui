package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h30 extends eq3 {
    public final /* synthetic */ int D;

    @Override // defpackage.eq3
    public final void h(Canvas canvas) {
        for (int i = 0; i < j(); i++) {
            aq3 aq3VarI = i(i);
            int iSave = canvas.save();
            canvas.rotate((i * 360) / j(), getBounds().centerX(), getBounds().centerY());
            aq3VarI.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // defpackage.eq3
    public final aq3[] l() {
        switch (this.D) {
            case 0:
                f20[] f20VarArr = new f20[12];
                for (int i = 0; i < 12; i++) {
                    f20 f20Var = new f20(1, false);
                    f20Var.g(0.0f);
                    f20VarArr[i] = f20Var;
                    f20Var.f = i * 100;
                }
                return f20VarArr;
            default:
                f20[] f20VarArr2 = new f20[12];
                for (int i2 = 0; i2 < 12; i2++) {
                    f20 f20Var2 = new f20(3, false);
                    f20Var2.setAlpha(0);
                    f20VarArr2[i2] = f20Var2;
                    f20Var2.f = i2 * 100;
                }
                return f20VarArr2;
        }
    }

    @Override // defpackage.eq3, defpackage.aq3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = aq3.a(rect);
        int iWidth = (int) (((((double) rectA.width()) * 3.141592653589793d) / 3.5999999046325684d) / ((double) j()));
        int iCenterX = rectA.centerX() - iWidth;
        int iCenterX2 = rectA.centerX() + iWidth;
        for (int i = 0; i < j(); i++) {
            aq3 aq3VarI = i(i);
            int i2 = rectA.top;
            aq3VarI.f(iCenterX, i2, iCenterX2, (iWidth * 2) + i2);
        }
    }
}
