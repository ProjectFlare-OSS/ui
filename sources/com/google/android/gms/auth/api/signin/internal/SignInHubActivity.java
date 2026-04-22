package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Status;
import defpackage.az1;
import defpackage.bz1;
import defpackage.cg0;
import defpackage.cz1;
import defpackage.g15;
import defpackage.jp3;
import defpackage.k24;
import defpackage.p71;
import defpackage.qr3;
import defpackage.s15;
import defpackage.u30;
import defpackage.v15;
import defpackage.x33;
import defpackage.xw;
import defpackage.ya4;
import defpackage.z61;
import defpackage.zz4;
import java.lang.reflect.Modifier;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SignInHubActivity extends z61 {
    public static boolean E;
    public SignInConfiguration A;
    public boolean B;
    public int C;
    public Intent D;
    public boolean z = false;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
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
    public final void o() {
        ya4 viewModelStore = getViewModelStore();
        p71 p71Var = cz1.d;
        viewModelStore.getClass();
        cg0 cg0Var = cg0.b;
        cg0Var.getClass();
        k24 k24Var = new k24(viewModelStore, p71Var, cg0Var);
        u30 u30VarA = x33.a(cz1.class);
        String strB = u30VarA.b();
        if (strB == null) {
            xw.l("Local and anonymous classes can not be ViewModels");
            return;
        }
        cz1 cz1Var = (cz1) k24Var.b(u30VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        v15 v15Var = new v15(this);
        boolean z = cz1Var.c;
        jp3 jp3Var = cz1Var.b;
        if (z) {
            xw.p("Called while creating a loader");
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            xw.p("initLoader must be called on the main thread");
            return;
        }
        az1 az1Var = (az1) jp3Var.c(0);
        if (az1Var == null) {
            try {
                cz1Var.c = true;
                Set set = zz4.b;
                synchronized (set) {
                }
                g15 g15Var = new g15(this, set);
                if (g15.class.isMemberClass() && !Modifier.isStatic(g15.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + g15Var);
                }
                az1 az1Var2 = new az1(g15Var);
                jp3Var.e(0, az1Var2);
                cz1Var.c = false;
                bz1 bz1Var = new bz1(az1Var2.l, v15Var);
                az1Var2.e(this, bz1Var);
                bz1 bz1Var2 = az1Var2.n;
                if (bz1Var2 != null) {
                    az1Var2.i(bz1Var2);
                }
                az1Var2.m = this;
                az1Var2.n = bz1Var;
            } catch (Throwable th) {
                cz1Var.c = false;
                throw th;
            }
        } else {
            bz1 bz1Var3 = new bz1(az1Var.l, v15Var);
            az1Var.e(this, bz1Var3);
            bz1 bz1Var4 = az1Var.n;
            if (bz1Var4 != null) {
                az1Var.i(bz1Var4);
            }
            az1Var.m = this;
            az1Var.n = bz1Var3;
        }
        E = false;
    }

    @Override // defpackage.z61, defpackage.n80, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.z) {
            return;
        }
        setResult(0);
        if (i != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.g) != null) {
                s15 s15VarI = s15.I(this);
                GoogleSignInOptions googleSignInOptions = this.A.g;
                synchronized (s15VarI) {
                    ((qr3) s15VarI.b).c(googleSignInAccount, googleSignInOptions);
                    s15VarI.c = googleSignInAccount;
                    s15VarI.d = googleSignInOptions;
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.B = true;
                this.C = i2;
                this.D = intent;
                o();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                p(intExtra);
                return;
            }
        }
        p(8);
    }

    @Override // defpackage.z61, defpackage.n80, defpackage.m80, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            p(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            p(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            Log.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.A = signInConfiguration;
        if (bundle != null) {
            boolean z = bundle.getBoolean("signingInGoogleApiClients");
            this.B = z;
            if (z) {
                this.C = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                if (intent2 != null) {
                    this.D = intent2;
                    o();
                    return;
                } else {
                    Log.e("AuthSignInClient", "Sign in result data cannot be null");
                    setResult(0);
                    finish();
                    return;
                }
            }
            return;
        }
        if (E) {
            setResult(0);
            p(12502);
            return;
        }
        E = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.A);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.z = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            p(17);
        }
    }

    @Override // defpackage.z61, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        E = false;
    }

    @Override // defpackage.n80, defpackage.m80, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.B);
        if (this.B) {
            bundle.putInt("signInResultCode", this.C);
            bundle.putParcelable("signInResultData", this.D);
        }
    }

    public final void p(int i) {
        Status status = new Status(i, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        E = false;
    }
}
