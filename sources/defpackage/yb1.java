package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yb1 {
    public static yb1 c;
    public final Object a;
    public volatile Object b;

    public yb1() {
        this.a = new CopyOnWriteArraySet();
    }

    public static yb1 a(Context context) {
        n95.j(context);
        synchronized (yb1.class) {
            if (c == null) {
                e95 e95Var = xr5.a;
                synchronized (xr5.class) {
                    if (xr5.e == null) {
                        xr5.e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                c = new yb1(context);
            }
        }
        return c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f6, code lost:
    
        r5 = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean c(android.content.pm.PackageInfo r12, boolean r13) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb1.c(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static zj5 d(PackageInfo packageInfo, zj5... zj5VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            cm5 cm5Var = new cm5(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < zj5VarArr.length; i++) {
                if (zj5VarArr[i].equals(cm5Var)) {
                    return zj5VarArr[i];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(int r18) {
        /*
            Method dump skipped, instruction units count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb1.b(int):boolean");
    }

    public yb1(Context context) {
        this.a = context.getApplicationContext();
    }
}
