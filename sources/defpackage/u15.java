package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u15 extends uz4 {
    public final RevocationBoundService b;

    public u15(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", 1);
        this.b = revocationBoundService;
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
    @Override // defpackage.uz4
    public final boolean F(int i, Parcel parcel, Parcel parcel2) throws JSONException {
        BasePendingResult basePendingResult;
        String strD;
        RevocationBoundService revocationBoundService = this.b;
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            H();
            s15.I(revocationBoundService).J();
            return true;
        }
        H();
        qr3 qr3VarA = qr3.a(revocationBoundService);
        GoogleSignInAccount googleSignInAccountB = qr3VarA.b();
        GoogleSignInOptions googleSignInOptionsA = GoogleSignInOptions.p;
        if (googleSignInAccountB != null) {
            String strD2 = qr3VarA.d("defaultGoogleSignInAccount");
            if (TextUtils.isEmpty(strD2) || (strD = qr3VarA.d(qr3.f("googleSignInOptions", strD2))) == null) {
                googleSignInOptionsA = null;
            } else {
                try {
                    googleSignInOptionsA = GoogleSignInOptions.a(strD);
                } catch (JSONException unused) {
                    googleSignInOptionsA = null;
                }
            }
        }
        GoogleSignInOptions googleSignInOptions = googleSignInOptionsA;
        n95.j(googleSignInOptions);
        ub1 ub1Var = new ub1(revocationBoundService, null, sm.a, googleSignInOptions, new jb1(new ul5(13), Looper.getMainLooper()));
        if (googleSignInAccountB != null) {
            boolean z = ub1Var.g() == 3;
            r15.a.d("Revoking access", new Object[0]);
            Context context = ub1Var.a;
            String strD3 = qr3.a(context).d("refreshToken");
            r15.b(context);
            if (!z) {
                zz4 zz4Var = ub1Var.h;
                p15 p15Var = new p15(zz4Var, i2);
                zz4Var.a.c(1, p15Var);
                basePendingResult = p15Var;
            } else if (strD3 == null) {
                ve veVar = f15.c;
                Status status = new Status(4, null, null, null);
                n95.d("Status code must not be SUCCESS", !false);
                p05 p05Var = new p05(status);
                p05Var.Y(status);
                basePendingResult = p05Var;
            } else {
                f15 f15Var = new f15(strD3);
                new Thread(f15Var).start();
                basePendingResult = f15Var.b;
            }
            basePendingResult.U(new y05(basePendingResult, new hx3(), new z14(8)));
        } else {
            ub1Var.f();
        }
        return true;
    }

    public final void H() {
        if (wx4.I(this.b, Binder.getCallingUid())) {
            return;
        }
        int callingUid = Binder.getCallingUid();
        StringBuilder sb = new StringBuilder(String.valueOf(callingUid).length() + 41);
        sb.append("Calling UID ");
        sb.append(callingUid);
        sb.append(" is not Google Play services.");
        throw new SecurityException(sb.toString());
    }
}
