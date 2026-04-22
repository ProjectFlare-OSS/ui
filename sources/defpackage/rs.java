package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rs implements mi3 {
    public final List a;

    public rs(gf2 gf2Var) {
        gf2Var.getClass();
        this.a = ei4.s(new h21(gf2Var), new lw2(gf2Var));
    }

    @Override // defpackage.mi3
    public final void a(gf2 gf2Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((mi3) it.next()).a(gf2Var);
        }
    }

    @Override // defpackage.mi3
    public final void b(Rect rect) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((mi3) it.next()).b(rect);
        }
    }

    @Override // defpackage.mi3
    public final void c(Canvas canvas, Path path) {
        path.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((mi3) it.next()).c(canvas, path);
        }
    }
}
