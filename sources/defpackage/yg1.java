package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yg1 implements ap3 {
    public final long a;
    public boolean b;
    public final ex c = new ex();
    public final ex d = new ex();
    public boolean e;
    public final /* synthetic */ ah1 f;

    public yg1(ah1 ah1Var, long j, boolean z) {
        this.f = ah1Var;
        this.a = j;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0032 A[Catch: all -> 0x0027, TryCatch #1 {all -> 0x0027, blocks: (B:6:0x000b, B:8:0x000e, B:11:0x0012, B:13:0x0016, B:15:0x001a, B:16:0x001c, B:18:0x001f, B:20:0x0022, B:24:0x002a, B:27:0x002d, B:28:0x002e, B:30:0x0032, B:32:0x003f, B:34:0x0053, B:36:0x0062, B:37:0x006e, B:40:0x0074, B:43:0x007a, B:44:0x0086, B:57:0x009c, B:58:0x00a3, B:61:0x00a6, B:7:0x000c, B:17:0x001d), top: B:68:0x000b, outer: #2, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x009c A[SYNTHETIC] */
    @Override // defpackage.ap3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long J(defpackage.ex r12, long r13) throws java.lang.Throwable {
        /*
            r11 = this;
            r12.getClass()
        L3:
            ah1 r13 = r11.f
            monitor-enter(r13)
            zg1 r14 = r13.k     // Catch: java.lang.Throwable -> L9a
            r14.h()     // Catch: java.lang.Throwable -> L9a
            monitor-enter(r13)     // Catch: java.lang.Throwable -> L27
            int r14 = r13.m     // Catch: java.lang.Throwable -> La4
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L27
            r0 = 0
            if (r14 == 0) goto L2e
            boolean r14 = r11.b     // Catch: java.lang.Throwable -> L27
            if (r14 != 0) goto L2e
            java.io.IOException r14 = r13.n     // Catch: java.lang.Throwable -> L27
            if (r14 != 0) goto L25
            ur3 r14 = new ur3     // Catch: java.lang.Throwable -> L27
            monitor-enter(r13)     // Catch: java.lang.Throwable -> L27
            int r1 = r13.m     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L2a
            r14.<init>(r1)     // Catch: java.lang.Throwable -> L27
        L25:
            r0 = r14
            goto L2e
        L27:
            r11 = move-exception
            goto La7
        L2a:
            throw r0     // Catch: java.lang.Throwable -> L27
        L2b:
            r11 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L2b
            throw r11     // Catch: java.lang.Throwable -> L27
        L2e:
            boolean r14 = r11.e     // Catch: java.lang.Throwable -> L27
            if (r14 != 0) goto L9c
            ex r14 = r11.d     // Catch: java.lang.Throwable -> L27
            long r1 = r14.b     // Catch: java.lang.Throwable -> L27
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = -1
            r6 = 0
            if (r3 <= 0) goto L6e
            r7 = 8192(0x2000, double:4.0474E-320)
            long r1 = java.lang.Math.min(r7, r1)     // Catch: java.lang.Throwable -> L27
            long r1 = r14.J(r12, r1)     // Catch: java.lang.Throwable -> L27
            long r7 = r13.c     // Catch: java.lang.Throwable -> L27
            long r7 = r7 + r1
            r13.c = r7     // Catch: java.lang.Throwable -> L27
            long r9 = r13.d     // Catch: java.lang.Throwable -> L27
            long r7 = r7 - r9
            if (r0 != 0) goto L87
            tg1 r14 = r13.b     // Catch: java.lang.Throwable -> L27
            ci3 r14 = r14.p     // Catch: java.lang.Throwable -> L27
            int r14 = r14.a()     // Catch: java.lang.Throwable -> L27
            int r14 = r14 / 2
            long r9 = (long) r14     // Catch: java.lang.Throwable -> L27
            int r14 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r14 < 0) goto L87
            tg1 r14 = r13.b     // Catch: java.lang.Throwable -> L27
            int r3 = r13.a     // Catch: java.lang.Throwable -> L27
            r14.q(r3, r7)     // Catch: java.lang.Throwable -> L27
            long r7 = r13.c     // Catch: java.lang.Throwable -> L27
            r13.d = r7     // Catch: java.lang.Throwable -> L27
            goto L87
        L6e:
            boolean r14 = r11.b     // Catch: java.lang.Throwable -> L27
            if (r14 != 0) goto L78
            if (r0 != 0) goto L78
            r13.wait()     // Catch: java.lang.Throwable -> L27 java.lang.InterruptedException -> L7a
            r6 = 1
        L78:
            r1 = r4
            goto L87
        L7a:
            java.lang.Thread r11 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L27
            r11.interrupt()     // Catch: java.lang.Throwable -> L27
            java.io.InterruptedIOException r11 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L27
            r11.<init>()     // Catch: java.lang.Throwable -> L27
            throw r11     // Catch: java.lang.Throwable -> L27
        L87:
            zg1 r14 = r13.k     // Catch: java.lang.Throwable -> L9a
            r14.k()     // Catch: java.lang.Throwable -> L9a
            monitor-exit(r13)
            if (r6 == 0) goto L91
            goto L3
        L91:
            int r11 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r11 == 0) goto L96
            return r1
        L96:
            if (r0 != 0) goto L99
            return r4
        L99:
            throw r0
        L9a:
            r11 = move-exception
            goto Lad
        L9c:
            java.io.IOException r11 = new java.io.IOException     // Catch: java.lang.Throwable -> L27
            java.lang.String r12 = "stream closed"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L27
            throw r11     // Catch: java.lang.Throwable -> L27
        La4:
            r11 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> La4
            throw r11     // Catch: java.lang.Throwable -> L27
        La7:
            zg1 r12 = r13.k     // Catch: java.lang.Throwable -> L9a
            r12.k()     // Catch: java.lang.Throwable -> L9a
            throw r11     // Catch: java.lang.Throwable -> L9a
        Lad:
            monitor-exit(r13)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg1.J(ex, long):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        ah1 ah1Var = this.f;
        synchronized (ah1Var) {
            this.e = true;
            ex exVar = this.d;
            j = exVar.b;
            exVar.c();
            ah1Var.notifyAll();
        }
        if (j > 0) {
            ah1 ah1Var2 = this.f;
            byte[] bArr = k74.a;
            ah1Var2.b.h(j);
        }
        this.f.a();
    }

    @Override // defpackage.ap3
    public final h04 j() {
        return this.f.k;
    }
}
