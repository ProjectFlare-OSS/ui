package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kt implements i31 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ kt(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // defpackage.i31
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(defpackage.j31 r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            r9 = this;
            int r0 = r9.a
            r1 = 1
            y44 r2 = defpackage.y44.a
            java.lang.Object r3 = r9.b
            lf0 r4 = defpackage.lf0.a
            switch(r0) {
                case 0: goto L8f;
                case 1: goto L80;
                case 2: goto L70;
                case 3: goto L68;
                default: goto Lc;
            }
        Lc:
            boolean r0 = r11 instanceof defpackage.p0
            if (r0 == 0) goto L1f
            r0 = r11
            p0 r0 = (defpackage.p0) r0
            int r5 = r0.w
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1f
            int r5 = r5 - r6
            r0.w = r5
            goto L24
        L1f:
            p0 r0 = new p0
            r0.<init>(r9, r11)
        L24:
            java.lang.Object r9 = r0.u
            int r11 = r0.w
            if (r11 == 0) goto L3b
            if (r11 != r1) goto L34
            sb3 r10 = r0.t
            defpackage.wx4.L(r9)     // Catch: java.lang.Throwable -> L32
            goto L5a
        L32:
            r9 = move-exception
            goto L64
        L34:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r9)
            r2 = 0
            goto L5d
        L3b:
            defpackage.wx4.L(r9)
            sb3 r9 = new sb3
            ye0 r11 = r0.getContext()
            r9.<init>(r10, r11)
            r0.t = r9     // Catch: java.lang.Throwable -> L62
            r0.w = r1     // Catch: java.lang.Throwable -> L62
            e91 r3 = (defpackage.e91) r3     // Catch: java.lang.Throwable -> L62
            java.lang.Object r10 = r3.invoke(r9, r0)     // Catch: java.lang.Throwable -> L62
            if (r10 != r4) goto L54
            goto L55
        L54:
            r10 = r2
        L55:
            if (r10 != r4) goto L59
            r2 = r4
            goto L5d
        L59:
            r10 = r9
        L5a:
            r10.releaseIntercepted()
        L5d:
            return r2
        L5e:
            r8 = r10
            r10 = r9
            r9 = r8
            goto L64
        L62:
            r10 = move-exception
            goto L5e
        L64:
            r10.releaseIntercepted()
            throw r9
        L68:
            java.lang.Object r9 = r10.emit(r3, r11)
            if (r9 != r4) goto L6f
            r2 = r9
        L6f:
            return r2
        L70:
            pt r3 = (defpackage.pt) r3
            jt r9 = new jt
            r0 = 3
            r9.<init>(r10, r0)
            java.lang.Object r9 = r3.collect(r9, r11)
            if (r9 != r4) goto L7f
            r2 = r9
        L7f:
            return r2
        L80:
            i31 r3 = (defpackage.i31) r3
            jt r9 = new jt
            r9.<init>(r10, r1)
            java.lang.Object r9 = r3.collect(r9, r11)
            if (r9 != r4) goto L8e
            r2 = r9
        L8e:
            return r2
        L8f:
            cu3 r3 = (defpackage.cu3) r3
            jt r9 = new jt
            r0 = 0
            r9.<init>(r10, r0)
            r3.collect(r9, r11)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt.collect(j31, ee0):java.lang.Object");
    }
}
