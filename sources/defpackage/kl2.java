package defpackage;

import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kl2 extends jg0 {
    public final bf f;

    public kl2(bf bfVar) {
        this.f = bfVar;
    }

    @Override // defpackage.jg0
    public final f23 o() {
        bf bfVar = this.f;
        if (bfVar.b == null) {
            bfVar.b = new RectF();
        }
        RectF rectF = bfVar.b;
        rectF.getClass();
        bfVar.a.computeBounds(rectF, true);
        return new f23(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
