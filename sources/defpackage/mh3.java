package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mh3 {
    public static final mh3 a = new mh3();
    public static final wa1 b;

    static {
        up1 up1Var = new up1();
        up1Var.a(lh3.class, sn.a);
        up1Var.a(sh3.class, tn.a);
        up1Var.a(fk0.class, qn.a);
        up1Var.a(hl.class, pn.a);
        up1Var.a(cc.class, on.a);
        up1Var.a(lx2.class, rn.a);
        up1Var.d = true;
        b = new wa1(25, up1Var);
    }

    public static hl a(a11 a11Var) throws PackageManager.NameNotFoundException {
        a11Var.a();
        Context context = a11Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        a11Var.a();
        String str = a11Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = strValueOf;
        }
        Build.MANUFACTURER.getClass();
        a11Var.a();
        lx2 lx2VarP = rd.p(context);
        a11Var.a();
        return new hl(str, new cc(packageName, str2, strValueOf, lx2VarP, rd.o(context)));
    }
}
