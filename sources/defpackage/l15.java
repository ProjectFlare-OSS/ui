package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l15 extends hb1 {
    public final GoogleSignInOptions c;

    public l15(Context context, Looper looper, q7 q7Var, GoogleSignInOptions googleSignInOptions, xz4 xz4Var, xz4 xz4Var2) {
        super(context, looper, 91, q7Var, xz4Var, xz4Var2, 0);
        Set set = (Set) q7Var.b;
        vb1 vb1Var = googleSignInOptions != null ? new vb1(googleSignInOptions) : new vb1();
        byte[] bArr = new byte[16];
        d15.a.nextBytes(bArr);
        vb1Var.i = Base64.encodeToString(bArr, 11);
        boolean zIsEmpty = set.isEmpty();
        HashSet hashSet = vb1Var.a;
        if (!zIsEmpty) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                hashSet.add((Scope) it.next());
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        if (hashSet.contains(GoogleSignInOptions.t)) {
            Scope scope = GoogleSignInOptions.s;
            if (hashSet.contains(scope)) {
                hashSet.remove(scope);
            }
        }
        if (vb1Var.d && (vb1Var.f == null || !hashSet.isEmpty())) {
            hashSet.add(GoogleSignInOptions.r);
        }
        this.c = new GoogleSignInOptions(3, new ArrayList(hashSet), vb1Var.f, vb1Var.d, vb1Var.b, vb1Var.c, vb1Var.e, vb1Var.g, vb1Var.h, vb1Var.i);
    }

    @Override // defpackage.ir
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof t15 ? (t15) iInterfaceQueryLocalInterface : new t15(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", 1);
    }

    @Override // defpackage.ir
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // defpackage.ir
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // defpackage.ir
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
