package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hf0 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(hf0.class, "workerCtl$volatile");
    public final mg4 a;
    public final v33 b;
    public if0 c;
    public long d;
    public long e;
    public int f;
    public boolean g;
    public final /* synthetic */ jf0 h;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public hf0(jf0 jf0Var, int i2) {
        this.h = jf0Var;
        setDaemon(true);
        setContextClassLoader(jf0.class.getClassLoader());
        this.a = new mg4();
        this.b = new v33();
        this.c = if0.d;
        this.nextParkedWorker = jf0.k;
        int iNanoTime = (int) System.nanoTime();
        this.f = iNanoTime == 0 ? 42 : iNanoTime;
        f(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        r12 = defpackage.mg4.d.get(r9);
        r0 = defpackage.mg4.c.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r12 == r0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (defpackage.mg4.e.get(r9) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        r0 = r0 - 1;
        r1 = r9.c(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if (r1 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        r7 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ex3 a(boolean r12) {
        /*
            r11 = this;
            if0 r0 = r11.c
            jf0 r2 = r11.h
            r7 = 0
            r8 = 1
            mg4 r9 = r11.a
            if0 r10 = defpackage.if0.a
            if (r0 != r10) goto Le
            goto L85
        Le:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.jf0.i
        L10:
            long r3 = r0.get(r2)
            r5 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r5 = r5 & r3
            r1 = 42
            long r5 = r5 >> r1
            int r1 = (int) r5
            if (r1 != 0) goto L74
            r9.getClass()
        L23:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = defpackage.mg4.b
            java.lang.Object r0 = r12.get(r9)
            ex3 r0 = (defpackage.ex3) r0
            if (r0 != 0) goto L2e
            goto L41
        L2e:
            boolean r1 = r0.b
            if (r1 != r8) goto L41
        L32:
            boolean r1 = r12.compareAndSet(r9, r0, r7)
            if (r1 == 0) goto L3a
            r7 = r0
            goto L61
        L3a:
            java.lang.Object r1 = r12.get(r9)
            if (r1 == r0) goto L32
            goto L23
        L41:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r12 = defpackage.mg4.d
            int r12 = r12.get(r9)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.mg4.c
            int r0 = r0.get(r9)
        L4d:
            if (r12 == r0) goto L61
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = defpackage.mg4.e
            int r1 = r1.get(r9)
            if (r1 != 0) goto L58
            goto L61
        L58:
            int r0 = r0 + (-1)
            ex3 r1 = r9.c(r0, r8)
            if (r1 == 0) goto L4d
            r7 = r1
        L61:
            if (r7 != 0) goto L73
            bb1 r12 = r2.f
            java.lang.Object r12 = r12.d()
            ex3 r12 = (defpackage.ex3) r12
            if (r12 != 0) goto L72
            ex3 r11 = r11.i(r8)
            return r11
        L72:
            return r12
        L73:
            return r7
        L74:
            r5 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            long r5 = r3 - r5
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = defpackage.jf0.i
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L10
            r11.c = r10
        L85:
            if (r12 == 0) goto Lb9
            int r12 = r2.a
            int r12 = r12 * 2
            int r12 = r11.d(r12)
            if (r12 != 0) goto L92
            goto L93
        L92:
            r8 = 0
        L93:
            if (r8 == 0) goto L9c
            ex3 r12 = r11.e()
            if (r12 == 0) goto L9c
            return r12
        L9c:
            r9.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = defpackage.mg4.b
            java.lang.Object r12 = r12.getAndSet(r9, r7)
            ex3 r12 = (defpackage.ex3) r12
            if (r12 != 0) goto Lad
            ex3 r12 = r9.b()
        Lad:
            if (r12 == 0) goto Lb0
            return r12
        Lb0:
            if (r8 != 0) goto Lc0
            ex3 r12 = r11.e()
            if (r12 == 0) goto Lc0
            return r12
        Lb9:
            ex3 r12 = r11.e()
            if (r12 == 0) goto Lc0
            return r12
        Lc0:
            r12 = 3
            ex3 r11 = r11.i(r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf0.a(boolean):ex3");
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i2) {
        int i3 = this.f;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f = i6;
        int i7 = i2 - 1;
        return (i7 & i2) == 0 ? i7 & i6 : (Integer.MAX_VALUE & i6) % i2;
    }

    public final ex3 e() {
        int iD = d(2);
        jf0 jf0Var = this.h;
        bb1 bb1Var = jf0Var.f;
        bb1 bb1Var2 = jf0Var.e;
        if (iD == 0) {
            ex3 ex3Var = (ex3) bb1Var2.d();
            return ex3Var != null ? ex3Var : (ex3) bb1Var.d();
        }
        ex3 ex3Var2 = (ex3) bb1Var.d();
        return ex3Var2 != null ? ex3Var2 : (ex3) bb1Var2.d();
    }

    public final void f(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.d);
        sb.append("-worker-");
        sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
        setName(sb.toString());
        this.indexInArray = i2;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(if0 if0Var) {
        if0 if0Var2 = this.c;
        boolean z = if0Var2 == if0.a;
        if (z) {
            jf0.i.addAndGet(this.h, 4398046511104L);
        }
        if (if0Var2 != if0Var) {
            this.c = if0Var;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009f, code lost:
    
        r7 = -2;
        r5 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ex3 i(int r26) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf0.i(int):ex3");
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf0.run():void");
    }
}
