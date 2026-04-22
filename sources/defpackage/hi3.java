package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hi3 {
    public final e04 a;
    public final kk0 b;
    public final AtomicReference c;

    public hi3(ye0 ye0Var, e04 e04Var, kk0 kk0Var) {
        ye0Var.getClass();
        e04Var.getClass();
        kk0Var.getClass();
        this.a = e04Var;
        this.b = kk0Var;
        this.c = new AtomicReference();
        mk5.T(wx4.e(ye0Var), null, new fi3(this, null, 0), 3);
    }

    public final dh3 a() throws Throwable {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object objD0 = mk5.d0(zv0.a, new fi3(this, null, 1));
            while (!atomicReference.compareAndSet(null, objD0) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (dh3) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return e04.a().c - l.longValue() >= ((long) num.intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.dh3 r5, defpackage.ge0 r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.gi3
            if (r0 == 0) goto L13
            r0 = r6
            gi3 r0 = (defpackage.gi3) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            gi3 r0 = new gi3
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.t
            int r1 = r0.v
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.wx4.L(r6)     // Catch: java.io.IOException -> L42
            goto L56
        L26:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r2
        L2c:
            defpackage.wx4.L(r6)
            kk0 r4 = r4.b     // Catch: java.io.IOException -> L42
            b0 r6 = new b0     // Catch: java.io.IOException -> L42
            r1 = 5
            r6.<init>(r5, r2, r1)     // Catch: java.io.IOException -> L42
            r0.v = r3     // Catch: java.io.IOException -> L42
            java.lang.Object r4 = r4.a(r6, r0)     // Catch: java.io.IOException -> L42
            lf0 r5 = defpackage.lf0.a
            if (r4 != r5) goto L56
            return r5
        L42:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to update config values: "
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "FirebaseSessions"
            android.util.Log.w(r5, r4)
        L56:
            y44 r4 = defpackage.y44.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi3.c(dh3, ge0):java.lang.Object");
    }
}
