package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class po3 {
    public final q81 a;
    public Object b;
    public dc2 c;
    public boolean j;
    public int k;
    public int d = -1;
    public final lc2 e = jg0.k();
    public final lc2 f = new lc2();
    public final mc2 g = new mc2();
    public final wc2 h = new wc2(new ho0[16]);
    public final p90 i = new p90(1, this);
    public final lc2 l = jg0.k();
    public final HashMap m = new HashMap();

    public po3(q81 q81Var) {
        this.a = q81Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0292 A[PHI: r21
      0x0292: PHI (r21v12 boolean) = (r21v11 boolean), (r21v13 boolean) binds: [B:115:0x0269, B:123:0x0290] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04ae A[EDGE_INSN: B:232:0x04a7->B:234:0x04ae BREAK  A[LOOP:20: B:218:0x046d->B:231:0x04a4], PHI: r2
      0x04ae: PHI (r2v8 boolean) = (r2v2 boolean), (r2v2 boolean), (r2v12 boolean) binds: [B:212:0x0458, B:216:0x0469, B:232:0x04a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0513 A[PHI: r0
      0x0513: PHI (r0v8 boolean) = (r0v7 boolean), (r0v9 boolean) binds: [B:254:0x04e9, B:262:0x0511] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0211 A[PHI: r21
      0x0211: PHI (r21v19 boolean) = (r21v18 boolean), (r21v20 boolean) binds: [B:86:0x01e9, B:94:0x020f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.util.Set r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po3.a(java.util.Set):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.Object r21, int r22, java.lang.Object r23, defpackage.dc2 r24) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r24
            int r4 = r0.k
            if (r4 <= 0) goto Le
            goto La4
        Le:
            int r4 = r3.b(r1)
            if (r4 >= 0) goto L17
            int r4 = ~r4
            r6 = -1
            goto L1b
        L17:
            int[] r6 = r3.c
            r6 = r6[r4]
        L1b:
            java.lang.Object[] r7 = r3.b
            r7[r4] = r1
            int[] r3 = r3.c
            r3[r4] = r2
            boolean r3 = r1 instanceof defpackage.ho0
            r4 = 2
            if (r3 == 0) goto L90
            if (r6 == r2) goto L90
            r2 = r1
            ho0 r2 = (defpackage.ho0) r2
            go0 r2 = r2.i()
            java.util.HashMap r3 = r0.m
            java.lang.Object r7 = r2.f
            r3.put(r1, r7)
            dc2 r2 = r2.e
            lc2 r3 = r0.l
            defpackage.jg0.u(r3, r1)
            java.lang.Object[] r7 = r2.b
            long[] r2 = r2.a
            int r8 = r2.length
            int r8 = r8 - r4
            if (r8 < 0) goto L90
            r10 = 0
        L48:
            r11 = r2[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L8b
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L62:
            if (r15 >= r13) goto L89
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L85
            int r16 = r10 << 3
            int r16 = r16 + r15
            r16 = r7[r16]
            r9 = r16
            hr3 r9 = (defpackage.hr3) r9
            boolean r5 = r9 instanceof defpackage.ir3
            if (r5 == 0) goto L82
            r5 = r9
            ir3 r5 = (defpackage.ir3) r5
            r5.g(r4)
        L82:
            defpackage.jg0.h(r3, r9, r1)
        L85:
            long r11 = r11 >> r14
            int r15 = r15 + 1
            goto L62
        L89:
            if (r13 != r14) goto L90
        L8b:
            if (r10 == r8) goto L90
            int r10 = r10 + 1
            goto L48
        L90:
            r2 = -1
            if (r6 != r2) goto La4
            boolean r2 = r1 instanceof defpackage.ir3
            if (r2 == 0) goto L9d
            r2 = r1
            ir3 r2 = (defpackage.ir3) r2
            r2.g(r4)
        L9d:
            lc2 r0 = r0.e
            r2 = r23
            defpackage.jg0.h(r0, r1, r2)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po3.b(java.lang.Object, int, java.lang.Object, dc2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po3.c():void");
    }
}
