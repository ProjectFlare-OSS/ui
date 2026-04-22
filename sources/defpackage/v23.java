package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v23 {
    public o23 a;
    public ArrayList b;
    public long c;
    public long d;
    public long e;
    public long f;

    public static void b(o33 o33Var) {
        int i = o33Var.j;
        if (!o33Var.h() && (i & 4) == 0) {
            o33Var.b();
        }
    }

    public abstract boolean a(o33 o33Var, o33 o33Var2, se2 se2Var, se2 se2Var2);

    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(defpackage.o33 r10) {
        /*
            r9 = this;
            o23 r9 = r9.a
            if (r9 == 0) goto Lb2
            androidx.recyclerview.widget.RecyclerView r9 = r9.a
            r0 = 1
            r10.p(r0)
            android.view.View r1 = r10.a
            o33 r2 = r10.h
            r3 = 0
            if (r2 == 0) goto L17
            o33 r2 = r10.i
            if (r2 != 0) goto L17
            r10.h = r3
        L17:
            r10.i = r3
            int r2 = r10.j
            r2 = r2 & 16
            if (r2 == 0) goto L21
            goto Lb2
        L21:
            f33 r2 = r9.c
            r9.n0()
            s20 r3 = r9.f
            java.lang.Object r4 = r3.d
            r20 r4 = (defpackage.r20) r4
            java.lang.Object r5 = r3.c
            io2 r5 = (defpackage.io2) r5
            int r6 = r3.b
            r7 = 0
            if (r6 != r0) goto L43
            java.lang.Object r0 = r3.f
            android.view.View r0 = (android.view.View) r0
            if (r0 != r1) goto L3d
        L3b:
            r0 = r7
            goto L6e
        L3d:
            java.lang.String r9 = "Cannot call removeViewIfHidden within removeView(At) for a different view"
            defpackage.xw.p(r9)
            return
        L43:
            r8 = 2
            if (r6 == r8) goto Lad
            r3.b = r8     // Catch: java.lang.Throwable -> L59
            java.lang.Object r6 = r5.b     // Catch: java.lang.Throwable -> L59
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6     // Catch: java.lang.Throwable -> L59
            int r6 = r6.indexOfChild(r1)     // Catch: java.lang.Throwable -> L59
            r8 = -1
            if (r6 != r8) goto L5b
            r3.A(r1)     // Catch: java.lang.Throwable -> L59
        L56:
            r3.b = r7
            goto L6e
        L59:
            r9 = move-exception
            goto Laa
        L5b:
            boolean r8 = r4.e(r6)     // Catch: java.lang.Throwable -> L59
            if (r8 == 0) goto L6b
            r4.h(r6)     // Catch: java.lang.Throwable -> L59
            r3.A(r1)     // Catch: java.lang.Throwable -> L59
            r5.u(r6)     // Catch: java.lang.Throwable -> L59
            goto L56
        L6b:
            r3.b = r7
            goto L3b
        L6e:
            if (r0 == 0) goto L99
            o33 r3 = androidx.recyclerview.widget.RecyclerView.N(r1)
            r2.m(r3)
            r2.j(r3)
            boolean r2 = androidx.recyclerview.widget.RecyclerView.E0
            if (r2 == 0) goto L99
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "after removing animated view: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r3 = ", "
            r2.append(r3)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "RecyclerView"
            android.util.Log.d(r3, r2)
        L99:
            r2 = r0 ^ 1
            r9.p0(r2)
            if (r0 != 0) goto Lb2
            boolean r10 = r10.l()
            if (r10 == 0) goto Lb2
            r9.removeDetachedView(r1, r7)
            return
        Laa:
            r3.b = r7
            throw r9
        Lad:
            java.lang.String r9 = "Cannot call removeViewIfHidden within removeViewIfHidden"
            defpackage.xw.p(r9)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v23.c(o33):void");
    }

    public abstract void d(o33 o33Var);

    public abstract void e();

    public abstract boolean f();
}
