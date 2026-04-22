package defpackage;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xz4 implements ob1, pb1 {
    public final gh b;
    public final oh c;
    public final dx0 d;
    public final int g;
    public final h05 h;
    public boolean i;
    public final /* synthetic */ qb1 m;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList j = new ArrayList();
    public pb0 k = null;
    public int l = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public xz4(qb1 qb1Var, kb1 kb1Var) {
        this.m = qb1Var;
        i43 i43Var = qb1Var.n;
        Looper looper = i43Var.getLooper();
        s15 s15VarB = kb1Var.b();
        q7 q7Var = new q7((String) s15VarB.c, (String) s15VarB.d, (am) s15VarB.b);
        rd rdVar = (rd) kb1Var.c.b;
        n95.j(rdVar);
        gh ghVarH = rdVar.h(kb1Var.a, looper, q7Var, kb1Var.d, this, this);
        String str = kb1Var.b;
        if (str != null && (ghVarH instanceof ir)) {
            ((ir) ghVarH).setAttributionTag(str);
        }
        if (str != null && (ghVarH instanceof eg2)) {
            nm4.m(ghVarH);
            throw null;
        }
        this.b = ghVarH;
        this.c = kb1Var.e;
        this.d = new dx0();
        this.g = kb1Var.g;
        if (!ghVarH.requiresSignIn()) {
            this.h = null;
            return;
        }
        Context context = qb1Var.e;
        s15 s15VarB2 = kb1Var.b();
        this.h = new h05(context, i43Var, new q7((String) s15VarB2.c, (String) s15VarB2.d, (am) s15VarB2.b));
    }

    public final void a(pb0 pb0Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else if (it.next() != null) {
            ki4.p();
        } else {
            if (mk5.A(pb0Var, pb0.k)) {
                this.b.getEndpointPackageName();
            }
            throw null;
        }
    }

    public final void b(Status status) {
        n95.f(this.m.n);
        c(status, null, false);
    }

    public final void c(Status status, Exception exc, boolean z) {
        n95.f(this.m.n);
        if ((status == null) == (exc == null)) {
            xw.l("Status XOR exception should be null");
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            s05 s05Var = (s05) it.next();
            if (!z || s05Var.a == 2) {
                if (status != null) {
                    s05Var.a(status);
                } else {
                    s05Var.b(exc);
                }
                it.remove();
            }
        }
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            s05 s05Var = (s05) arrayList.get(i);
            if (!this.b.isConnected()) {
                return;
            }
            if (h(s05Var)) {
                linkedList.remove(s05Var);
            }
        }
    }

    public final void e() {
        qb1 qb1Var = this.m;
        n95.f(qb1Var.n);
        this.k = null;
        a(pb0.k);
        i43 i43Var = qb1Var.n;
        if (this.i) {
            oh ohVar = this.c;
            i43Var.removeMessages(11, ohVar);
            i43Var.removeMessages(9, ohVar);
            this.i = false;
        }
        Iterator it = this.f.values().iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
        d();
        g();
    }

    public final void f(int i) {
        qb1 qb1Var = this.m;
        i43 i43Var = qb1Var.n;
        n95.f(qb1Var.n);
        this.k = null;
        this.i = true;
        String lastDisconnectMessage = this.b.getLastDisconnectMessage();
        dx0 dx0Var = this.d;
        dx0Var.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (lastDisconnectMessage != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(lastDisconnectMessage);
        }
        dx0Var.d(true, new Status(20, sb.toString(), null, null));
        oh ohVar = this.c;
        i43Var.sendMessageDelayed(Message.obtain(i43Var, 9, ohVar), 5000L);
        i43Var.sendMessageDelayed(Message.obtain(i43Var, 11, ohVar), 120000L);
        ((SparseIntArray) qb1Var.g.b).clear();
        Iterator it = this.f.values().iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
    }

    public final void g() {
        qb1 qb1Var = this.m;
        i43 i43Var = qb1Var.n;
        oh ohVar = this.c;
        i43Var.removeMessages(12, ohVar);
        i43Var.sendMessageDelayed(i43Var.obtainMessage(12, ohVar), qb1Var.a);
    }

    public final boolean h(s05 s05Var) {
        fz0 fz0Var;
        if (!(s05Var instanceof b05)) {
            dx0 dx0Var = this.d;
            gh ghVar = this.b;
            s05Var.d(dx0Var, ghVar.requiresSignIn());
            try {
                s05Var.c(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                ghVar.disconnect("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        b05 b05Var = (b05) s05Var;
        fz0[] fz0VarArrG = b05Var.g(this);
        if (fz0VarArrG == null || fz0VarArrG.length == 0) {
            fz0Var = null;
        } else {
            fz0[] availableFeatures = this.b.getAvailableFeatures();
            if (availableFeatures == null) {
                availableFeatures = new fz0[0];
            }
            xl xlVar = new xl(availableFeatures.length);
            for (fz0 fz0Var2 : availableFeatures) {
                xlVar.put(fz0Var2.f, Long.valueOf(fz0Var2.B()));
            }
            int length = fz0VarArrG.length;
            for (int i = 0; i < length; i++) {
                fz0Var = fz0VarArrG[i];
                Long l = (Long) xlVar.get(fz0Var.f);
                if (l == null || l.longValue() < fz0Var.B()) {
                    break;
                }
            }
            fz0Var = null;
        }
        if (fz0Var == null) {
            dx0 dx0Var2 = this.d;
            gh ghVar2 = this.b;
            s05Var.d(dx0Var2, ghVar2.requiresSignIn());
            try {
                s05Var.c(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                ghVar2.disconnect("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Log.w("GoogleApiManager", this.b.getClass().getName() + " could not execute call because it requires feature (" + fz0Var.f + ", " + fz0Var.B() + ").");
        if (!this.m.o || !b05Var.f(this)) {
            b05Var.b(new i64(fz0Var));
            return true;
        }
        yz4 yz4Var = new yz4(this.c, fz0Var);
        int iIndexOf = this.j.indexOf(yz4Var);
        ArrayList arrayList = this.j;
        if (iIndexOf >= 0) {
            yz4 yz4Var2 = (yz4) arrayList.get(iIndexOf);
            this.m.n.removeMessages(15, yz4Var2);
            i43 i43Var = this.m.n;
            i43Var.sendMessageDelayed(Message.obtain(i43Var, 15, yz4Var2), 5000L);
            return false;
        }
        arrayList.add(yz4Var);
        i43 i43Var2 = this.m.n;
        i43Var2.sendMessageDelayed(Message.obtain(i43Var2, 15, yz4Var), 5000L);
        i43 i43Var3 = this.m.n;
        i43Var3.sendMessageDelayed(Message.obtain(i43Var3, 16, yz4Var), 120000L);
        pb0 pb0Var = new pb0(2, null, null);
        if (!i(pb0Var)) {
            this.m.c(pb0Var, this.g);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r5.get() == null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(defpackage.pb0 r6) {
        /*
            r5 = this;
            java.lang.Object r0 = defpackage.qb1.r
            monitor-enter(r0)
            qb1 r1 = r5.m     // Catch: java.lang.Throwable -> L47
            tz4 r2 = r1.k     // Catch: java.lang.Throwable -> L47
            r3 = 0
            if (r2 == 0) goto L49
            am r1 = r1.l     // Catch: java.lang.Throwable -> L47
            oh r2 = r5.c     // Catch: java.lang.Throwable -> L47
            boolean r1 = r1.contains(r2)     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L49
            qb1 r1 = r5.m     // Catch: java.lang.Throwable -> L47
            tz4 r1 = r1.k     // Catch: java.lang.Throwable -> L47
            int r5 = r5.g     // Catch: java.lang.Throwable -> L47
            r1.getClass()     // Catch: java.lang.Throwable -> L47
            v05 r2 = new v05     // Catch: java.lang.Throwable -> L47
            r2.<init>(r6, r5)     // Catch: java.lang.Throwable -> L47
        L22:
            java.util.concurrent.atomic.AtomicReference r5 = r1.c     // Catch: java.lang.Throwable -> L47
        L24:
            r6 = 0
            boolean r6 = r5.compareAndSet(r6, r2)     // Catch: java.lang.Throwable -> L47
            if (r6 == 0) goto L38
            i43 r5 = r1.d     // Catch: java.lang.Throwable -> L47
            t91 r6 = new t91     // Catch: java.lang.Throwable -> L47
            r4 = 13
            r6.<init>(r4, r1, r2, r3)     // Catch: java.lang.Throwable -> L47
            r5.post(r6)     // Catch: java.lang.Throwable -> L47
            goto L44
        L38:
            java.lang.Object r6 = r5.get()     // Catch: java.lang.Throwable -> L47
            if (r6 == 0) goto L24
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L47
            if (r5 == 0) goto L22
        L44:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            r5 = 1
            return r5
        L47:
            r5 = move-exception
            goto L4b
        L49:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            return r3
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz4.i(pb0):boolean");
    }

    public final void j() {
        qb1 qb1Var = this.m;
        n95.f(qb1Var.n);
        gh ghVar = this.b;
        if (ghVar.isConnected() || ghVar.isConnecting()) {
            return;
        }
        try {
            ps3 ps3Var = qb1Var.g;
            Context context = qb1Var.e;
            SparseIntArray sparseIntArray = (SparseIntArray) ps3Var.b;
            n95.j(context);
            int iB = 0;
            if (ghVar.requiresGooglePlayServices()) {
                int minApkVersion = ghVar.getMinApkVersion();
                int i = ((SparseIntArray) ps3Var.b).get(minApkVersion, -1);
                if (i != -1) {
                    iB = i;
                } else {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= sparseIntArray.size()) {
                            iB = -1;
                            break;
                        }
                        int iKeyAt = sparseIntArray.keyAt(i2);
                        if (iKeyAt > minApkVersion && sparseIntArray.get(iKeyAt) == 0) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (iB == -1) {
                        iB = ((mb1) ps3Var.c).b(context, minApkVersion);
                    }
                    sparseIntArray.put(minApkVersion, iB);
                }
            }
            if (iB != 0) {
                pb0 pb0Var = new pb0(iB, null, null);
                Log.w("GoogleApiManager", "The service for " + ghVar.getClass().getName() + " is not available: " + pb0Var.toString());
                l(pb0Var, null);
                return;
            }
            nv1 nv1Var = new nv1(qb1Var, ghVar, this.c);
            if (ghVar.requiresSignIn()) {
                h05 h05Var = this.h;
                n95.j(h05Var);
                Handler handler = h05Var.c;
                q7 q7Var = h05Var.f;
                kl3 kl3Var = h05Var.g;
                if (kl3Var != null) {
                    kl3Var.disconnect();
                }
                q7Var.f = Integer.valueOf(System.identityHashCode(h05Var));
                h05Var.g = (kl3) h05Var.d.h(h05Var.b, handler.getLooper(), q7Var, (ll3) q7Var.e, h05Var, h05Var);
                h05Var.h = nv1Var;
                Set set = h05Var.e;
                if (set == null || set.isEmpty()) {
                    handler.post(new wz4(2, h05Var));
                } else {
                    kl3 kl3Var2 = h05Var.g;
                    kl3Var2.getClass();
                    kl3Var2.connect(new te2(kl3Var2));
                }
            }
            try {
                ghVar.connect(nv1Var);
            } catch (SecurityException e) {
                l(new pb0(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            l(new pb0(10, null, null), e2);
        }
    }

    public final void k(s05 s05Var) {
        n95.f(this.m.n);
        boolean zIsConnected = this.b.isConnected();
        LinkedList linkedList = this.a;
        if (zIsConnected) {
            if (h(s05Var)) {
                g();
                return;
            } else {
                linkedList.add(s05Var);
                return;
            }
        }
        linkedList.add(s05Var);
        pb0 pb0Var = this.k;
        if (pb0Var == null || pb0Var.g == 0 || pb0Var.h == null) {
            j();
        } else {
            l(pb0Var, null);
        }
    }

    public final void l(pb0 pb0Var, RuntimeException runtimeException) {
        kl3 kl3Var;
        n95.f(this.m.n);
        h05 h05Var = this.h;
        if (h05Var != null && (kl3Var = h05Var.g) != null) {
            kl3Var.disconnect();
        }
        n95.f(this.m.n);
        this.k = null;
        ((SparseIntArray) this.m.g.b).clear();
        a(pb0Var);
        if ((this.b instanceof w05) && pb0Var.g != 24) {
            qb1 qb1Var = this.m;
            qb1Var.b = true;
            i43 i43Var = qb1Var.n;
            i43Var.sendMessageDelayed(i43Var.obtainMessage(19), 300000L);
        }
        if (pb0Var.g == 4) {
            b(qb1.q);
            return;
        }
        if (this.a.isEmpty()) {
            this.k = pb0Var;
            return;
        }
        qb1 qb1Var2 = this.m;
        if (runtimeException != null) {
            n95.f(qb1Var2.n);
            c(null, runtimeException, false);
            return;
        }
        boolean z = qb1Var2.o;
        oh ohVar = this.c;
        if (!z) {
            b(qb1.d(ohVar, pb0Var));
            return;
        }
        c(qb1.d(ohVar, pb0Var), null, true);
        if (this.a.isEmpty() || i(pb0Var) || this.m.c(pb0Var, this.g)) {
            return;
        }
        if (pb0Var.g == 18) {
            this.i = true;
        }
        if (!this.i) {
            b(qb1.d(this.c, pb0Var));
            return;
        }
        qb1 qb1Var3 = this.m;
        oh ohVar2 = this.c;
        i43 i43Var2 = qb1Var3.n;
        i43Var2.sendMessageDelayed(Message.obtain(i43Var2, 9, ohVar2), 5000L);
    }

    public final void m(pb0 pb0Var) {
        n95.f(this.m.n);
        gh ghVar = this.b;
        ghVar.disconnect("onSignInFailed for " + ghVar.getClass().getName() + " with " + String.valueOf(pb0Var));
        l(pb0Var, null);
    }

    public final void n() {
        n95.f(this.m.n);
        Status status = qb1.p;
        b(status);
        this.d.d(false, status);
        for (ry1 ry1Var : (ry1[]) this.f.keySet().toArray(new ry1[0])) {
            k(new q05(new hx3()));
        }
        a(new pb0(4, null, null));
        gh ghVar = this.b;
        if (ghVar.isConnected()) {
            ghVar.onUserSignOut(new gj2(this));
        }
    }

    @Override // defpackage.pb1
    public final void onConnectionFailed(pb0 pb0Var) {
        l(pb0Var, null);
    }

    @Override // defpackage.ob1
    public final void onConnectionSuspended(int i) {
        Looper looperMyLooper = Looper.myLooper();
        i43 i43Var = this.m.n;
        if (looperMyLooper == i43Var.getLooper()) {
            f(i);
        } else {
            i43Var.post(new vr(i, 6, this));
        }
    }

    @Override // defpackage.ob1
    public final void u() {
        Looper looperMyLooper = Looper.myLooper();
        i43 i43Var = this.m.n;
        if (looperMyLooper == i43Var.getLooper()) {
            e();
        } else {
            i43Var.post(new wz4(0, this));
        }
    }
}
