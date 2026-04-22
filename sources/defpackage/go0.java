package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class go0 extends jr3 {
    public static final Object h = new Object();
    public long c;
    public int d;
    public dc2 e;
    public Object f;
    public int g;

    public go0(long j) {
        super(j);
        dc2 dc2Var = wg2.a;
        dc2Var.getClass();
        this.e = dc2Var;
        this.f = h;
    }

    @Override // defpackage.jr3
    public final void a(jr3 jr3Var) {
        jr3Var.getClass();
        go0 go0Var = (go0) jr3Var;
        this.e = go0Var.e;
        this.f = go0Var.f;
        this.g = go0Var.g;
    }

    @Override // defpackage.jr3
    public final jr3 b(long j) {
        return new go0(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(defpackage.ho0 r7, defpackage.zn3 r8) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.fo3.c
            monitor-enter(r0)
            long r1 = r6.c     // Catch: java.lang.Throwable -> L1a
            long r3 = r8.g()     // Catch: java.lang.Throwable -> L1a
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L1c
            int r1 = r6.d     // Catch: java.lang.Throwable -> L1a
            int r4 = r8.h()     // Catch: java.lang.Throwable -> L1a
            if (r1 == r4) goto L18
            goto L1c
        L18:
            r1 = r3
            goto L1d
        L1a:
            r6 = move-exception
            goto L47
        L1c:
            r1 = r2
        L1d:
            monitor-exit(r0)
            java.lang.Object r4 = r6.f
            java.lang.Object r5 = defpackage.go0.h
            if (r4 == r5) goto L2f
            if (r1 == 0) goto L30
            int r4 = r6.g
            int r7 = r6.d(r7, r8)
            if (r4 != r7) goto L2f
            goto L30
        L2f:
            r2 = r3
        L30:
            if (r2 == 0) goto L46
            if (r1 == 0) goto L46
            monitor-enter(r0)
            long r3 = r8.g()     // Catch: java.lang.Throwable -> L43
            r6.c = r3     // Catch: java.lang.Throwable -> L43
            int r7 = r8.h()     // Catch: java.lang.Throwable -> L43
            r6.d = r7     // Catch: java.lang.Throwable -> L43
            monitor-exit(r0)
            return r2
        L43:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L46:
            return r2
        L47:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go0.c(ho0, zn3):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final int d(ho0 ho0Var, zn3 zn3Var) {
        dc2 dc2Var;
        int iIdentityHashCode;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        jr3 jr3VarI;
        synchronized (fo3.c) {
            dc2Var = this.e;
        }
        int i6 = 7;
        if (dc2Var.e == 0) {
            return 7;
        }
        wc2 wc2VarS = sg0.s();
        Object[] objArr = wc2VarS.a;
        int i7 = wc2VarS.c;
        boolean z = false;
        for (int i8 = 0; i8 < i7; i8++) {
            ((p90) objArr[i8]).b();
        }
        try {
            Object[] objArr2 = dc2Var.b;
            int[] iArr = dc2Var.c;
            long[] jArr = dc2Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                iIdentityHashCode = 7;
                int i9 = 0;
                while (true) {
                    long j = jArr[i9];
                    if ((((~j) << i6) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8;
                        int i11 = 8 - ((~(i9 - length)) >>> 31);
                        for (?? r14 = z; r14 < i11; r14++) {
                            if ((255 & j) < 128) {
                                int i12 = (i9 << 3) + r14;
                                i3 = i6;
                                hr3 hr3Var = (hr3) objArr2[i12];
                                i5 = i10;
                                if (iArr[i12] != 1) {
                                    i4 = length;
                                } else {
                                    if (hr3Var instanceof ho0) {
                                        ho0 ho0Var2 = (ho0) hr3Var;
                                        jr3VarI = ho0Var2.h((go0) fo3.i(ho0Var2.c, zn3Var), zn3Var, z, ho0Var2.b);
                                    } else {
                                        jr3VarI = fo3.i(hr3Var.a(), zn3Var);
                                    }
                                    i4 = length;
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(jr3VarI)) * 31) + Long.hashCode(jr3VarI.a);
                                }
                            } else {
                                i3 = i6;
                                i4 = length;
                                i5 = i10;
                            }
                            j >>= i5;
                            i6 = i3;
                            i10 = i5;
                            length = i4;
                            z = false;
                        }
                        i = i6;
                        i2 = length;
                        if (i11 != i10) {
                            break;
                        }
                    } else {
                        i = i6;
                        i2 = length;
                    }
                    if (i9 == i2) {
                        i6 = iIdentityHashCode;
                        break;
                    }
                    i9++;
                    i6 = i;
                    length = i2;
                    z = false;
                }
            }
            iIdentityHashCode = i6;
            Object[] objArr3 = wc2VarS.a;
            int i13 = wc2VarS.c;
            for (int i14 = 0; i14 < i13; i14++) {
                ((p90) objArr3[i14]).a();
            }
            return iIdentityHashCode;
        } catch (Throwable th) {
            Object[] objArr4 = wc2VarS.a;
            int i15 = wc2VarS.c;
            for (int i16 = 0; i16 < i15; i16++) {
                ((p90) objArr4[i16]).a();
            }
            throw th;
        }
    }
}
