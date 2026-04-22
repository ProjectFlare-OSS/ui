package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ea5 extends mb5 {
    public final /* synthetic */ int e = 4;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea5(ec5 ec5Var, Activity activity, a85 a85Var) {
        super((gc5) ec5Var.b, true);
        this.h = activity;
        this.f = a85Var;
        this.g = ec5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // defpackage.mb5
    public final void a() {
        Boolean boolValueOf;
        Bundle bundle = null;
        g85 g85VarAsInterface = null;
        switch (this.e) {
            case 0:
                try {
                    Context context = (Context) this.h;
                    n95.j(context);
                    String strD = ei4.D(context);
                    Resources resources = context.getResources();
                    if (TextUtils.isEmpty(strD)) {
                        strD = ei4.D(context);
                    }
                    int identifier = resources.getIdentifier("google_analytics_force_disable_updates", "bool", strD);
                    if (identifier == 0) {
                        boolValueOf = null;
                    } else {
                        try {
                            boolValueOf = Boolean.valueOf(resources.getBoolean(identifier));
                        } catch (Resources.NotFoundException unused) {
                            boolValueOf = null;
                        }
                    }
                    gc5 gc5Var = (gc5) this.g;
                    Object[] objArr = boolValueOf == null || !boolValueOf.booleanValue();
                    gc5Var.getClass();
                    try {
                        g85VarAsInterface = e85.asInterface(qs0.c(context, objArr != false ? qs0.d : qs0.c, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
                    } catch (ms0 e) {
                        gc5Var.d(e, true, false);
                    }
                    gc5Var.g = g85VarAsInterface;
                    if (gc5Var.g != null) {
                        int iA = qs0.a(context, ModuleDescriptor.MODULE_ID);
                        s95 s95Var = new s95(133005L, Math.max(iA, r2), Boolean.TRUE.equals(boolValueOf) || qs0.d(context, ModuleDescriptor.MODULE_ID, false) < iA, (Bundle) this.f, ei4.D(context));
                        g85 g85Var = gc5Var.g;
                        n95.j(g85Var);
                        g85Var.initialize(new zg2(context), s95Var, this.a);
                    } else {
                        Log.w("FA", "Failed to connect to measurement client.");
                    }
                } catch (Exception e2) {
                    ((gc5) this.g).d(e2, true, false);
                    return;
                }
                break;
            case 1:
                g85 g85Var2 = ((gc5) this.g).g;
                n95.j(g85Var2);
                g85Var2.performAction((Bundle) this.f, (a85) this.h, this.a);
                break;
            case 2:
                g85 g85Var3 = ((gc5) this.g).g;
                n95.j(g85Var3);
                g85Var3.getMaxUserProperties((String) this.h, (a85) this.f);
                break;
            case 3:
                Bundle bundle2 = (Bundle) this.f;
                if (bundle2 != null) {
                    bundle = new Bundle();
                    if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                        Object obj = bundle2.get("com.google.app_measurement.screen_service");
                        if (obj instanceof Bundle) {
                            bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                        }
                    }
                }
                g85 g85Var4 = ((gc5) ((ec5) this.g).b).g;
                n95.j(g85Var4);
                g85Var4.onActivityCreatedByScionActivityInfo(u95.a((Activity) this.h), bundle, this.b);
                break;
            default:
                g85 g85Var5 = ((gc5) ((ec5) this.g).b).g;
                n95.j(g85Var5);
                g85Var5.onActivitySaveInstanceStateByScionActivityInfo(u95.a((Activity) this.h), (a85) this.f, this.b);
                break;
        }
    }

    @Override // defpackage.mb5
    public void b() {
        switch (this.e) {
            case 1:
                ((a85) this.h).s(null);
                break;
            case 2:
                ((a85) this.f).s(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea5(ec5 ec5Var, Bundle bundle, Activity activity) {
        super((gc5) ec5Var.b, true);
        this.f = bundle;
        this.h = activity;
        this.g = ec5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea5(gc5 gc5Var, Context context, Bundle bundle) {
        super(gc5Var, true);
        this.h = context;
        this.f = bundle;
        this.g = gc5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea5(gc5 gc5Var, Bundle bundle, a85 a85Var) {
        super(gc5Var, true);
        this.f = bundle;
        this.h = a85Var;
        Objects.requireNonNull(gc5Var);
        this.g = gc5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea5(gc5 gc5Var, String str, a85 a85Var) {
        super(gc5Var, true);
        this.h = str;
        this.f = a85Var;
        Objects.requireNonNull(gc5Var);
        this.g = gc5Var;
    }
}
