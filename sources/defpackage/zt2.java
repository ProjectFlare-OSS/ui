package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zt2 {
    public final int a;
    public final o81 b;
    public final ReentrantLock c = new ReentrantLock();
    public int d;
    public boolean e;
    public final wb0[] f;
    public final cg3 g;
    public final ql h;

    public zt2(int i, o81 o81Var) {
        this.a = i;
        this.b = o81Var;
        this.f = new wb0[i];
        int i2 = dg3.a;
        this.g = new cg3(i, 0);
        this.h = new ql(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
    
        r1.k(r5, r4.b);
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ge0 r8) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt2.a(ge0):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:14|50|48|29|(0)(0)|38|19|44|20|21|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        r10 = r10;
        r9 = r9;
        r1 = r0;
        r0 = r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069 A[Catch: all -> 0x006d, TryCatch #2 {all -> 0x006d, blocks: (B:29:0x0065, B:31:0x0069, B:35:0x0071, B:39:0x0078), top: B:48:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0054 -> B:25:0x0056). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r7, defpackage.mb0 r9, defpackage.ge0 r10) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r10 instanceof defpackage.yt2
            if (r0 == 0) goto L13
            r0 = r10
            yt2 r0 = (defpackage.yt2) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            yt2 r0 = new yt2
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.w
            int r1 = r0.y
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            long r7 = r0.t
            v33 r9 = r0.v
            o81 r1 = r0.u
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L2c
            goto L56
        L2c:
            r10 = move-exception
            goto L60
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r3
        L34:
            defpackage.wx4.L(r10)
        L37:
            v33 r10 = new v33
            r10.<init>()
            c0 r1 = new c0     // Catch: java.lang.Throwable -> L5b
            r4 = 13
            r1.<init>(r10, r6, r3, r4)     // Catch: java.lang.Throwable -> L5b
            r0.u = r9     // Catch: java.lang.Throwable -> L5b
            r0.v = r10     // Catch: java.lang.Throwable -> L5b
            r0.t = r7     // Catch: java.lang.Throwable -> L5b
            r0.y = r2     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r1 = defpackage.rd.z(r7, r1, r0)     // Catch: java.lang.Throwable -> L5b
            lf0 r4 = defpackage.lf0.a
            if (r1 != r4) goto L54
            return r4
        L54:
            r1 = r9
            r9 = r10
        L56:
            r10 = r9
            r9 = r1
            r1 = r0
            r0 = r3
            goto L65
        L5b:
            r1 = move-exception
            r5 = r1
            r1 = r9
            r9 = r10
            r10 = r5
        L60:
            r5 = r10
            r10 = r9
            r9 = r1
            r1 = r0
            r0 = r5
        L65:
            boolean r4 = r0 instanceof defpackage.i04     // Catch: java.lang.Throwable -> L6d
            if (r4 == 0) goto L6f
            r9.invoke()     // Catch: java.lang.Throwable -> L6d
            goto L76
        L6d:
            r7 = move-exception
            goto L79
        L6f:
            if (r0 != 0) goto L78
            java.lang.Object r10 = r10.a     // Catch: java.lang.Throwable -> L6d
            if (r10 == 0) goto L76
            return r10
        L76:
            r0 = r1
            goto L37
        L78:
            throw r0     // Catch: java.lang.Throwable -> L6d
        L79:
            java.lang.Object r8 = r10.a
            wb0 r8 = (defpackage.wb0) r8
            if (r8 == 0) goto L82
            r6.e(r8)
        L82:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt2.b(long, mb0, ge0):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (wb0 wb0Var : this.f) {
                if (wb0Var != null) {
                    wb0Var.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(StringBuilder sb) {
        ql qlVar = this.h;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            mx1 mx1VarI = ei4.i();
            int i = qlVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                mx1VarI.add(qlVar.get(i2));
            }
            mx1 mx1VarF = ei4.f(mx1VarI);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("permits=");
            cg3 cg3Var = this.g;
            cg3Var.getClass();
            sb2.append(Math.max(bg3.g.get(cg3Var), 0));
            sb2.append(", ");
            sb.append(sb2.toString());
            sb.append("queue=(size=" + mx1VarF.a() + ")[" + l50.T(mx1VarF, null, null, null, 0, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            wb0[] wb0VarArr = this.f;
            int length = wb0VarArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                wb0 wb0Var = wb0VarArr[i4];
                i3++;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("\t\t[");
                sb3.append(i3);
                sb3.append("] - ");
                sb3.append(wb0Var != null ? wb0Var.a.toString() : null);
                sb.append(sb3.toString());
                sb.append('\n');
                if (wb0Var != null) {
                    wb0Var.d(sb);
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void e(wb0 wb0Var) {
        wb0Var.getClass();
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.h.addLast(wb0Var);
            reentrantLock.unlock();
            this.g.d();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
