package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.media.MediaRouter2;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class za1 {
    public static final /* synthetic */ int A = 0;
    public x62 c;
    public p62 d;
    public v62 e;
    public final Context f;
    public final z51 m;
    public final ye2 n;
    public final boolean o;
    public final k62 p;
    public final zs2 q;
    public final z62 r;
    public x62 s;
    public x62 t;
    public x62 u;
    public o62 v;
    public m62 w;
    public m62 x;
    public int y;
    public final wa1 z;
    public final xa1 a = new xa1(this);
    public final HashMap b = new HashMap();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public za1(android.content.Context r9) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za1.<init>(android.content.Context):void");
    }

    public final void a(r62 r62Var, boolean z) {
        if (d(r62Var) == null) {
            w62 w62Var = new w62(r62Var, z);
            this.k.add(w62Var);
            this.a.b(513, w62Var);
            k(w62Var, r62Var.g);
            y62.a();
            r62Var.d = this.n;
            r62Var.g(this.w);
        }
    }

    public final String b(w62 w62Var, String str) {
        String strFlattenToShortString = ((ComponentName) w62Var.d.b).flattenToShortString();
        boolean z = w62Var.c;
        String strY = z ? str : s82.y(strFlattenToShortString, ":", str);
        HashMap map = this.j;
        if (!z) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                }
                if (((x62) arrayList.get(i)).c.equals(strY)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("AxMediaRouter", s82.r("Either ", str, " isn't unique in ", strFlattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = strY + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            i3 = -1;
                            break;
                        }
                        if (((x62) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        map.put(new hm2(strFlattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        map.put(new hm2(strFlattenToShortString, str), strY);
        return strY;
    }

    public final x62 c() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x62 x62Var = (x62) obj;
            if (x62Var != this.s && x62Var.a() == this.q && x62Var.d("android.media.intent.category.LIVE_AUDIO") && !x62Var.d("android.media.intent.category.LIVE_VIDEO") && x62Var.b()) {
                return x62Var;
            }
        }
        return this.s;
    }

    public final w62 d(r62 r62Var) {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w62 w62Var = (w62) obj;
            if (w62Var.a == r62Var) {
                return w62Var;
            }
        }
        return null;
    }

    public final p62 e(x62 x62Var) {
        p62 p62Var;
        if (x62Var == this.c && (p62Var = this.d) != null) {
            return p62Var;
        }
        boolean z = x62Var instanceof u62;
        HashMap map = this.i;
        if (z) {
            u62 u62Var = (u62) x62Var;
            y62.a();
            za1 za1VarB = y62.b();
            za1VarB.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = za1VarB.i.values().iterator();
            if (it.hasNext()) {
                throw pk4.i(it);
            }
            if (arrayList.contains(u62Var)) {
                Iterator it2 = map.values().iterator();
                if (it2.hasNext()) {
                    throw pk4.i(it2);
                }
                return null;
            }
        }
        p62 p62Var2 = (p62) this.b.get(x62Var.c);
        if (p62Var2 != null) {
            return p62Var2;
        }
        Iterator it3 = map.values().iterator();
        if (it3.hasNext()) {
            throw pk4.i(it3);
        }
        return p62Var2;
    }

    public final void f() {
        p62 p62VarD;
        if (this.c.v.isEmpty()) {
            return;
        }
        List<x62> listUnmodifiableList = Collections.unmodifiableList(this.c.v);
        HashSet hashSet = new HashSet();
        Iterator it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            hashSet.add(((x62) it.next()).c);
        }
        HashMap map = this.b;
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            if (!hashSet.contains(entry.getKey())) {
                p62 p62Var = (p62) entry.getValue();
                p62Var.h(0);
                p62Var.d();
                it2.remove();
            }
        }
        for (x62 x62Var : listUnmodifiableList) {
            if (!map.containsKey(x62Var.c) && (p62VarD = x62Var.a().d(x62Var.b, this.c.b)) != null) {
                p62VarD.e();
                map.put(x62Var.c, p62VarD);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        if (r0 != 2) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(defpackage.x62 r6, int r7, boolean r8) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za1.g(x62, int, boolean):void");
    }

    public final void h(x62 x62Var, int i, boolean z) {
        gv gvVar;
        String str;
        if (this.c == x62Var) {
            return;
        }
        boolean z2 = x62Var == this.s;
        if (this.t != null && z2) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            StringBuilder sb = new StringBuilder("- Stacktrace: [");
            int i2 = 3;
            while (i2 < stackTrace.length) {
                StackTraceElement stackTraceElement = stackTrace[i2];
                sb.append(stackTraceElement.getClassName());
                sb.append(".");
                sb.append(stackTraceElement.getMethodName());
                sb.append(":");
                sb.append(stackTraceElement.getLineNumber());
                i2++;
                if (i2 < stackTrace.length) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            x62 x62Var2 = this.c;
            if (x62Var2 != null) {
                Locale locale = Locale.US;
                String str2 = x62Var2.d;
                y62.a();
                str = str2 + "(BT=" + (y62.b().t == x62Var2) + ", syncMediaRoute1Provider=" + z + ")";
            } else {
                str = null;
            }
            StringBuilder sbS = pk4.s("Changing selection(", str, ") to default while BT is available: pkgName=");
            sbS.append(this.f.getPackageName());
            sbS.append((Object) sb);
            Log.w("AxMediaRouter", sbS.toString());
        }
        if (this.u != null) {
            this.u = null;
            o62 o62Var = this.v;
            if (o62Var != null) {
                o62Var.h(3);
                this.v.d();
                this.v = null;
            }
        }
        if (this.o && (gvVar = x62Var.a.e) != null && gvVar.b) {
            r62 r62VarA = x62Var.a();
            String str3 = x62Var.b;
            Bundle bundle = new Bundle();
            bundle.putString("clientPackageName", this.f.getPackageName());
            o62 o62VarA = r62VarA.a(str3, new q62(bundle));
            if (o62VarA != null) {
                Context context = this.f;
                Executor executorG = Build.VERSION.SDK_INT >= 28 ? be0.g(context) : new ye(new Handler(context.getMainLooper()), 1);
                wa1 wa1Var = this.z;
                synchronized (o62VarA.a) {
                    try {
                        if (executorG == null) {
                            throw new NullPointerException("Executor shouldn't be null");
                        }
                        if (wa1Var == null) {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                        o62VarA.b = executorG;
                        o62VarA.c = wa1Var;
                        ArrayList arrayList = o62VarA.e;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            l62 l62Var = o62VarA.d;
                            ArrayList arrayList2 = o62VarA.e;
                            o62VarA.d = null;
                            o62VarA.e = null;
                            o62VarA.b.execute(new mm0(o62VarA, wa1Var, l62Var, arrayList2, 4));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.u = x62Var;
                this.v = o62VarA;
                o62VarA.e();
                return;
            }
            Log.w("AxMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + x62Var);
        }
        r62 r62VarA2 = x62Var.a();
        String str4 = x62Var.b;
        Bundle bundle2 = new Bundle();
        bundle2.putString("clientPackageName", this.f.getPackageName());
        p62 p62VarC = r62VarA2.c(str4, new q62(bundle2));
        if (p62VarC != null) {
            p62VarC.e();
        }
        if (this.c == null) {
            this.c = x62Var;
            this.d = p62VarC;
            xa1 xa1Var = this.a;
            xa1Var.getClass();
            Message messageObtainMessage = xa1Var.obtainMessage(262, new ya1(null, x62Var, z));
            messageObtainMessage.arg1 = i;
            messageObtainMessage.sendToTarget();
            return;
        }
        v62 v62Var = this.e;
        if (v62Var != null) {
            v62Var.a();
            this.e = null;
        }
        v62 v62Var2 = new v62(this, x62Var, p62VarC, i, z, null, null);
        this.e = v62Var2;
        v62Var2.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za1.i():void");
    }

    public final void j() {
        MediaRouter2.RoutingController routingController;
        x62 x62Var = this.c;
        if (x62Var != null) {
            this.m.getClass();
            if (!x62Var.v.isEmpty() && y62.c != null) {
                y62.b().getClass();
            }
            this.c.getClass();
            this.c.getClass();
            if (this.o && this.c.a() == this.p) {
                p62 p62Var = this.d;
                int i = k62.s;
                if ((p62Var instanceof g62) && (routingController = ((g62) p62Var).g) != null) {
                    routingController.getId();
                }
            }
            Iterator it = this.l.iterator();
            if (it.hasNext()) {
                throw pk4.i(it);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0135 A[LOOP:3: B:54:0x0133->B:55:0x0135, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(defpackage.w62 r20, defpackage.gv r21) {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za1.k(w62, gv):void");
    }

    public final int l(x62 x62Var, l62 l62Var) {
        int iC = x62Var.c(l62Var);
        if (iC != 0) {
            int i = iC & 1;
            xa1 xa1Var = this.a;
            if (i != 0) {
                xa1Var.b(259, x62Var);
            }
            if ((iC & 2) != 0) {
                xa1Var.b(260, x62Var);
            }
            if ((iC & 4) != 0) {
                xa1Var.b(261, x62Var);
            }
        }
        return iC;
    }

    public final void m(boolean z) {
        x62 x62Var = this.s;
        if (x62Var != null && !x62Var.b()) {
            Log.i("AxMediaRouter", "Clearing the default route because it is no longer selectable: " + this.s);
            this.s = null;
        }
        x62 x62Var2 = this.s;
        zs2 zs2Var = this.q;
        ArrayList arrayList = this.h;
        if (x62Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                x62 x62Var3 = (x62) obj;
                if (x62Var3.a() == zs2Var && x62Var3.b.equals("DEFAULT_ROUTE") && x62Var3.b()) {
                    this.s = x62Var3;
                    Log.i("AxMediaRouter", "Found default route: " + this.s);
                    break;
                }
            }
        }
        x62 x62Var4 = this.t;
        if (x62Var4 != null && !x62Var4.b()) {
            Log.i("AxMediaRouter", "Clearing the bluetooth route because it is no longer selectable: " + this.t);
            this.t = null;
        }
        if (this.t == null) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                Object obj2 = arrayList.get(i2);
                i2++;
                x62 x62Var5 = (x62) obj2;
                if (x62Var5.a() == zs2Var && x62Var5.d("android.media.intent.category.LIVE_AUDIO") && !x62Var5.d("android.media.intent.category.LIVE_VIDEO") && x62Var5.b()) {
                    this.t = x62Var5;
                    Log.i("AxMediaRouter", "Found bluetooth route: " + this.t);
                    break;
                }
            }
        }
        x62 x62Var6 = this.c;
        if (x62Var6 == null || !x62Var6.g) {
            Log.i("AxMediaRouter", "Unselecting the current route because it is no longer selectable: " + this.c);
            h(c(), 0, true);
            return;
        }
        if (z) {
            f();
            j();
        }
    }
}
