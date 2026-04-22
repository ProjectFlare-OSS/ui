package defpackage;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.InlineExecutionProhibitedException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rc0 implements Runnable {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public rc0(yq5 yq5Var, AtomicReference atomicReference, aw5 aw5Var) {
        this.a = 21;
        this.b = atomicReference;
        this.c = aw5Var;
        Objects.requireNonNull(yq5Var);
        this.d = yq5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc0.a():void");
    }

    private final void b() {
        AtomicReference atomicReference;
        yq5 yq5Var;
        ji5 ji5Var;
        ug5 ug5Var;
        AtomicReference atomicReference2 = (AtomicReference) this.b;
        synchronized (atomicReference2) {
            try {
                try {
                    yq5Var = (yq5) this.d;
                    ji5Var = (ji5) yq5Var.b;
                    ug5Var = ji5Var.e;
                    ji5.j(ug5Var);
                } catch (RemoteException e) {
                    if5 if5Var = ((ji5) ((yq5) this.d).b).f;
                    ji5.l(if5Var);
                    if5Var.g.c(e, "Failed to get app instance id");
                    atomicReference = (AtomicReference) this.b;
                }
                if (ug5Var.w().i(sk5.c)) {
                    yd5 yd5Var = yq5Var.e;
                    if (yd5Var != null) {
                        atomicReference2.set(yd5Var.w((aw5) this.c));
                        String str = (String) atomicReference2.get();
                        if (str != null) {
                            do5 do5Var = ((ji5) yq5Var.b).m;
                            ji5.k(do5Var);
                            do5Var.h.set(str);
                            ug5 ug5Var2 = ji5Var.e;
                            ji5.j(ug5Var2);
                            ug5Var2.h.c(str);
                        }
                        yq5Var.C();
                        atomicReference = (AtomicReference) this.b;
                        atomicReference.notify();
                        return;
                    }
                    if5 if5Var2 = ji5Var.f;
                    ji5.l(if5Var2);
                    if5Var2.g.b("Failed to get app instance id");
                } else {
                    if5 if5Var3 = ji5Var.f;
                    ji5.l(if5Var3);
                    if5Var3.l.b("Analytics storage consent denied; will not get app instance id");
                    do5 do5Var2 = ((ji5) yq5Var.b).m;
                    ji5.k(do5Var2);
                    do5Var2.h.set(null);
                    ug5 ug5Var3 = ji5Var.e;
                    ji5.j(ug5Var3);
                    ug5Var3.h.c(null);
                    atomicReference2.set(null);
                }
                atomicReference2.notify();
            } catch (Throwable th) {
                ((AtomicReference) this.b).notify();
                throw th;
            }
        }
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
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        OverScroller overScroller;
        JSONObject jSONObject;
        n55 n55Var;
        iu5 iu5Var;
        ji5 ji5Var;
        ug5 ug5Var;
        if5 if5Var;
        int i = 24;
        int i2 = 2;
        Object objCall = null;
        strW = null;
        String strW = null;
        boolean zBooleanValue = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.d;
                Context context = (Context) this.c;
                Intent intent = (Intent) this.b;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    g02.e().b(ConstraintProxyUpdateReceiver.a, "Updating proxies: BatteryNotLowProxy enabled (" + booleanExtra + "), BatteryChargingProxy enabled (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy enabled (" + booleanExtra4 + ")", new Throwable[0]);
                    am2.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    am2.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    am2.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    am2.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 1:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.b;
                ce1 ce1Var = (ce1) this.d;
                View view = (View) this.c;
                if (view == null || (overScroller = ce1Var.d) == null) {
                    return;
                }
                if (overScroller.computeScrollOffset()) {
                    ce1Var.A(coordinatorLayout, view, ce1Var.d.getCurrY());
                    view.postOnAnimation(this);
                    return;
                }
                AppBarLayout appBarLayout = (AppBarLayout) view;
                ((AppBarLayout.BaseBehavior) ce1Var).G(coordinatorLayout, appBarLayout);
                if (appBarLayout.l) {
                    appBarLayout.g(appBarLayout.h(AppBarLayout.BaseBehavior.D(coordinatorLayout)));
                    return;
                }
                return;
            case 2:
                if (Thread.currentThread() == ((Thread) this.c)) {
                    this.d = new InlineExecutionProhibitedException();
                    return;
                } else {
                    ((Runnable) this.b).run();
                    return;
                }
            case 3:
                try {
                    zBooleanValue = ((Boolean) ((bi3) this.d).get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused) {
                }
                ((qx2) this.b).b((String) this.c, zBooleanValue);
                return;
            case 4:
                try {
                    objCall = ((p51) this.b).call();
                    break;
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new t91(8, (q51) this.c, objCall));
                return;
            case 5:
                rz rzVar = (rz) this.b;
                try {
                    mk5.d0(rzVar.e.minusKey(ju0.f), new f41((s83) this.c, rzVar, (i5) this.d, (ee0) null));
                    return;
                } catch (Throwable th) {
                    rzVar.o(th);
                    return;
                }
            case 6:
                ((ig4) this.b).f.g((String) this.c, (p14) this.d);
                return;
            case 7:
                og4 og4VarL = ((WorkDatabase) this.b).w().l((String) this.c);
                if (og4VarL == null || !og4VarL.b()) {
                    return;
                }
                synchronized (((hw3) this.d).c) {
                    ((hw3) this.d).f.put((String) this.c, og4VarL);
                    ((hw3) this.d).g.add(og4VarL);
                    hw3 hw3Var = (hw3) this.d;
                    hw3Var.h.b(hw3Var.g);
                    break;
                }
                return;
            case 8:
                bi3 bi3Var = (bi3) this.c;
                ug4 ug4Var = (ug4) this.d;
                try {
                    ((my1) this.b).get();
                    g02.e().b(ug4.s, "Starting work for " + ug4Var.d.c, new Throwable[0]);
                    bi3 bi3VarC = ug4Var.e.c();
                    ug4Var.q = bi3VarC;
                    bi3Var.l(bi3VarC);
                    return;
                } catch (Throwable th2) {
                    bi3Var.k(th2);
                    return;
                }
            case 9:
                String str = (String) this.c;
                ug4 ug4Var2 = (ug4) this.d;
                try {
                    try {
                        qy1 qy1Var = (qy1) ((bi3) this.b).get();
                        if (qy1Var == null) {
                            g02.e().c(ug4.s, ug4Var2.d.c + " returned a null result. Treating it as a failure.", new Throwable[0]);
                        } else {
                            g02.e().b(ug4.s, String.format("%s returned a %s result.", ug4Var2.d.c, qy1Var), new Throwable[0]);
                            ug4Var2.g = qy1Var;
                        }
                    } catch (Throwable th3) {
                        ug4Var2.b();
                        throw th3;
                    }
                    break;
                } catch (InterruptedException e) {
                    e = e;
                    Throwable th4 = e;
                    g02.e().c(ug4.s, str + " failed because it threw an exception/error", th4);
                } catch (CancellationException e2) {
                    g02.e().f(ug4.s, str + " was cancelled", e2);
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable th42 = e;
                    g02.e().c(ug4.s, str + " failed because it threw an exception/error", th42);
                }
                ug4Var2.b();
                return;
            case 10:
                uv1 uv1Var = (uv1) this.b;
                ve veVar = (ve) this.d;
                if (veVar.b > 0) {
                    Bundle bundle = (Bundle) veVar.d;
                    uv1Var.d(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (veVar.b >= 2) {
                    uv1Var.g();
                }
                if (veVar.b >= 3) {
                    uv1Var.e();
                }
                if (veVar.b >= 4) {
                    uv1Var.h();
                    return;
                }
                return;
            case 11:
                ut utVar = (ut) this.b;
                b93 b93Var = (b93) this.c;
                v8 v8Var = (v8) this.d;
                zt ztVar = r95.k;
                utVar.D(24, 4, ztVar);
                b93Var.s(ztVar, v8Var.b);
                return;
            case 12:
                String str2 = (String) this.b;
                if (TextUtils.isEmpty(str2)) {
                    Log.d("UserMessagingPlatform", "Error on action: empty action name");
                    return;
                }
                String str3 = (String) this.c;
                String lowerCase = str2.toLowerCase();
                if (TextUtils.isEmpty(str3)) {
                    jSONObject = new JSONObject();
                } else {
                    try {
                        jSONObject = new JSONObject(str3);
                    } catch (JSONException unused3) {
                        Log.d("UserMessagingPlatform", "Action[" + lowerCase + "]: failed to parse args: " + str3);
                        return;
                    }
                }
                j95[] j95VarArr = (j95[]) this.d;
                Log.d("UserMessagingPlatform", "Action[" + lowerCase + "]: " + jSONObject.toString());
                while (i3 < j95VarArr.length) {
                    j95 j95Var = j95VarArr[i3];
                    FutureTask futureTask = new FutureTask(new j35(j95Var, lowerCase, jSONObject, i2));
                    j95Var.f().execute(futureTask);
                    try {
                    } catch (InterruptedException e4) {
                        Log.d("UserMessagingPlatform", "Thread interrupted for Action[" + lowerCase + "]: ", e4);
                    } catch (ExecutionException e5) {
                        Log.d("UserMessagingPlatform", s82.q("Failed to run Action[", lowerCase, "]: "), e5.getCause());
                    }
                    if (((Boolean) futureTask.get()).booleanValue()) {
                        return;
                    } else {
                        i3++;
                    }
                    break;
                }
                return;
            case 13:
                super/*ut*/.f((s42) this.c, (wa1) this.d);
                return;
            case 14:
                super/*ut*/.b((v8) this.c, (b93) this.d);
                return;
            case 15:
                super/*ut*/.a((n9) this.c, (te2) this.d);
                return;
            case 16:
                ut5 ut5Var = ((dk5) this.d).a;
                ut5Var.B();
                n35 n35Var = (n35) this.b;
                Object objF = n35Var.h.f();
                aw5 aw5Var = (aw5) this.c;
                if (objF == null) {
                    ut5Var.Z(n35Var, aw5Var);
                    return;
                } else {
                    ut5Var.Y(n35Var, aw5Var);
                    return;
                }
            case 17:
                p55 p55Var = (p55) this.b;
                aw5 aw5Var2 = (aw5) this.c;
                dk5 dk5Var = (dk5) this.d;
                dk5Var.getClass();
                ut5 ut5Var2 = dk5Var.a;
                if ("_cmp".equals(p55Var.f) && (n55Var = p55Var.g) != null) {
                    Bundle bundle2 = n55Var.f;
                    if (bundle2.size() != 0) {
                        String string = bundle2.getString("_cis");
                        if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                            ut5Var2.a().m.c(p55Var.toString(), "Event has been filtered ");
                            p55Var = new p55("_cmpx", n55Var, p55Var.h, p55Var.i);
                        }
                    }
                }
                String str4 = p55Var.f;
                ph5 ph5Var = ut5Var2.a;
                xf5 xf5Var = ut5Var2.g;
                ut5.T(ph5Var);
                String str5 = aw5Var2.f;
                y65 y65Var = TextUtils.isEmpty(str5) ? null : (y65) ph5Var.k.h(str5);
                if (y65Var == null) {
                    ut5Var2.a().o.c(aw5Var2.f, "EES not loaded for");
                    ut5Var2.B();
                    ut5Var2.j(p55Var, aw5Var2);
                    return;
                }
                try {
                    x24 x24Var = y65Var.c;
                    ut5.T(xf5Var);
                    HashMap mapF0 = xf5.f0(p55Var.g.G(), true);
                    String strH = vk5.H(str4, sg0.j, sg0.h);
                    if (strH == null) {
                        strH = str4;
                    }
                    if (y65Var.a(new p25(strH, p55Var.i, mapF0))) {
                        if (((p25) x24Var.c).equals((p25) x24Var.b)) {
                            ut5Var2.B();
                            ut5Var2.j(p55Var, aw5Var2);
                        } else {
                            ut5Var2.a().o.c(str4, "EES edited event");
                            ut5.T(xf5Var);
                            p55 p55VarT = xf5.t((p25) x24Var.c);
                            ut5Var2.B();
                            ut5Var2.j(p55VarT, aw5Var2);
                        }
                        if (((ArrayList) x24Var.d).isEmpty()) {
                            return;
                        }
                        ArrayList arrayList = (ArrayList) x24Var.d;
                        int size = arrayList.size();
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            p25 p25Var = (p25) obj;
                            ut5Var2.a().o.c(p25Var.a, "EES logging created event");
                            ut5.T(xf5Var);
                            p55 p55VarT2 = xf5.t(p25Var);
                            ut5Var2.B();
                            ut5Var2.j(p55VarT2, aw5Var2);
                        }
                        return;
                    }
                } catch (k95 unused4) {
                    ut5Var2.a().g.d(aw5Var2.g, str4, "EES error. appId, eventName");
                }
                ut5Var2.a().o.c(str4, "EES was not applied to event");
                ut5Var2.B();
                ut5Var2.j(p55Var, aw5Var2);
                return;
            case 18:
                dk5 dk5Var2 = (dk5) this.d;
                dk5Var2.a.B();
                dk5Var2.a.h((String) this.c, (p55) this.b);
                return;
            case 19:
                ut5 ut5Var3 = ((dk5) this.d).a;
                ut5Var3.B();
                bu5 bu5Var = (bu5) this.b;
                Object objF2 = bu5Var.f();
                aw5 aw5Var3 = (aw5) this.c;
                if (objF2 == null) {
                    ut5Var3.W(bu5Var.g, aw5Var3);
                    return;
                } else {
                    ut5Var3.V(bu5Var, aw5Var3);
                    return;
                }
            case 20:
                a();
                return;
            case 21:
                b();
                return;
            case 22:
                m85 m85Var = (m85) this.c;
                yq5 yq5Var = (yq5) this.d;
                try {
                    try {
                        ji5Var = (ji5) yq5Var.b;
                        ug5Var = ji5Var.e;
                        if5Var = ji5Var.f;
                        ji5.j(ug5Var);
                    } catch (Throwable th5) {
                        iu5 iu5Var2 = ((ji5) yq5Var.b).i;
                        ji5.j(iu5Var2);
                        iu5Var2.X(null, m85Var);
                        throw th5;
                    }
                } catch (RemoteException e6) {
                    if5 if5Var2 = ((ji5) yq5Var.b).f;
                    ji5.l(if5Var2);
                    if5Var2.g.c(e6, "Failed to get app instance id");
                }
                if (ug5Var.w().i(sk5.c)) {
                    yd5 yd5Var = yq5Var.e;
                    if (yd5Var != null) {
                        strW = yd5Var.w((aw5) this.b);
                        if (strW != null) {
                            do5 do5Var = ji5Var.m;
                            ji5.k(do5Var);
                            do5Var.h.set(strW);
                            ji5.j(ug5Var);
                            ug5Var.h.c(strW);
                        }
                        yq5Var.C();
                        iu5Var = ((ji5) yq5Var.b).i;
                        ji5.j(iu5Var);
                        iu5Var.X(strW, m85Var);
                        return;
                    }
                    ji5.l(if5Var);
                    if5Var.g.b("Failed to get app instance id");
                } else {
                    ji5.l(if5Var);
                    if5Var.l.b("Analytics storage consent denied; will not get app instance id");
                    do5 do5Var2 = ji5Var.m;
                    ji5.k(do5Var2);
                    do5Var2.h.set(null);
                    ji5.j(ug5Var);
                    ug5Var.h.c(null);
                }
                iu5Var = ji5Var.i;
                ji5.j(iu5Var);
                iu5Var.X(strW, m85Var);
                return;
            case 23:
                yq5 yq5Var2 = (yq5) this.b;
                aw5 aw5Var4 = (aw5) this.c;
                f35 f35Var = (f35) this.d;
                ji5 ji5Var2 = (ji5) yq5Var2.b;
                yd5 yd5Var2 = yq5Var2.e;
                if (yd5Var2 == null) {
                    if5 if5Var3 = ji5Var2.f;
                    ji5.l(if5Var3);
                    if5Var3.g.b("[sgtm] Discarding data. Failed to update batch upload status.");
                    return;
                }
                try {
                    yd5Var2.E(aw5Var4, f35Var);
                    yq5Var2.C();
                    return;
                } catch (RemoteException e7) {
                    if5 if5Var4 = ji5Var2.f;
                    ji5.l(if5Var4);
                    if5Var4.g.d(Long.valueOf(f35Var.f), e7, "[sgtm] Failed to update batch upload status, rowId, exception");
                    return;
                }
            case 24:
                la5 la5Var = (la5) this.b;
                if5 if5Var5 = (if5) this.c;
                JobParameters jobParameters = (JobParameters) this.d;
                if5Var5.o.b("AppMeasurementJobService processed last upload request.");
                ((fr5) ((Service) la5Var.a)).c(jobParameters);
                return;
            default:
                l35 l35Var = (l35) this.b;
                h7 h7Var = (h7) this.c;
                yt ytVar = (yt) this.d;
                ((Handler) l35Var.b).post(new wz4(15, h7Var));
                if (ytVar.b != 2) {
                    a65 a65Var = (a65) l35Var.e;
                    d65 d65Var = (d65) a65Var.b.get();
                    if (d65Var == null) {
                        Log.e("UserMessagingPlatform", "Failed to load and cache a form due to null consent form resources.");
                        return;
                    }
                    l35 l35Var2 = (l35) ((v15) a65Var.a.g()).a;
                    yx5 yx5VarA = yx5.a(new v15((ml1) l35Var2.b));
                    ml1 ml1Var = new ml1(d65Var);
                    c65 c65Var = new c65();
                    ml1 ml1Var2 = (ml1) l35Var2.b;
                    yx5 yx5Var = (yx5) l35Var2.f;
                    h45 h45Var = (h45) l35Var2.i;
                    yx5 yx5Var2 = (yx5) l35Var2.c;
                    yx5 yx5VarA2 = yx5.a(new e14(ml1Var2, (yx5) l35Var2.d, yx5VarA, yx5Var2, ml1Var, new ps3(i, yx5VarA, new q7(ml1Var2, yx5VarA, yx5Var, h45Var, c65Var, yx5Var2)), (yx5) l35Var2.g));
                    if (((yx5) c65Var.b) != null) {
                        ki4.i();
                        return;
                    }
                    c65Var.b = yx5VarA2;
                    o55 o55Var = (o55) c65Var.g();
                    o55Var.m = true;
                    w85.a.post(new t91(16, a65Var, o55Var));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ rc0(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.a = i;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ rc0(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ rc0(int i) {
        this.a = i;
    }

    public rc0(Runnable runnable, Thread thread) {
        this.a = 2;
        this.b = runnable;
        this.c = thread;
    }
}
