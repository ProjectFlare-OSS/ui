package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tj0 extends dv3 implements e91 {
    public r14 t;
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ s83 y;
    public final /* synthetic */ q81 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj0(ee0 ee0Var, q81 q81Var, s83 s83Var, boolean z, boolean z2) {
        super(2, ee0Var);
        this.w = z;
        this.x = z2;
        this.y = s83Var;
        this.z = q81Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        tj0 tj0Var = new tj0(ee0Var, this.z, this.y, this.w, this.x);
        tj0Var.v = obj;
        return tj0Var;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((tj0) create((s14) obj, (ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3 A[PHI: r0 r12
      0x00a3: PHI (r0v11 s14) = (r0v8 s14), (r0v16 s14) binds: [B:37:0x00a0, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r12v18 java.lang.Object) = (r12v16 java.lang.Object), (r12v0 java.lang.Object) binds: [B:37:0x00a0, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9 A[RETURN] */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
