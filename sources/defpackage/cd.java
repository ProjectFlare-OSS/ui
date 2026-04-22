package defpackage;

import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cd(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a() {
        fx3 fx3VarC;
        long jNanoTime;
        while (true) {
            lx3 lx3Var = (lx3) this.b;
            synchronized (lx3Var) {
                fx3VarC = lx3Var.c();
            }
            if (fx3VarC == null) {
                return;
            }
            kx3 kx3Var = fx3VarC.c;
            kx3Var.getClass();
            lx3 lx3Var2 = (lx3) this.b;
            boolean zIsLoggable = lx3.i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                jNanoTime = System.nanoTime();
                as4.e(fx3VarC, kx3Var, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                lx3.a(lx3Var2, fx3VarC);
                if (zIsLoggable) {
                    as4.e(fx3VarC, kx3Var, "finished run in ".concat(as4.r(System.nanoTime() - jNanoTime)));
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01cd  */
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
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 1500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd.run():void");
    }
}
