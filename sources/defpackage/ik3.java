package defpackage;

import android.util.Log;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ik3 {
    public final xh3 a;
    public final qh3 b;
    public final ph3 c;
    public final e04 d;
    public final kk0 e;
    public final kx2 f;
    public final ye0 g;
    public gh3 h;
    public boolean i;
    public boolean j;
    public String k;

    public ik3(xh3 xh3Var, qh3 qh3Var, ph3 ph3Var, e04 e04Var, kk0 kk0Var, kx2 kx2Var, ye0 ye0Var) {
        xh3Var.getClass();
        qh3Var.getClass();
        ph3Var.getClass();
        e04Var.getClass();
        kk0Var.getClass();
        kx2Var.getClass();
        ye0Var.getClass();
        this.a = xh3Var;
        this.b = qh3Var;
        this.c = ph3Var;
        this.d = e04Var;
        this.e = kk0Var;
        this.f = kx2Var;
        this.g = ye0Var;
        this.k = "";
        mk5.T(wx4.e(ye0Var), null, new ek3(this, null, 0), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.ik3 r4, java.lang.String r5, defpackage.fk3 r6, defpackage.ee0 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof defpackage.hk3
            if (r0 == 0) goto L13
            r0 = r7
            hk3 r0 = (defpackage.hk3) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            hk3 r0 = new hk3
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.v
            int r1 = r0.x
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            fk3 r6 = r0.u
            java.lang.String r5 = r0.t
            defpackage.wx4.L(r7)
            goto L50
        L2a:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r2
        L30:
            defpackage.wx4.L(r7)
            java.lang.String r7 = r4.k
            boolean r7 = defpackage.um1.d(r7, r5)
            if (r7 == 0) goto L3d
            goto Lb5
        L3d:
            r4.k = r5
            x11 r4 = defpackage.x11.a
            r0.t = r5
            r0.u = r6
            r0.x = r3
            java.lang.Object r7 = r4.b(r0)
            lf0 r4 = defpackage.lf0.a
            if (r7 != r4) goto L50
            return r4
        L50:
            java.util.Map r7 = (java.util.Map) r7
            java.util.Collection r4 = r7.values()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L5c:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto Lb5
            java.lang.Object r7 = r4.next()
            com.google.firebase.crashlytics.internal.common.CrashlyticsAppQualitySessionsSubscriber r7 = (com.google.firebase.crashlytics.internal.common.CrashlyticsAppQualitySessionsSubscriber) r7
            uh3 r0 = new uh3
            r0.<init>(r5)
            r7.onSessionChanged(r0)
            int r0 = r6.ordinal()
            java.lang.String r1 = "Notified "
            if (r0 == 0) goto L97
            if (r0 != r3) goto L93
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            th3 r7 = r7.getSessionSubscriberName()
            r0.append(r7)
            java.lang.String r7 = " of new fallback session "
            r0.append(r7)
            r0.append(r5)
            java.lang.String r7 = r0.toString()
            goto Laf
        L93:
            defpackage.ki4.a()
            return r2
        L97:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            th3 r7 = r7.getSessionSubscriberName()
            r0.append(r7)
            java.lang.String r7 = " of new session "
            r0.append(r7)
            r0.append(r5)
            java.lang.String r7 = r0.toString()
        Laf:
            java.lang.String r0 = "FirebaseSessions"
            android.util.Log.d(r0, r7)
            goto L5c
        Lb5:
            y44 r4 = defpackage.y44.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik3.a(ik3, java.lang.String, fk3, ee0):java.lang.Object");
    }

    public final void b() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        mk5.T(wx4.e(this.g), null, new ek3(this, null, 1), 3);
    }

    public final void c() {
        this.i = true;
        gh3 gh3Var = this.h;
        if (gh3Var == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        ee0 ee0Var = null;
        if (gh3Var == null) {
            um1.w("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (e(gh3Var) || d(gh3Var)) {
            mk5.T(wx4.e(this.g), null, new i5(this, gh3Var, ee0Var, 26), 3);
        }
    }

    public final boolean d(gh3 gh3Var) {
        Map map = gh3Var.c;
        boolean z = true;
        kx2 kx2Var = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + kx2Var.a());
            return true;
        }
        kx2Var.getClass();
        ix2 ix2Var = (ix2) map.get(kx2Var.a());
        if (ix2Var != null && ix2Var.a == kx2Var.c && um1.d(ix2Var.b, (String) kx2Var.d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + kx2Var.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(defpackage.gh3 r11) {
        /*
            r10 = this;
            d04 r0 = r11.b
            kh3 r11 = r11.a
            java.lang.String r1 = "Session "
            java.lang.String r2 = "FirebaseSessions"
            r3 = 0
            if (r0 == 0) goto L77
            e04 r4 = r10.d
            r4.getClass()
            d04 r4 = defpackage.e04.a()
            int r5 = defpackage.es0.d
            long r4 = r4.a
            long r6 = r0.a
            long r4 = r4 - r6
            gs0 r0 = defpackage.gs0.MILLISECONDS
            long r4 = defpackage.as4.H(r4, r0)
            xh3 r10 = r10.a
            ii3 r0 = r10.a
            es0 r0 = r0.c()
            r6 = 0
            if (r0 == 0) goto L3a
            long r8 = r0.a
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 <= 0) goto L3a
            boolean r0 = defpackage.es0.f(r8)
            if (r0 != 0) goto L3a
            goto L57
        L3a:
            ii3 r10 = r10.b
            es0 r10 = r10.c()
            if (r10 == 0) goto L4f
            long r8 = r10.a
            int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 <= 0) goto L4f
            boolean r10 = defpackage.es0.f(r8)
            if (r10 != 0) goto L4f
            goto L57
        L4f:
            r10 = 30
            gs0 r0 = defpackage.gs0.MINUTES
            long r8 = defpackage.as4.G(r10, r0)
        L57:
            int r10 = defpackage.es0.c(r4, r8)
            if (r10 <= 0) goto L5e
            r3 = 1
        L5e:
            if (r3 == 0) goto L76
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r1)
            java.lang.String r11 = r11.a
            r10.append(r11)
            java.lang.String r11 = " is expired"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            android.util.Log.d(r2, r10)
        L76:
            return r3
        L77:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r1)
            java.lang.String r11 = r11.a
            r10.append(r11)
            java.lang.String r11 = " has not backgrounded yet"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            android.util.Log.d(r2, r10)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik3.e(gh3):boolean");
    }
}
