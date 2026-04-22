package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m30 extends kj3 {
    public final /* synthetic */ int E;

    @Override // defpackage.kj3
    public final void h(Canvas canvas, Paint paint) {
        switch (this.E) {
            case 0:
                if (this.p != null) {
                    canvas.drawCircle(this.p.centerX(), this.p.centerY(), Math.min(r0.width(), this.p.height()) / 2, paint);
                }
                break;
            default:
                Rect rect = this.p;
                if (rect != null) {
                    canvas.drawRect(rect, paint);
                }
                break;
        }
    }
}
