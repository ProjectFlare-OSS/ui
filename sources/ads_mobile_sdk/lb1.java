package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.v33;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lb1 extends dv3 implements defpackage.e91 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public int e;
    public int f;
    public final /* synthetic */ String g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ tb1 i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ v33 k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb1(String str, boolean z, tb1 tb1Var, boolean z2, v33 v33Var, String str2, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.g = str;
        this.h = z;
        this.i = tb1Var;
        this.j = z2;
        this.k = v33Var;
        this.l = str2;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new lb1(this.g, this.h, this.i, this.j, this.k, this.l, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((lb1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x0348, code lost:
    
        if (defpackage.rd.z(r5, r2, r4) == r11) goto L139;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028e A[Catch: all -> 0x029e, TryCatch #13 {all -> 0x029e, blocks: (B:98:0x0287, B:100:0x028e, B:102:0x0295, B:104:0x0299, B:106:0x029d, B:109:0x02a1, B:110:0x02a6, B:111:0x02a7, B:112:0x02ae, B:113:0x02af, B:114:0x02b6, B:115:0x02b7), top: B:218:0x0287 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02b7 A[Catch: all -> 0x029e, TRY_LEAVE, TryCatch #13 {all -> 0x029e, blocks: (B:98:0x0287, B:100:0x028e, B:102:0x0295, B:104:0x0299, B:106:0x029d, B:109:0x02a1, B:110:0x02a6, B:111:0x02a7, B:112:0x02ae, B:113:0x02af, B:114:0x02b6, B:115:0x02b7), top: B:218:0x0287 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02e4 A[Catch: all -> 0x02eb, TRY_LEAVE, TryCatch #6 {all -> 0x02eb, blocks: (B:125:0x02de, B:127:0x02e4), top: B:206:0x02de }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x036b A[Catch: all -> 0x037b, TryCatch #12 {all -> 0x037b, blocks: (B:147:0x0364, B:149:0x036b, B:151:0x0372, B:153:0x0376, B:155:0x037a, B:158:0x037e, B:159:0x0383, B:160:0x0384, B:161:0x038b, B:162:0x038c, B:163:0x0393, B:164:0x0394), top: B:217:0x0364 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0394 A[Catch: all -> 0x037b, TRY_LEAVE, TryCatch #12 {all -> 0x037b, blocks: (B:147:0x0364, B:149:0x036b, B:151:0x0372, B:153:0x0376, B:155:0x037a, B:158:0x037e, B:159:0x0383, B:160:0x0384, B:161:0x038b, B:162:0x038c, B:163:0x0393, B:164:0x0394), top: B:217:0x0364 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03aa A[Catch: all -> 0x03ba, TryCatch #11 {all -> 0x03ba, blocks: (B:172:0x03a3, B:174:0x03aa, B:176:0x03b1, B:178:0x03b5, B:180:0x03b9, B:183:0x03bd, B:184:0x03c2, B:185:0x03c3, B:186:0x03ca, B:187:0x03cb, B:188:0x03d2, B:189:0x03d3), top: B:216:0x03a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03d3 A[Catch: all -> 0x03ba, TRY_LEAVE, TryCatch #11 {all -> 0x03ba, blocks: (B:172:0x03a3, B:174:0x03aa, B:176:0x03b1, B:178:0x03b5, B:180:0x03b9, B:183:0x03bd, B:184:0x03c2, B:185:0x03c3, B:186:0x03ca, B:187:0x03cb, B:188:0x03d2, B:189:0x03d3), top: B:216:0x03a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077 A[PHI: r0 r1 r2 r3 r4
      0x0077: PHI (r0v30 int) = (r0v26 int), (r0v36 int) binds: [B:75:0x0231, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r1v27 p70) = (r1v22 p70), (r1v39 p70) binds: [B:75:0x0231, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r2v43 ads_mobile_sdk.bs0) = (r2v38 ads_mobile_sdk.bs0), (r2v50 ads_mobile_sdk.bs0) binds: [B:75:0x0231, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r3v32 v33) = (r3v24 v33), (r3v39 v33) binds: [B:75:0x0231, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r4v8 ads_mobile_sdk.lb1) = (r4v5 ads_mobile_sdk.lb1), (r4v0 ads_mobile_sdk.lb1) binds: [B:75:0x0231, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0272 A[Catch: all -> 0x0279, TRY_LEAVE, TryCatch #10 {all -> 0x0279, blocks: (B:87:0x026c, B:89:0x0272), top: B:214:0x026c }] */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.lb1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
