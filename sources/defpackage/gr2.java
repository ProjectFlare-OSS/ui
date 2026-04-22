package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gr2 implements ap3 {
    public final px a;
    public final ex b;
    public bf3 c;
    public int d;
    public boolean e;
    public long f;

    public gr2(px pxVar) {
        this.a = pxVar;
        ex exVarI = pxVar.i();
        this.b = exVarI;
        bf3 bf3Var = exVarI.a;
        this.c = bf3Var;
        this.d = bf3Var != null ? bf3Var.b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r10 == r2.b) goto L13;
     */
    @Override // defpackage.ap3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long J(defpackage.ex r9, long r10) {
        /*
            r8 = this;
            r9.getClass()
            boolean r10 = r8.e
            r0 = 0
            if (r10 != 0) goto L5a
            bf3 r10 = r8.c
            ex r11 = r8.b
            if (r10 == 0) goto L23
            bf3 r2 = r11.a
            if (r10 != r2) goto L1d
            int r10 = r8.d
            r2.getClass()
            int r2 = r2.b
            if (r10 != r2) goto L1d
            goto L23
        L1d:
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            defpackage.xw.p(r8)
            return r0
        L23:
            long r0 = r8.f
            r2 = 1
            long r0 = r0 + r2
            px r10 = r8.a
            boolean r10 = r10.D(r0)
            if (r10 != 0) goto L33
            r8 = -1
            return r8
        L33:
            bf3 r10 = r8.c
            if (r10 != 0) goto L41
            bf3 r10 = r11.a
            if (r10 == 0) goto L41
            r8.c = r10
            int r10 = r10.b
            r8.d = r10
        L41:
            long r10 = r11.b
            long r0 = r8.f
            long r10 = r10 - r0
            r0 = 8192(0x2000, double:4.0474E-320)
            long r6 = java.lang.Math.min(r0, r10)
            ex r2 = r8.b
            long r4 = r8.f
            r3 = r9
            r2.h(r3, r4, r6)
            long r9 = r8.f
            long r9 = r9 + r6
            r8.f = r9
            return r6
        L5a:
            java.lang.String r8 = "closed"
            defpackage.xw.p(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr2.J(ex, long):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.e = true;
    }

    @Override // defpackage.ap3
    public final h04 j() {
        return this.a.j();
    }
}
