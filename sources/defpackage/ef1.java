package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ef1 {
    public final tt1 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final ec2 f = new ec2();
    public final bg2 g = new bg2();
    public final yb2 h;

    public ef1(tt1 tt1Var) {
        this.a = tt1Var;
        yb2 yb2Var = new yb2();
        yb2Var.a = fd3.a;
        yb2Var.b = o02.a;
        yb2Var.c = um1.c;
        yb2Var.c(fd3.d(10));
        this.h = yb2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(long r22, java.util.List r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef1.a(long, java.util.List, boolean):void");
    }

    public final boolean b(xg0 xg0Var, boolean z) {
        p02 p02Var = (p02) xg0Var.b;
        tt1 tt1Var = this.a;
        bg2 bg2Var = this.g;
        boolean zA = bg2Var.a(p02Var, tt1Var, xg0Var, z);
        wc2 wc2Var = bg2Var.a;
        if (!zA) {
            return false;
        }
        boolean z2 = true;
        this.b = true;
        Object[] objArr = wc2Var.a;
        int i = wc2Var.c;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((rf2) objArr[i2]).e(xg0Var, z) || z3;
        }
        Object[] objArr2 = wc2Var.a;
        int i3 = wc2Var.c;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((rf2) objArr2[i4]).d(xg0Var) || z4;
        }
        bg2Var.b(xg0Var);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.b = false;
        if (this.e) {
            this.e = false;
            ec2 ec2Var = this.f;
            int i5 = ec2Var.b;
            for (int i6 = 0; i6 < i5; i6++) {
                d((w92) ec2Var.f(i6));
            }
            ec2Var.d();
        }
        if (this.c) {
            this.c = false;
            c();
        }
        if (this.d) {
            this.d = false;
            bg2Var.a.g();
        }
        return z2;
    }

    public final void c() {
        if (this.b) {
            this.c = true;
            return;
        }
        bg2 bg2Var = this.g;
        wc2 wc2Var = bg2Var.a;
        Object[] objArr = wc2Var.a;
        int i = wc2Var.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((rf2) objArr[i2]).c();
        }
        if (this.d) {
            this.d = true;
        } else {
            bg2Var.a.g();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(w92 w92Var) {
        if (this.b) {
            this.e = true;
            this.f.a(w92Var);
            return;
        }
        bg2 bg2Var = this.g;
        ec2 ec2Var = bg2Var.b;
        ec2Var.d();
        ec2Var.a(bg2Var);
        while (ec2Var.i()) {
            bg2 bg2Var2 = (bg2) ec2Var.k(ec2Var.b - 1);
            int i = 0;
            while (true) {
                wc2 wc2Var = bg2Var2.a;
                if (i < wc2Var.c) {
                    rf2 rf2Var = (rf2) wc2Var.a[i];
                    if (um1.d(rf2Var.c, w92Var)) {
                        bg2Var2.a.k(rf2Var);
                        rf2Var.c();
                    } else {
                        ec2Var.a(rf2Var);
                        i++;
                    }
                }
            }
        }
    }
}
