package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hm1 extends dv3 implements defpackage.e91 {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public p23 e;
    public Closeable f;
    public Object g;
    public Object h;
    public int i;
    public final /* synthetic */ lm1 j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ defpackage.pp1 m;
    public final /* synthetic */ defpackage.tx2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm1(lm1 lm1Var, int i, int i2, defpackage.pp1 pp1Var, defpackage.tx2 tx2Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.j = lm1Var;
        this.k = i;
        this.l = i2;
        this.m = pp1Var;
        this.n = tx2Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new hm1(this.j, this.k, this.l, this.m, this.n, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((hm1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x030a, code lost:
    
        if (((defpackage.sx2) r9).d.a(r16, (ads_mobile_sdk.ip0) r5) == r4) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01d3, code lost:
    
        if (((defpackage.sx2) r9).d.a(r16, (ads_mobile_sdk.ip0) r5) == r4) goto L159;
     */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0255: MOVE (r4 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:598), block:B:91:0x0255 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x038d: MOVE (r4 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:910), block:B:154:0x038d */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0256: MOVE (r1 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:599), block:B:91:0x0255 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x038e: MOVE (r1 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:911), block:B:154:0x038d */
    /* JADX WARN: Removed duplicated region for block: B:101:0x027f A[Catch: all -> 0x028f, TryCatch #11 {all -> 0x028f, blocks: (B:99:0x0278, B:101:0x027f, B:103:0x0286, B:105:0x028a, B:107:0x028e, B:110:0x0292, B:111:0x0297, B:112:0x0298, B:113:0x029f, B:114:0x02a0, B:115:0x02a7, B:116:0x02a8), top: B:204:0x0278 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02a8 A[Catch: all -> 0x028f, TRY_LEAVE, TryCatch #11 {all -> 0x028f, blocks: (B:99:0x0278, B:101:0x027f, B:103:0x0286, B:105:0x028a, B:107:0x028e, B:110:0x0292, B:111:0x0297, B:112:0x0298, B:113:0x029f, B:114:0x02a0, B:115:0x02a7, B:116:0x02a8), top: B:204:0x0278 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ea A[Catch: all -> 0x030e, TRY_LEAVE, TryCatch #10 {all -> 0x030e, blocks: (B:131:0x02e4, B:133:0x02ea), top: B:202:0x02e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x036d A[Catch: all -> 0x0388, PHI: r1 r5 r6 r8
      0x036d: PHI (r1v58 java.lang.Object) = (r1v55 java.lang.Object), (r1v63 java.lang.Object) binds: [B:144:0x036a, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x036d: PHI (r5v44 ads_mobile_sdk.p23) = (r5v39 ads_mobile_sdk.p23), (r5v46 ads_mobile_sdk.p23) binds: [B:144:0x036a, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x036d: PHI (r6v33 tx2) = (r6v30 tx2), (r6v36 tx2) binds: [B:144:0x036a, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x036d: PHI (r8v32 java.io.Closeable) = (r8v28 java.io.Closeable), (r8v33 java.io.Closeable) binds: [B:144:0x036a, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {all -> 0x0388, blocks: (B:146:0x036d, B:143:0x034f), top: B:192:0x034f }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03b8 A[Catch: all -> 0x03c8, TryCatch #5 {all -> 0x03c8, blocks: (B:163:0x03b1, B:165:0x03b8, B:167:0x03bf, B:169:0x03c3, B:171:0x03c7, B:174:0x03cb, B:175:0x03d0, B:176:0x03d1, B:177:0x03d8, B:178:0x03d9, B:179:0x03e0, B:180:0x03e1), top: B:194:0x03b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03e1 A[Catch: all -> 0x03c8, TRY_LEAVE, TryCatch #5 {all -> 0x03c8, blocks: (B:163:0x03b1, B:165:0x03b8, B:167:0x03bf, B:169:0x03c3, B:171:0x03c7, B:174:0x03cb, B:175:0x03d0, B:176:0x03d1, B:177:0x03d8, B:178:0x03d9, B:179:0x03e0, B:180:0x03e1), top: B:194:0x03b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b4 A[Catch: all -> 0x01d7, TRY_LEAVE, TryCatch #17 {all -> 0x01d7, blocks: (B:68:0x01ae, B:70:0x01b4), top: B:212:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0235 A[Catch: all -> 0x0250, PHI: r1 r5 r6 r8
      0x0235: PHI (r1v34 java.lang.Object) = (r1v31 java.lang.Object), (r1v39 java.lang.Object) binds: [B:81:0x0231, B:39:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x0235: PHI (r5v25 ads_mobile_sdk.p23) = (r5v20 ads_mobile_sdk.p23), (r5v27 ads_mobile_sdk.p23) binds: [B:81:0x0231, B:39:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x0235: PHI (r6v17 tx2) = (r6v14 tx2), (r6v20 tx2) binds: [B:81:0x0231, B:39:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x0235: PHI (r8v18 java.io.Closeable) = (r8v14 java.io.Closeable), (r8v19 java.io.Closeable) binds: [B:81:0x0231, B:39:0x00e0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #15 {all -> 0x0250, blocks: (B:83:0x0235, B:80:0x0217), top: B:210:0x0217 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x024d  */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1030
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.hm1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
