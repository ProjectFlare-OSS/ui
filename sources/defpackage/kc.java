package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Region;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kc implements xz {
    public Canvas a = lc.a;

    @Override // defpackage.xz
    public final void a(bf bfVar, ve veVar) {
        Canvas canvas = this.a;
        if (bfVar instanceof bf) {
            canvas.drawPath(bfVar.a, (Paint) veVar.c);
        } else {
            ki4.t("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.xz
    public final void b(long j, long j2, ve veVar) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), (Paint) veVar.c);
    }

    @Override // defpackage.xz
    public final void c(float f, float f2, float f3, float f4, ve veVar) {
        this.a.drawRect(f, f2, f3, f4, (Paint) veVar.c);
    }

    @Override // defpackage.xz
    public final void d() {
        this.a.save();
    }

    @Override // defpackage.xz
    public final void e() {
        rx.v(this.a, false);
    }

    @Override // defpackage.xz
    public final void f(bf bfVar) {
        Canvas canvas = this.a;
        if (bfVar instanceof bf) {
            canvas.clipPath(bfVar.a, Region.Op.INTERSECT);
        } else {
            ki4.t("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.xz
    public final void g(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.xz
    public final void h(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.xz
    public final void i() {
        this.a.restore();
    }

    @Override // defpackage.xz
    public final void j(float f, long j, ve veVar) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, (Paint) veVar.c);
    }

    @Override // defpackage.xz
    public final void k() {
        rx.v(this.a, true);
    }
}
