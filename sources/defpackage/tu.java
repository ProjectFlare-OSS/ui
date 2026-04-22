package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tu implements ku3 {
    public Context a;

    public /* synthetic */ tu(Context context, boolean z) {
        this.a = context;
    }

    public yj0 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        yj0 yj0Var = new yj0();
        yj0Var.a = lq0.a(n95.b);
        ml1 ml1Var = new ml1(context);
        yj0Var.b = ml1Var;
        int i = 0;
        yj0Var.c = lq0.a(new l92(i, ml1Var, new b93(18, ml1Var)));
        ml1 ml1Var2 = yj0Var.b;
        yj0Var.d = new gj2(ml1Var2);
        zy2 zy2VarA = lq0.a(new l92(22, yj0Var.d, lq0.a(new te2(21, ml1Var2))));
        yj0Var.e = zy2VarA;
        z51 z51Var = new z51(24);
        ml1 ml1Var3 = yj0Var.b;
        jo2 jo2Var = new jo2(ml1Var3, zy2VarA, z51Var, 14);
        zy2 zy2Var = yj0Var.a;
        zy2 zy2Var2 = yj0Var.c;
        yj0Var.f = lq0.a(new x24(new jg(zy2Var, zy2Var2, jo2Var, zy2VarA, zy2VarA, 2), new w80(ml1Var3, zy2Var2, zy2VarA, jo2Var, zy2Var, zy2VarA, zy2VarA, 3), new k24(zy2Var, zy2VarA, jo2Var, zy2VarA, 5), i));
        return yj0Var;
    }

    public ApplicationInfo b(int i, String str) {
        return this.a.getPackageManager().getApplicationInfo(str, i);
    }

    public PackageInfo c(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public boolean d() {
        String nameForUid;
        Context context = this.a;
        if (Binder.getCallingUid() == Process.myUid()) {
            return nl1.E(context);
        }
        if (!z34.B() || (nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return context.getPackageManager().isInstantApp(nameForUid);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c A[Catch: all -> 0x0028, TryCatch #4 {all -> 0x0028, all -> 0x0070, blocks: (B:6:0x000d, B:8:0x0011, B:10:0x001f, B:20:0x003c, B:74:0x017a, B:15:0x002b, B:17:0x0033, B:21:0x0041, B:23:0x0047, B:24:0x004b, B:73:0x0177, B:75:0x017d, B:76:0x0180, B:77:0x0181, B:25:0x0050, B:27:0x0054, B:28:0x0061, B:30:0x0067, B:36:0x007d, B:38:0x0083, B:39:0x008f, B:60:0x015b, B:61:0x015e, B:69:0x016e, B:68:0x016b, B:70:0x016f, B:71:0x0174, B:72:0x0175, B:31:0x006d, B:35:0x0074), top: B:88:0x000d }] */
    @Override // defpackage.ku3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object get() {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu.get():java.lang.Object");
    }
}
