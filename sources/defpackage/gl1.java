package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gl1 extends x40 {
    public final View c;
    public int d;
    public int e;
    public final int[] f;

    public gl1(View view) {
        super(0);
        this.f = new int[2];
        this.c = view;
    }

    @Override // defpackage.x40
    public final void d(de4 de4Var) {
        this.c.setTranslationY(0.0f);
    }

    @Override // defpackage.x40
    public final void e(de4 de4Var) {
        View view = this.c;
        int[] iArr = this.f;
        view.getLocationOnScreen(iArr);
        this.d = iArr[1];
    }

    @Override // defpackage.x40
    public final ue4 f(ue4 ue4Var, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((((de4) it.next()).a.d() & 8) != 0) {
                this.c.setTranslationY(yg.c(this.e, r0.a.c(), 0));
                break;
            }
        }
        return ue4Var;
    }

    @Override // defpackage.x40
    public final ps3 g(de4 de4Var, ps3 ps3Var) {
        View view = this.c;
        int[] iArr = this.f;
        view.getLocationOnScreen(iArr);
        int i = this.d - iArr[1];
        this.e = i;
        view.setTranslationY(i);
        return ps3Var;
    }
}
