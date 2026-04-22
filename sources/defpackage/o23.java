package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o23 {
    public final /* synthetic */ RecyclerView a;

    public /* synthetic */ o23(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(defpackage.o33 r8, defpackage.se2 r9, defpackage.se2 r10) {
        /*
            r7 = this;
            r0 = 0
            r8.p(r0)
            androidx.recyclerview.widget.RecyclerView r7 = r7.a
            v23 r0 = r7.N
            r1 = r0
            hm0 r1 = (defpackage.hm0) r1
            if (r9 == 0) goto L1d
            r1.getClass()
            int r3 = r9.a
            int r5 = r10.a
            if (r3 != r5) goto L1f
            int r0 = r9.b
            int r2 = r10.b
            if (r0 == r2) goto L1d
            goto L1f
        L1d:
            r2 = r8
            goto L29
        L1f:
            int r4 = r9.b
            int r6 = r10.b
            r2 = r8
            boolean r8 = r1.g(r2, r3, r4, r5, r6)
            goto L38
        L29:
            r1.l(r2)
            android.view.View r8 = r2.a
            r9 = 0
            r8.setAlpha(r9)
            java.util.ArrayList r8 = r1.i
            r8.add(r2)
            r8 = 1
        L38:
            if (r8 == 0) goto L3d
            r7.Y()
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o23.a(o33, se2, se2):void");
    }

    public void b(o33 o33Var, se2 se2Var, se2 se2Var2) {
        boolean zG;
        RecyclerView recyclerView = this.a;
        recyclerView.c.m(o33Var);
        recyclerView.g(o33Var);
        o33Var.p(false);
        hm0 hm0Var = (hm0) recyclerView.N;
        hm0Var.getClass();
        int i = se2Var.a;
        int i2 = se2Var.b;
        View view = o33Var.a;
        int left = se2Var2 == null ? view.getLeft() : se2Var2.a;
        int top = se2Var2 == null ? view.getTop() : se2Var2.b;
        if (o33Var.j() || (i == left && i2 == top)) {
            hm0Var.l(o33Var);
            hm0Var.h.add(o33Var);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = hm0Var.g(o33Var, i, i2, left, top);
        }
        if (zG) {
            recyclerView.Y();
        }
    }
}
