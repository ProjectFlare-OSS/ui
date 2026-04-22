package defpackage;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ub1 extends kb1 {
    public static int l = 1;
    public static final k14 k = new k14(9);
    public static final ly2 m = new ly2("ClientTelemetry.API", new pz4(2), new uk5(13));

    public ey5 e(nx3 nx3Var) {
        kv kvVar = new kv(3);
        kvVar.b = 0;
        kvVar.e = new fz0[]{mk5.h};
        kvVar.c = false;
        kvVar.d = new vm2(27, nx3Var);
        return d(2, new kv(kvVar, (fz0[]) kvVar.e, kvVar.c, kvVar.b));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ey5 f() {
        BasePendingResult basePendingResult;
        int i = 0;
        boolean z = g() == 3;
        r15.a.d("Signing out", new Object[0]);
        r15.b(this.a);
        zz4 zz4Var = this.h;
        if (z) {
            or3 or3Var = new or3(zz4Var, 0);
            or3Var.Y(Status.j);
            basePendingResult = or3Var;
        } else {
            p15 p15Var = new p15(zz4Var, i);
            zz4Var.a.c(1, p15Var);
            basePendingResult = p15Var;
        }
        z14 z14Var = new z14(8);
        hx3 hx3Var = new hx3();
        basePendingResult.U(new y05(basePendingResult, hx3Var, z14Var));
        return hx3Var.a;
    }

    public synchronized int g() {
        int i;
        try {
            i = l;
            if (i == 1) {
                Context context = this.a;
                mb1 mb1Var = mb1.d;
                int iB = mb1Var.b(context, 12451000);
                if (iB == 0) {
                    i = 4;
                    l = 4;
                } else if (mb1Var.a(iB, context, null) != null || qs0.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                    i = 2;
                    l = 2;
                } else {
                    i = 3;
                    l = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }
}
