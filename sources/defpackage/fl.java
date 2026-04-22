package defpackage;

import ads_mobile_sdk.b80;
import ads_mobile_sdk.cd1;
import ads_mobile_sdk.eh2;
import ads_mobile_sdk.jt;
import ads_mobile_sdk.kt;
import ads_mobile_sdk.n71;
import ads_mobile_sdk.t13;
import ads_mobile_sdk.t71;
import ads_mobile_sdk.wo0;
import ads_mobile_sdk.xo0;
import ads_mobile_sdk.zo0;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.app.ui.ads.TemplatePreferenceSlim;
import com.tombayley.volumepanel.app.ui.blacklist.BlacklistActivity;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.modules.preferences.SingleAdPreference;
import com.tombayley.volumepanel.room.AppDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fl extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl(Object obj, Object obj2, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.u = obj;
        this.v = obj2;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        Object obj2 = this.v;
        switch (i) {
            case 0:
                return new fl((AppDatabase) this.u, (SharedPreferences) obj2, ee0Var, 0);
            case 1:
                return new fl((ly2) this.u, (dq) obj2, ee0Var, 1);
            case 2:
                return new fl((BlacklistActivity) this.u, (String[]) obj2, ee0Var, 2);
            case 3:
                fl flVar = new fl((vq3) obj2, ee0Var, 3);
                flVar.u = obj;
                return flVar;
            case 4:
                return new fl((uf1) this.u, (String) obj2, ee0Var, 4);
            case 5:
                return new fl((uf1) this.u, (MainActivity) obj2, ee0Var, 5);
            case 6:
                return new fl((uf1) this.u, (ArrayList) obj2, ee0Var, 6);
            case 7:
                return new fl((uf1) this.u, (zk3) obj2, ee0Var, 7);
            case 8:
                fl flVar2 = new fl((vv1) obj2, ee0Var, 8);
                flVar2.u = obj;
                return flVar2;
            case 9:
                fl flVar3 = new fl((y52) obj2, ee0Var, 9);
                flVar3.u = obj;
                return flVar3;
            case 10:
                return new fl((AppDatabase) this.u, (eo2) obj2, ee0Var, 10);
            case 11:
                fl flVar4 = new fl((e91) obj2, ee0Var, 11);
                flVar4.u = obj;
                return flVar4;
            case 12:
                fl flVar5 = new fl((Set) obj2, ee0Var, 12);
                flVar5.u = obj;
                return flVar5;
            case 13:
                return new fl((yl3) this.u, (v33) obj2, ee0Var, 13);
            case 14:
                return new fl((v33) this.u, (yl3) obj2, ee0Var, 14);
            case 15:
                return new fl((v33) this.u, (yl3) obj2, ee0Var, 15);
            case 16:
                return new fl((Application) this.u, (q70) obj2, ee0Var, 16);
            default:
                return new fl((et) this.u, (jc4) obj2, ee0Var, 17);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            case 1:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            case 2:
                return ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 3:
                return ((fl) create((vq3) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 4:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            case 5:
                return ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 6:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            case 7:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            case 8:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            case 9:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                throw null;
            case 10:
                return ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 11:
                return ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 12:
                return ((fl) create((hc2) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 13:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            case 14:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            case 15:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            case 16:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
            default:
                ((fl) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        bt3 bt3Var;
        Object obj2;
        int i = 21;
        int i2 = 25;
        int i3 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.t) {
            case 0:
                y44 y44Var = y44.a;
                wx4.L(obj);
                AppDatabase appDatabase = (AppDatabase) this.u;
                List listA = appDatabase.r().a();
                List list = listA;
                if ((list instanceof Collection) && list.isEmpty()) {
                    yk3 yk3VarR = appDatabase.r();
                    int size = listA.size();
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    w22.s(yk3VarR.a, false, true, new h(yk3VarR, new zk3[]{new zk3(string, size, 21, null, null, 24)}, i2));
                } else {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((zk3) it.next()).f() == 21) {
                            ((SharedPreferences) this.v).edit().putBoolean("has_migrated_shortcuts_117", true).apply();
                        }
                    }
                    yk3 yk3VarR2 = appDatabase.r();
                    int size2 = listA.size();
                    String string2 = UUID.randomUUID().toString();
                    string2.getClass();
                    w22.s(yk3VarR2.a, false, true, new h(yk3VarR2, new zk3[]{new zk3(string2, size2, 21, null, null, 24)}, i2));
                }
                return y44Var;
            case 1:
                wx4.L(obj);
                yk3 yk3VarR3 = ((AppDatabase) ((ly2) this.u).c).r();
                List<zk3> listA2 = yk3VarR3.a();
                for (zk3 zk3Var : listA2) {
                    zk3Var.getClass();
                    w22.s(yk3VarR3.a, false, true, new h(yk3VarR3, zk3Var, 26));
                }
                try {
                    zk3[] zk3VarArrC = ((dq) this.v).c();
                    List listP0 = zk3VarArrC != null ? bm.p0(zk3VarArrC) : null;
                    if (listP0 != null) {
                        yk3VarR3.b(listP0);
                    }
                    break;
                } catch (Exception e) {
                    nm4.n("VolumeStyles", "", e, e);
                    yk3VarR3.b(listA2);
                }
                return y44.a;
            case 2:
                wx4.L(obj);
                BlacklistActivity blacklistActivity = (BlacklistActivity) this.u;
                String[] strArr = (String[]) this.v;
                int i4 = BlacklistActivity.D;
                List<ApplicationInfo> installedApplications = blacklistActivity.getPackageManager().getInstalledApplications(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                installedApplications.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : installedApplications) {
                    ApplicationInfo applicationInfo = (ApplicationInfo) obj3;
                    if (blacklistActivity.getPackageManager().getLaunchIntentForPackage(applicationInfo.packageName) != null || um1.d(applicationInfo.packageName, "android") || um1.d(applicationInfo.packageName, "com.android.systemui")) {
                        arrayList.add(obj3);
                    }
                }
                Collections.sort(arrayList, new ApplicationInfo.DisplayNameComparator(blacklistActivity.getPackageManager()));
                LinkedList linkedList = new LinkedList();
                int size3 = arrayList.size();
                while (i3 < size3) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    ApplicationInfo applicationInfo2 = (ApplicationInfo) obj4;
                    String str = applicationInfo2.packageName;
                    str.getClass();
                    String string3 = applicationInfo2.loadLabel(blacklistActivity.getPackageManager()).toString();
                    Drawable drawableLoadIcon = applicationInfo2.loadIcon(blacklistActivity.getPackageManager());
                    drawableLoadIcon.getClass();
                    linkedList.add(new bu(str, string3, drawableLoadIcon, bm.U(applicationInfo2.packageName, strArr)));
                }
                return linkedList;
            case 3:
                wx4.L(obj);
                vq3 vq3Var = (vq3) this.u;
                return Boolean.valueOf((vq3Var instanceof bk0) && vq3Var.a <= ((vq3) this.v).a);
            case 4:
                wx4.L(obj);
                AppDatabase appDatabase2 = ((uf1) this.u).f;
                if (appDatabase2 == null) {
                    um1.w("db");
                    throw null;
                }
                yk3 yk3VarR4 = appDatabase2.r();
                String str2 = (String) this.v;
                yk3VarR4.getClass();
                str2.getClass();
                w22.s(yk3VarR4.a, false, true, new gh0(str2, 5));
                return y44.a;
            case 5:
                wx4.L(obj);
                AppDatabase appDatabase3 = ((uf1) this.u).f;
                if (appDatabase3 != null) {
                    return qg0.F((MainActivity) this.v, appDatabase3.r().a());
                }
                um1.w("db");
                throw null;
            case 6:
                wx4.L(obj);
                uf1 uf1Var = (uf1) this.u;
                AppDatabase appDatabase4 = uf1Var.f;
                if (appDatabase4 == null) {
                    um1.w("db");
                    throw null;
                }
                w22.s(appDatabase4.r().a, false, true, new uc3(i));
                AppDatabase appDatabase5 = uf1Var.f;
                if (appDatabase5 != null) {
                    appDatabase5.r().b((ArrayList) this.v);
                    return y44.a;
                }
                um1.w("db");
                throw null;
            case 7:
                wx4.L(obj);
                AppDatabase appDatabase6 = ((uf1) this.u).f;
                if (appDatabase6 == null) {
                    um1.w("db");
                    throw null;
                }
                yk3 yk3VarR5 = appDatabase6.r();
                w22.s(yk3VarR5.a, false, true, new h(yk3VarR5, new zk3[]{(zk3) this.v}, i2));
                return y44.a;
            case 8:
                wx4.L(obj);
                kf0 kf0Var = (kf0) this.u;
                vv1 vv1Var = (vv1) this.v;
                tv1 tv1Var = vv1Var.a;
                if (((dw1) tv1Var).d.compareTo(sv1.b) >= 0) {
                    tv1Var.a(vv1Var);
                } else {
                    vl5.k(kf0Var.j(), null);
                }
                return y44.a;
            case 9:
                wx4.L(obj);
                throw null;
            case 10:
                wx4.L(obj);
                return qg0.F(((eo2) this.v).a, ((AppDatabase) this.u).r().a());
            case 11:
                wx4.L(obj);
                we0 we0Var = ((kf0) this.u).j().get(ju0.f);
                we0Var.getClass();
                bf0 bf0Var = (bf0) we0Var;
                q70 q70Var = new q70();
                mk5.S(cb1.a, bf0Var, nf0.d, new c0(q70Var, (e91) this.v, objArr2 == true ? 1 : 0, 15));
                while (!q70Var.K()) {
                    try {
                        return mk5.d0(bf0Var, new sq((Object) q70Var, (ee0) (objArr == true ? 1 : 0), 7));
                    } catch (InterruptedException unused) {
                    }
                }
                return q70Var.B();
            case 12:
                wx4.L(obj);
                Set setKeySet = ((hc2) this.u).a().keySet();
                ArrayList arrayList2 = new ArrayList(m50.E(setKeySet, 10));
                Iterator it2 = setKeySet.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((pv2) it2.next()).a);
                }
                Set set = (Set) this.v;
                if (set != ak3.a) {
                    Set set2 = set;
                    if ((set2 instanceof Collection) && set2.isEmpty()) {
                        z = false;
                    } else {
                        Iterator it3 = set2.iterator();
                        while (it3.hasNext()) {
                            if (!arrayList2.contains((String) it3.next())) {
                            }
                        }
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 13:
                wx4.L(obj);
                yl3 yl3Var = (yl3) this.u;
                SingleAdPreference singleAdPreference = (SingleAdPreference) yl3Var.m;
                if (singleAdPreference != null) {
                    singleAdPreference.H(false);
                    singleAdPreference.M = null;
                    TemplatePreferenceSlim templatePreferenceSlim = singleAdPreference.N;
                    if (templatePreferenceSlim != null) {
                        templatePreferenceSlim.removeAllViews();
                    }
                    singleAdPreference.N = null;
                }
                wx4.r(yl3Var.j, null);
                return y44.a;
            case 14:
                wx4.L(obj);
                Iterable<pd2> iterable = (Iterable) ((v33) this.u).a;
                yl3 yl3Var2 = (yl3) this.v;
                for (pd2 pd2Var : iterable) {
                    ft3 ft3Var = (ft3) yl3Var2.m;
                    if (ft3Var != null) {
                        LinkedList<bt3> linkedList2 = ft3Var.c0;
                        jt3 jt3Var = ft3Var.a0;
                        pd2Var.getClass();
                        LinkedList linkedList3 = ft3Var.b0;
                        Iterator it4 = linkedList3.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                bt3Var = (bt3) it4.next();
                                if (um1.d(bt3Var.a, pd2Var)) {
                                    linkedList3.remove(bt3Var);
                                }
                            } else {
                                bt3Var = null;
                            }
                        }
                        if (bt3Var == null) {
                            for (bt3 bt3Var2 : linkedList2) {
                                if (um1.d(bt3Var2.a, pd2Var)) {
                                    linkedList2.remove(bt3Var2);
                                }
                            }
                        }
                        ay1 ay1Var = bt3Var != null ? bt3Var.b : null;
                        if (ay1Var != null) {
                            int iIndexOf = jt3Var.d.indexOf(ay1Var);
                            jt3Var.d.remove(iIndexOf);
                            jt3Var.h(iIndexOf);
                        }
                    }
                }
                wx4.r(yl3Var2.j, null);
                return y44.a;
            case 15:
                wx4.L(obj);
                Iterable<pd2> iterable2 = (Iterable) ((v33) this.u).a;
                yl3 yl3Var3 = (yl3) this.v;
                for (pd2 pd2Var2 : iterable2) {
                    it3 it3Var = (it3) yl3Var3.m;
                    if (it3Var != null) {
                        pd2Var2.getClass();
                        pw2 pw2Var = it3Var.Y;
                        if (pw2Var == null) {
                            um1.w("adapter");
                            throw null;
                        }
                        Iterator it5 = pw2Var.d.iterator();
                        int i5 = 0;
                        while (true) {
                            if (it5.hasNext()) {
                                int i6 = i5 + 1;
                                qw2 qw2Var = (qw2) it5.next();
                                if (qw2Var.a == 4) {
                                    Object obj5 = qw2Var.b;
                                    obj5.getClass();
                                    String str3 = ((pd2) obj5).c;
                                    if (um1.d(str3, str3)) {
                                    }
                                }
                                i5 = i6;
                            } else {
                                i5 = -1;
                            }
                        }
                        if (i5 >= 0) {
                            pw2 pw2Var2 = it3Var.Y;
                            if (pw2Var2 == null) {
                                um1.w("adapter");
                                throw null;
                            }
                            pw2Var2.d.remove(i5);
                            pw2 pw2Var3 = it3Var.Y;
                            if (pw2Var3 == null) {
                                um1.w("adapter");
                                throw null;
                            }
                            pw2Var3.h(i5);
                        } else {
                            FirebaseCrashlytics.getInstance().recordException(nm4.h("This should not happen", "VolumeStyles", ""));
                        }
                    }
                }
                wx4.r(yl3Var3.j, null);
                return y44.a;
            case 16:
                wx4.L(obj);
                Bundle bundle = new Bundle();
                d63 d63Var = new d63(z53.b, ei4.e("B3EEABB8EE11C2BE770B684D95219ECB"), a63.b);
                Application application = (Application) this.u;
                kk1 kk1Var = new kk1(d63Var, bundle);
                cc4 cc4Var = new cc4((q70) this.v);
                application.getClass();
                vi4.a.getClass();
                Context applicationContext = application.getApplicationContext();
                if (!(applicationContext instanceof Application)) {
                    xw.l("The provided application context is not an instance of Application. The Google Mobile Ads SDK should not be used from contexts like BroadcastReceivers, only Services and Activities.");
                    return null;
                }
                cd1 cd1Var = zo0.b;
                if (!cd1Var.b()) {
                    int i7 = kt.j;
                    int i8 = es0.d;
                    mk5.T(wx4.e(new yx0(new jt(new ThreadPoolExecutor(1, 1, es0.j(0L, gs0.SECONDS), TimeUnit.SECONDS, new LinkedBlockingQueue(), new t13(null, "WebView"))))), null, new wo0(applicationContext, null), 3);
                }
                xo0 xo0Var = new xo0(application, applicationContext, kk1Var);
                synchronized (cd1Var) {
                    try {
                        if (cd1Var.a == null) {
                            cd1Var.a = xo0Var.invoke();
                        }
                        obj2 = cd1Var.a;
                        if (obj2 == null) {
                            um1.w("backingField");
                            throw null;
                        }
                    } finally {
                    }
                }
                b80 b80Var = (b80) ((vi4) obj2);
                ((eh2) b80Var.Q0.get()).a(d63Var);
                t71 t71Var = (t71) b80Var.r2.get();
                t71Var.getClass();
                mk5.d0(zv0.a, new n71(t71Var, cc4Var, null));
                return y44.a;
            default:
                wx4.L(obj);
                et etVar = (et) this.u;
                Objects.toString(etVar);
                jc4 jc4Var = (jc4) this.v;
                zk zkVar = jc4Var.b;
                SharedPreferences sharedPreferences = jc4Var.c;
                etVar.getClass();
                uk5 uk5Var = st.s;
                if (etVar == et.e) {
                    tm1 tm1Var = tm1.g;
                    if (tm1Var != null) {
                        tm1Var.c = false;
                        tm1Var.d = false;
                    }
                    sharedPreferences.edit().putBoolean("is_premium_cached", true).apply();
                    zkVar.a = true;
                } else if (etVar == et.b) {
                    sharedPreferences.edit().putBoolean("is_premium_cached", false).apply();
                    zkVar.a = false;
                }
                return y44.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl(Object obj, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = obj;
    }
}
