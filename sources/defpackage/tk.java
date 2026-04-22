package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tk {
    public static tk f;
    public static tk g;
    public final a0 a;
    public final PackageManager b;
    public LinkedList c;
    public nq3 d;
    public final /* synthetic */ int e;

    public tk(Context context, a0 a0Var, int i) {
        this.e = i;
        this.a = a0Var;
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        this.b = packageManager;
    }

    public final String a(Object obj) {
        int i = this.e;
        obj.getClass();
        switch (i) {
            case 0:
                String str = ((ApplicationInfo) obj).packageName;
                str.getClass();
                return str;
            default:
                String str2 = ((ResolveInfo) obj).activityInfo.packageName;
                str2.getClass();
                return str2;
        }
    }

    public final void b(z zVar) {
        LinkedList linkedList = this.c;
        if (linkedList != null) {
            if (linkedList == null) {
                um1.w("items");
                throw null;
            }
            if (linkedList.size() > 0) {
                LinkedList linkedList2 = this.c;
                if (linkedList2 != null) {
                    zVar.h(linkedList2);
                    return;
                } else {
                    um1.w("items");
                    throw null;
                }
            }
        }
        nq3 nq3Var = this.d;
        if (nq3Var == null || !nq3Var.b()) {
            nm0 nm0Var = pp0.a;
            this.d = mk5.T(cb1.a, v22.a, new c0(this, zVar, null, 0), 2);
        }
    }
}
