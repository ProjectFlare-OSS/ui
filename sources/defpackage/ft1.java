package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ft1 implements bz, ki2 {
    public final /* synthetic */ rz a;

    public /* synthetic */ ft1(rz rzVar) {
        this.a = rzVar;
    }

    @Override // defpackage.bz
    public void m(vy vyVar, z63 z63Var) {
        boolean zC = z63Var.a.c();
        rz rzVar = this.a;
        if (!zC) {
            rzVar.resumeWith(new i73(new x70(z63Var)));
            return;
        }
        Object obj = z63Var.b;
        if (obj != null) {
            rzVar.resumeWith(obj);
            return;
        }
        s53 s53VarP = vyVar.p();
        s53VarP.getClass();
        Object objCast = ln1.class.cast(s53VarP.e.get(ln1.class));
        objCast.getClass();
        rzVar.resumeWith(new i73(new ht1("Response from " + s73.class.getName() + '.' + ((ln1) objCast).b.getName() + " was null but response body type was declared as non-null")));
    }

    @Override // defpackage.ki2
    public void onComplete(gx3 gx3Var) {
        Exception excF = gx3Var.f();
        if (excF != null) {
            this.a.resumeWith(new i73(excF));
            return;
        }
        boolean z = ((ey5) gx3Var).d;
        rz rzVar = this.a;
        if (z) {
            rzVar.o(null);
        } else {
            rzVar.resumeWith(gx3Var.g());
        }
    }

    @Override // defpackage.bz
    public void p(vy vyVar, Throwable th) {
        this.a.resumeWith(new i73(th));
    }
}
