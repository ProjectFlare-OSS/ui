package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class uj3 extends q2 implements qc2, i31, r91 {
    public final int e;
    public final int f;
    public final gx g;
    public Object[] h;
    public long i;
    public long j;
    public int k;
    public int l;

    public uj3(int i, int i2, gx gxVar) {
        this.e = i;
        this.f = i2;
        this.g = gxVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(2:4|(1:6)(1:7))(0)|8|51|(2:10|(1:(1:(7:14|15|16|31|59|(5:32|33|(10:57|(2:42|43)|44|(1:61)|16|31|59|32|33|(0)(1:35))(0)|49|50)|46)(2:19|20))(5:21|22|59|(5:32|33|(0)(0)|49|50)|46))(4:24|55|25|26))(1:29)|53|30|31|59|(5:32|33|(0)(0)|49|50)|46) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b9, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ba, code lost:
    
        r4 = r8;
        r8 = r10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083 A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #0 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0079, B:35:0x0083, B:39:0x0099, B:42:0x00a0, B:43:0x00a4, B:44:0x00a5, B:22:0x004b), top: B:51:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v4, types: [j31] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v1, types: [q2] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [uj3] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [j31] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [r2] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [vj3] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [vj3] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00b6 -> B:16:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k(defpackage.uj3 r8, defpackage.j31 r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.tj3
            if (r0 == 0) goto L13
            r0 = r10
            tj3 r0 = (defpackage.tj3) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            tj3 r0 = new tj3
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.x
            int r1 = r0.z
            r2 = 3
            r3 = 2
            if (r1 == 0) goto L5e
            r8 = 1
            if (r1 == r8) goto L4f
            if (r1 == r3) goto L41
            if (r1 != r2) goto L3b
            ep1 r8 = r0.w
            ep1 r8 = (defpackage.ep1) r8
            vj3 r9 = r0.v
            j31 r1 = r0.u
            uj3 r4 = r0.t
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r1
            r1 = r8
            r8 = r4
            goto L76
        L38:
            r8 = move-exception
            goto Lbc
        L3b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return
        L41:
            ep1 r8 = r0.w
            ep1 r8 = (defpackage.ep1) r8
            vj3 r9 = r0.v
            j31 r1 = r0.u
            uj3 r4 = r0.t
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L38
            goto L79
        L4f:
            vj3 r9 = r0.v
            j31 r8 = r0.u
            uj3 r1 = r0.t
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r1
            goto L6a
        L5b:
            r8 = move-exception
            r4 = r1
            goto Lbc
        L5e:
            defpackage.wx4.L(r10)
            r2 r10 = r8.b()
            vj3 r10 = (defpackage.vj3) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            ye0 r1 = r0.getContext()     // Catch: java.lang.Throwable -> Lb9
            tx r4 = defpackage.tx.y     // Catch: java.lang.Throwable -> Lb9
            we0 r1 = r1.get(r4)     // Catch: java.lang.Throwable -> Lb9
            ep1 r1 = (defpackage.ep1) r1     // Catch: java.lang.Throwable -> Lb9
        L76:
            r4 = r8
            r8 = r1
            r1 = r10
        L79:
            java.lang.Object r10 = r4.s(r9)     // Catch: java.lang.Throwable -> L38
            n9 r5 = defpackage.vl5.c     // Catch: java.lang.Throwable -> L38
            lf0 r6 = defpackage.lf0.a
            if (r10 != r5) goto L97
            r0.t = r4     // Catch: java.lang.Throwable -> L38
            r0.u = r1     // Catch: java.lang.Throwable -> L38
            r0.v = r9     // Catch: java.lang.Throwable -> L38
            r10 = r8
            ep1 r10 = (defpackage.ep1) r10     // Catch: java.lang.Throwable -> L38
            r0.w = r10     // Catch: java.lang.Throwable -> L38
            r0.z = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r4.i(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L79
            goto Lb8
        L97:
            if (r8 == 0) goto La5
            boolean r5 = r8.b()     // Catch: java.lang.Throwable -> L38
            if (r5 == 0) goto La0
            goto La5
        La0:
            java.util.concurrent.CancellationException r8 = r8.q()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La5:
            r0.t = r4     // Catch: java.lang.Throwable -> L38
            r0.u = r1     // Catch: java.lang.Throwable -> L38
            r0.v = r9     // Catch: java.lang.Throwable -> L38
            r5 = r8
            ep1 r5 = (defpackage.ep1) r5     // Catch: java.lang.Throwable -> L38
            r0.w = r5     // Catch: java.lang.Throwable -> L38
            r0.z = r2     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r1.emit(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L34
        Lb8:
            return
        Lb9:
            r10 = move-exception
            r4 = r8
            r8 = r10
        Lbc:
            r4.g(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj3.k(uj3, j31, ee0):void");
    }

    @Override // defpackage.r91
    public final i31 a(ye0 ye0Var, int i, gx gxVar) {
        return vl5.p(this, ye0Var, i, gxVar);
    }

    @Override // defpackage.qc2
    public final void c() throws Throwable {
        uj3 uj3Var;
        synchronized (this) {
            try {
                uj3Var = this;
                try {
                    uj3Var.t(o() + ((long) this.k), this.j, o() + ((long) this.k), o() + ((long) this.k) + ((long) this.l));
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                uj3Var = this;
            }
        }
    }

    @Override // defpackage.i31
    public final Object collect(j31 j31Var, ee0 ee0Var) throws Throwable {
        k(this, j31Var, ee0Var);
        return lf0.a;
    }

    @Override // defpackage.qc2
    public final boolean d(Object obj) {
        int i;
        boolean z;
        ee0[] ee0VarArrN = w22.d;
        synchronized (this) {
            if (q(obj)) {
                ee0VarArrN = n(ee0VarArrN);
                z = true;
            } else {
                z = false;
            }
        }
        for (ee0 ee0Var : ee0VarArrN) {
            if (ee0Var != null) {
                ee0Var.resumeWith(y44.a);
            }
        }
        return z;
    }

    @Override // defpackage.q2
    public final r2 e() {
        vj3 vj3Var = new vj3();
        vj3Var.a = -1L;
        return vj3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0083  */
    @Override // defpackage.j31
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r7.d(r8)
            if (r0 == 0) goto L9
            y44 r7 = defpackage.y44.a
            return r7
        L9:
            rz r5 = new rz
            ee0 r9 = defpackage.y25.t(r9)
            r6 = 1
            r5.<init>(r6, r9)
            r5.t()
            ee0[] r9 = defpackage.w22.d
            monitor-enter(r7)
            boolean r0 = r7.q(r8)     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L30
            y44 r8 = defpackage.y44.a     // Catch: java.lang.Throwable -> L2b
            r5.resumeWith(r8)     // Catch: java.lang.Throwable -> L2b
            ee0[] r8 = r7.n(r9)     // Catch: java.lang.Throwable -> L2b
            r9 = 0
            r1 = r7
            goto L59
        L2b:
            r0 = move-exception
            r8 = r0
            r1 = r7
            goto L8e
        L30:
            sj3 r0 = new sj3     // Catch: java.lang.Throwable -> L8b
            long r1 = r7.o()     // Catch: java.lang.Throwable -> L8b
            int r3 = r7.k     // Catch: java.lang.Throwable -> L86
            int r4 = r7.l     // Catch: java.lang.Throwable -> L86
            int r3 = r3 + r4
            long r3 = (long) r3
            long r2 = r1 + r3
            r1 = r7
            r4 = r8
            r0.<init>(r1, r2, r4, r5)     // Catch: java.lang.Throwable -> L54
            r1.m(r0)     // Catch: java.lang.Throwable -> L54
            int r7 = r1.l     // Catch: java.lang.Throwable -> L54
            int r7 = r7 + r6
            r1.l = r7     // Catch: java.lang.Throwable -> L54
            int r7 = r1.f     // Catch: java.lang.Throwable -> L54
            if (r7 != 0) goto L57
            ee0[] r9 = r1.n(r9)     // Catch: java.lang.Throwable -> L54
            goto L57
        L54:
            r0 = move-exception
        L55:
            r8 = r0
            goto L8e
        L57:
            r8 = r9
            r9 = r0
        L59:
            monitor-exit(r1)
            if (r9 == 0) goto L65
            hz r7 = new hz
            r0 = 2
            r7.<init>(r0, r9)
            r5.w(r7)
        L65:
            int r7 = r8.length
            r9 = 0
        L67:
            if (r9 >= r7) goto L75
            r0 = r8[r9]
            if (r0 == 0) goto L72
            y44 r1 = defpackage.y44.a
            r0.resumeWith(r1)
        L72:
            int r9 = r9 + 1
            goto L67
        L75:
            java.lang.Object r7 = r5.s()
            lf0 r8 = defpackage.lf0.a
            if (r7 != r8) goto L7e
            goto L80
        L7e:
            y44 r7 = defpackage.y44.a
        L80:
            if (r7 != r8) goto L83
            return r7
        L83:
            y44 r7 = defpackage.y44.a
            return r7
        L86:
            r0 = move-exception
            r1 = r7
            r7 = r0
            r8 = r7
            goto L8e
        L8b:
            r0 = move-exception
            r1 = r7
            goto L55
        L8e:
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj3.emit(java.lang.Object, ee0):java.lang.Object");
    }

    @Override // defpackage.q2
    public final r2[] f() {
        return new vj3[2];
    }

    public final Object i(vj3 vj3Var, tj3 tj3Var) {
        rz rzVar = new rz(1, y25.t(tj3Var));
        rzVar.t();
        synchronized (this) {
            try {
                if (r(vj3Var) < 0) {
                    vj3Var.b = rzVar;
                } else {
                    rzVar.resumeWith(y44.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objS = rzVar.s();
        return objS == lf0.a ? objS : y44.a;
    }

    public final void j() {
        if (this.f != 0 || this.l > 1) {
            Object[] objArr = this.h;
            objArr.getClass();
            while (this.l > 0) {
                long jO = o();
                int i = this.k;
                int i2 = this.l;
                if (objArr[((int) ((jO + ((long) (i + i2))) - 1)) & (objArr.length - 1)] != vl5.c) {
                    return;
                }
                this.l = i2 - 1;
                vl5.h(objArr, o() + ((long) (this.k + this.l)), null);
            }
        }
    }

    public final void l() {
        r2[] r2VarArr;
        Object[] objArr = this.h;
        objArr.getClass();
        vl5.h(objArr, o(), null);
        this.k--;
        long jO = o() + 1;
        if (this.i < jO) {
            this.i = jO;
        }
        if (this.j < jO) {
            if (this.b != 0 && (r2VarArr = this.a) != null) {
                for (r2 r2Var : r2VarArr) {
                    if (r2Var != null) {
                        vj3 vj3Var = (vj3) r2Var;
                        long j = vj3Var.a;
                        if (j >= 0 && j < jO) {
                            vj3Var.a = jO;
                        }
                    }
                }
            }
            this.j = jO;
        }
    }

    public final void m(Object obj) {
        int i = this.k + this.l;
        Object[] objArrP = this.h;
        if (objArrP == null) {
            objArrP = p(null, 0, 2);
        } else if (i >= objArrP.length) {
            objArrP = p(objArrP, i, objArrP.length * 2);
        }
        vl5.h(objArrP, o() + ((long) i), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [ee0[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final ee0[] n(ee0[] ee0VarArr) {
        r2[] r2VarArr;
        vj3 vj3Var;
        rz rzVar;
        int length = ee0VarArr.length;
        if (this.b != 0 && (r2VarArr = this.a) != null) {
            int length2 = r2VarArr.length;
            int i = 0;
            ee0VarArr = ee0VarArr;
            while (i < length2) {
                r2 r2Var = r2VarArr[i];
                if (r2Var != null && (rzVar = (vj3Var = (vj3) r2Var).b) != null && r(vj3Var) >= 0) {
                    int length3 = ee0VarArr.length;
                    ee0VarArr = ee0VarArr;
                    if (length >= length3) {
                        ee0VarArr = Arrays.copyOf((Object[]) ee0VarArr, Math.max(2, ee0VarArr.length * 2));
                    }
                    ((ee0[]) ee0VarArr)[length] = rzVar;
                    vj3Var.b = null;
                    length++;
                }
                i++;
                ee0VarArr = ee0VarArr;
            }
        }
        return (ee0[]) ee0VarArr;
    }

    public final long o() {
        return Math.min(this.j, this.i);
    }

    public final Object[] p(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            xw.p("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.h = objArr2;
        if (objArr != null) {
            long jO = o();
            for (int i3 = 0; i3 < i; i3++) {
                long j = ((long) i3) + jO;
                vl5.h(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean q(java.lang.Object r13) {
        /*
            r12 = this;
            int r1 = r12.b
            int r2 = r12.e
            r9 = 1
            if (r1 != 0) goto L23
            if (r2 != 0) goto Lb
            goto L7e
        Lb:
            r12.m(r13)
            int r1 = r12.k
            int r1 = r1 + r9
            r12.k = r1
            if (r1 <= r2) goto L18
            r12.l()
        L18:
            long r1 = r12.o()
            int r3 = r12.k
            long r3 = (long) r3
            long r1 = r1 + r3
            r12.j = r1
            return r9
        L23:
            int r1 = r12.k
            int r3 = r12.f
            if (r1 < r3) goto L46
            long r4 = r12.j
            long r6 = r12.i
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 > 0) goto L46
            gx r1 = r12.g
            int r1 = r1.ordinal()
            if (r1 == 0) goto L44
            if (r1 == r9) goto L46
            r0 = 2
            if (r1 != r0) goto L3f
            goto L7e
        L3f:
            defpackage.ki4.a()
            r0 = 0
            return r0
        L44:
            r0 = 0
            return r0
        L46:
            r12.m(r13)
            int r1 = r12.k
            int r1 = r1 + r9
            r12.k = r1
            if (r1 <= r3) goto L53
            r12.l()
        L53:
            long r3 = r12.o()
            int r1 = r12.k
            long r5 = (long) r1
            long r3 = r3 + r5
            long r5 = r12.i
            long r3 = r3 - r5
            int r1 = (int) r3
            if (r1 <= r2) goto L7e
            r1 = 1
            long r1 = r1 + r5
            long r3 = r12.j
            long r5 = r12.o()
            int r7 = r12.k
            long r7 = (long) r7
            long r5 = r5 + r7
            long r7 = r12.o()
            int r10 = r12.k
            long r10 = (long) r10
            long r7 = r7 + r10
            int r10 = r12.l
            long r10 = (long) r10
            long r7 = r7 + r10
            r0 = r12
            r0.t(r1, r3, r5, r7)
        L7e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj3.q(java.lang.Object):boolean");
    }

    public final long r(vj3 vj3Var) {
        long j = vj3Var.a;
        if (j >= o() + ((long) this.k) && (this.f > 0 || j > o() || this.l == 0)) {
            return -1L;
        }
        return j;
    }

    public final Object s(vj3 vj3Var) {
        Object obj;
        ee0[] ee0VarArrU = w22.d;
        synchronized (this) {
            try {
                long jR = r(vj3Var);
                if (jR < 0) {
                    obj = vl5.c;
                } else {
                    long j = vj3Var.a;
                    Object[] objArr = this.h;
                    objArr.getClass();
                    Object obj2 = objArr[((int) jR) & (objArr.length - 1)];
                    if (obj2 instanceof sj3) {
                        obj2 = ((sj3) obj2).c;
                    }
                    vj3Var.a = jR + 1;
                    Object obj3 = obj2;
                    ee0VarArrU = u(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (ee0 ee0Var : ee0VarArrU) {
            if (ee0Var != null) {
                ee0Var.resumeWith(y44.a);
            }
        }
        return obj;
    }

    public final void t(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jO = o(); jO < jMin; jO++) {
            Object[] objArr = this.h;
            objArr.getClass();
            vl5.h(objArr, jO, null);
        }
        this.i = j;
        this.j = j2;
        this.k = (int) (j3 - jMin);
        this.l = (int) (j4 - j3);
    }

    public final ee0[] u(long j) {
        long j2;
        long j3;
        long j4;
        ee0[] ee0VarArr;
        ee0[] ee0VarArr2;
        r2[] r2VarArr;
        n9 n9Var = vl5.c;
        ee0[] ee0VarArr3 = w22.d;
        if (j <= this.j) {
            long jO = o();
            long j5 = ((long) this.k) + jO;
            int i = this.f;
            if (i == 0 && this.l > 0) {
                j5++;
            }
            int i2 = 0;
            if (this.b != 0 && (r2VarArr = this.a) != null) {
                for (r2 r2Var : r2VarArr) {
                    if (r2Var != null) {
                        long j6 = ((vj3) r2Var).a;
                        if (j6 >= 0 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.j) {
                long jO2 = o() + ((long) this.k);
                int i3 = this.b;
                int iMin = this.l;
                if (i3 > 0) {
                    j2 = 1;
                    iMin = Math.min(iMin, i - ((int) (jO2 - j5)));
                } else {
                    j2 = 1;
                }
                long j7 = ((long) this.l) + jO2;
                if (iMin > 0) {
                    Object[] objArr = this.h;
                    objArr.getClass();
                    j3 = jO;
                    ee0[] ee0VarArr4 = new ee0[iMin];
                    long j8 = jO2;
                    while (true) {
                        if (jO2 >= j7) {
                            ee0VarArr2 = ee0VarArr4;
                            j4 = j5;
                            break;
                        }
                        ee0VarArr2 = ee0VarArr4;
                        Object obj = objArr[((int) jO2) & (objArr.length - 1)];
                        if (obj != n9Var) {
                            obj.getClass();
                            sj3 sj3Var = (sj3) obj;
                            j4 = j5;
                            int i4 = i2 + 1;
                            ee0VarArr2[i2] = sj3Var.d;
                            vl5.h(objArr, jO2, n9Var);
                            vl5.h(objArr, j8, sj3Var.c);
                            j8 += j2;
                            if (i4 >= iMin) {
                                break;
                            }
                            i2 = i4;
                        } else {
                            j4 = j5;
                        }
                        jO2 += j2;
                        ee0VarArr4 = ee0VarArr2;
                        j5 = j4;
                    }
                    jO2 = j8;
                    ee0VarArr = ee0VarArr2;
                } else {
                    j3 = jO;
                    j4 = j5;
                    ee0VarArr = ee0VarArr3;
                }
                int i5 = (int) (jO2 - j3);
                long j9 = this.b == 0 ? jO2 : j4;
                long jMax = Math.max(this.i, jO2 - ((long) Math.min(this.e, i5)));
                if (i == 0 && jMax < j7) {
                    Object[] objArr2 = this.h;
                    objArr2.getClass();
                    if (um1.d(objArr2[((int) jMax) & (objArr2.length - 1)], n9Var)) {
                        jO2 += j2;
                        jMax += j2;
                    }
                }
                t(jMax, j9, jO2, j7);
                j();
                return ee0VarArr.length == 0 ? ee0VarArr : n(ee0VarArr);
            }
        }
        return ee0VarArr3;
    }
}
