package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ae {
    public static final ks0 a = new ks0(sd.j);
    public static final mr3 b = new mr3(sd.k);
    public static final mr3 c;
    public static final mr3 d;
    public static final mr3 e;

    static {
        n52.w(new r5(2));
        c = new mr3(sd.l);
        d = new mr3(sd.m);
        e = new mr3(sd.n);
    }

    public static final void a(ed edVar, e91 e91Var, q90 q90Var, int i) {
        boolean z;
        q90Var.O(-520299287);
        int i2 = (q90Var.d(edVar) ? 4 : 2) | i | (q90Var.d(e91Var) ? 32 : 16);
        if (q90Var.G(i2 & 1, (i2 & 19) != 18)) {
            Context context = edVar.getContext();
            Object objE = q90Var.E();
            Object obj = l90.a;
            if (objE == obj) {
                objE = new sf();
                q90Var.W(objE);
            }
            sf sfVar = (sf) objE;
            uc viewTreeOwners = edVar.getViewTreeOwners();
            if (viewTreeOwners == null) {
                xw.p("Called when the ViewTreeOwnersAvailability is not yet in Available state");
                return;
            }
            qc3 qc3Var = viewTreeOwners.b;
            Object objE2 = q90Var.E();
            if (objE2 == obj) {
                Object parent = edVar.getParent();
                parent.getClass();
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                LinkedHashMap linkedHashMap = null;
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = fc3.class.getSimpleName() + ':' + strValueOf;
                oc3 savedStateRegistry = qc3Var.getSavedStateRegistry();
                Bundle bundleA = savedStateRegistry.a(str);
                if (bundleA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleA.keySet()) {
                        ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str2);
                        parcelableArrayList.getClass();
                        linkedHashMap.put(str2, parcelableArrayList);
                    }
                }
                mr3 mr3Var = gc3.a;
                vm2 vm2Var = new vm2(linkedHashMap);
                try {
                    savedStateRegistry.c(str, new h80(1, vm2Var));
                    z = true;
                } catch (IllegalArgumentException unused) {
                    z = false;
                }
                Object wp0Var = new wp0(vm2Var, new xp0(z, savedStateRegistry, str));
                q90Var.W(wp0Var);
                objE2 = wp0Var;
            }
            Object obj2 = (wp0) objE2;
            boolean zD = q90Var.d(obj2);
            Object objE3 = q90Var.E();
            if (zD || objE3 == obj) {
                objE3 = new eb(6, obj2);
                q90Var.W(objE3);
            }
            d55.a(y44.a, (q81) objE3, q90Var);
            Object objE4 = q90Var.E();
            if (objE4 == obj) {
                if (Build.VERSION.SDK_INT < 31 || !((Vibrator) context.getSystemService(Vibrator.class)).areAllPrimitivesSupported(1, 7, 2)) {
                    objE4 = new wl0();
                } else {
                    edVar.getView();
                    objE4 = new wl0();
                }
                q90Var.W(objE4);
            }
            wd1 wd1Var = (wd1) objE4;
            Configuration configuration = edVar.getConfiguration();
            Object objE5 = q90Var.E();
            if (objE5 == obj) {
                objE5 = new gj1();
                q90Var.W(objE5);
            }
            gj1 gj1Var = (gj1) objE5;
            Object objE6 = q90Var.E();
            Object obj3 = objE6;
            if (objE6 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                q90Var.W(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object objE7 = q90Var.E();
            if (objE7 == obj) {
                objE7 = new yd(configuration3, gj1Var);
                q90Var.W(objE7);
            }
            yd ydVar = (yd) objE7;
            boolean zD2 = q90Var.d(context);
            Object objE8 = q90Var.E();
            if (zD2 || objE8 == obj) {
                objE8 = new xd(0, context, ydVar);
                q90Var.W(objE8);
            }
            d55.a(gj1Var, (q81) objE8, q90Var);
            Object objE9 = q90Var.E();
            if (objE9 == obj) {
                objE9 = new r63();
                q90Var.W(objE9);
            }
            r63 r63Var = (r63) objE9;
            Object objE10 = q90Var.E();
            if (objE10 == obj) {
                objE10 = new zd(r63Var);
                q90Var.W(objE10);
            }
            zd zdVar = (zd) objE10;
            boolean zD3 = q90Var.d(context);
            Object objE11 = q90Var.E();
            if (zD3 || objE11 == obj) {
                objE11 = new xd(1, context, zdVar);
                q90Var.W(objE11);
            }
            d55.a(r63Var, (q81) objE11, q90Var);
            xy2 xy2Var = ga0.v;
            rx.b(new zh[]{a.a(edVar.getConfiguration()), b.a(context), jz1.a.a(viewTreeOwners.a), mz1.a.a(qc3Var), gc3.a.a(obj2), e.a(edVar.getView()), c.a(gj1Var), d.a(r63Var), xy2Var.a(Boolean.valueOf(((Boolean) q90Var.f(xy2Var)).booleanValue() | edVar.getScrollCaptureInProgress$ui())), ga0.l.a(wd1Var)}, w22.v(1059770793, new ud(edVar, sfVar, e91Var), q90Var), q90Var, 56);
        } else {
            q90Var.J();
        }
        x13 x13VarM = q90Var.m();
        if (x13VarM != null) {
            x13VarM.d = new vd(edVar, e91Var, i);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
