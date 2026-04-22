package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tl5 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ do5 b;

    public tl5(do5 do5Var, boolean z) {
        this.a = z;
        Objects.requireNonNull(do5Var);
        this.b = do5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r8 = this;
            do5 r0 = r8.b
            java.lang.Object r1 = r0.b
            ji5 r1 = (defpackage.ji5) r1
            boolean r2 = r1.d()
            java.lang.Boolean r3 = r1.y
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L1a
            java.lang.Boolean r3 = r1.y
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1a
            r3 = r5
            goto L1b
        L1a:
            r3 = r4
        L1b:
            boolean r8 = r8.a
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r8)
            r1.y = r6
            if (r3 != r8) goto L35
            if5 r3 = r1.f
            defpackage.ji5.l(r3)
            sb0 r3 = r3.o
            java.lang.String r6 = "Default data collection state already set to"
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r8)
            r3.c(r7, r6)
        L35:
            boolean r3 = r1.d()
            if (r3 == r2) goto L4e
            boolean r3 = r1.d()
            java.lang.Boolean r6 = r1.y
            if (r6 == 0) goto L4c
            java.lang.Boolean r6 = r1.y
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L4c
            r4 = r5
        L4c:
            if (r3 == r4) goto L62
        L4e:
            if5 r1 = r1.f
            defpackage.ji5.l(r1)
            sb0 r1 = r1.l
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r3 = "Default data collection is different than actual status"
            r1.d(r8, r2, r3)
        L62:
            r0.H()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl5.run():void");
    }
}
