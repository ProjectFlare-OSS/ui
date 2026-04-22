package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ug1 implements tx0 {
    public static final List g = k74.j("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = k74.j("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final t13 a;
    public final v13 b;
    public final tg1 c;
    public volatile ah1 d;
    public final wy2 e;
    public volatile boolean f;

    public ug1(sh2 sh2Var, t13 t13Var, v13 v13Var, tg1 tg1Var) {
        sh2Var.getClass();
        tg1Var.getClass();
        this.a = t13Var;
        this.b = v13Var;
        this.c = tg1Var;
        List list = sh2Var.r;
        wy2 wy2Var = wy2.f;
        this.e = list.contains(wy2Var) ? wy2Var : wy2.e;
    }

    @Override // defpackage.tx0
    public final ap3 a(a73 a73Var) {
        ah1 ah1Var = this.d;
        ah1Var.getClass();
        return ah1Var.i;
    }

    @Override // defpackage.tx0
    public final void b() {
        ah1 ah1Var = this.d;
        ah1Var.getClass();
        ah1Var.f().close();
    }

    @Override // defpackage.tx0
    public final dm3 c(s53 s53Var, long j) {
        s53Var.getClass();
        ah1 ah1Var = this.d;
        ah1Var.getClass();
        return ah1Var.f();
    }

    @Override // defpackage.tx0
    public final void cancel() {
        this.f = true;
        ah1 ah1Var = this.d;
        if (ah1Var != null) {
            ah1Var.e(9);
        }
    }

    @Override // defpackage.tx0
    public final long d(a73 a73Var) {
        if (dh1.a(a73Var)) {
            return k74.i(a73Var);
        }
        return 0L;
    }

    @Override // defpackage.tx0
    public final y63 e(boolean z) throws IOException {
        ge1 ge1Var;
        ah1 ah1Var = this.d;
        if (ah1Var == null) {
            zz0.j("stream wasn't created");
            return null;
        }
        synchronized (ah1Var) {
            ah1Var.k.h();
            while (ah1Var.g.isEmpty() && ah1Var.m == 0) {
                try {
                    try {
                        ah1Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    ah1Var.k.k();
                    throw th;
                }
            }
            ah1Var.k.k();
            if (ah1Var.g.isEmpty()) {
                IOException iOException = ah1Var.n;
                if (iOException != null) {
                    throw iOException;
                }
                int i = ah1Var.m;
                if (i != 0) {
                    throw new ur3(i);
                }
                throw null;
            }
            Object objRemoveFirst = ah1Var.g.removeFirst();
            objRemoveFirst.getClass();
            ge1Var = (ge1) objRemoveFirst;
        }
        wy2 wy2Var = this.e;
        wy2Var.getClass();
        ArrayList arrayList = new ArrayList(20);
        int size = ge1Var.size();
        ve veVarF = null;
        for (int i2 = 0; i2 < size; i2++) {
            String strB = ge1Var.b(i2);
            String strD = ge1Var.d(i2);
            if (um1.d(strB, ":status")) {
                veVarF = rx.F("HTTP/1.1 " + strD);
            } else if (!h.contains(strB)) {
                strB.getClass();
                strD.getClass();
                arrayList.add(strB);
                arrayList.add(bs3.i0(strD).toString());
            }
        }
        if (veVarF == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        y63 y63Var = new y63();
        y63Var.b = wy2Var;
        y63Var.c = veVarF.b;
        y63Var.d = (String) veVarF.d;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        te2 te2Var = new te2(25);
        ArrayList arrayList2 = (ArrayList) te2Var.b;
        arrayList2.getClass();
        strArr.getClass();
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        arrayList2.addAll(listAsList);
        y63Var.f = te2Var;
        if (z && y63Var.c == 100) {
            return null;
        }
        return y63Var;
    }

    @Override // defpackage.tx0
    public final t13 f() {
        return this.a;
    }

    @Override // defpackage.tx0
    public final void g(s53 s53Var) throws IOException {
        int i;
        ah1 ah1Var;
        boolean z;
        s53Var.getClass();
        if (this.d != null) {
            return;
        }
        boolean z2 = s53Var.d != null;
        ge1 ge1Var = s53Var.c;
        ArrayList arrayList = new ArrayList(ge1Var.size() + 4);
        arrayList.add(new be1(be1.f, s53Var.b));
        ly lyVar = be1.g;
        ih1 ih1Var = s53Var.a;
        ih1Var.getClass();
        String strB = ih1Var.b();
        String strD = ih1Var.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new be1(lyVar, strB));
        String strA = ge1Var.a("Host");
        if (strA != null) {
            arrayList.add(new be1(be1.i, strA));
        }
        arrayList.add(new be1(be1.h, ih1Var.a));
        int size = ge1Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strB2 = ge1Var.b(i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strB2.toLowerCase(locale);
            lowerCase.getClass();
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && um1.d(ge1Var.d(i2), "trailers"))) {
                arrayList.add(new be1(lowerCase, ge1Var.d(i2)));
            }
        }
        tg1 tg1Var = this.c;
        tg1Var.getClass();
        boolean z3 = !z2;
        synchronized (tg1Var.w) {
            synchronized (tg1Var) {
                try {
                    if (tg1Var.e > 1073741823) {
                        tg1Var.e(8);
                    }
                    if (tg1Var.f) {
                        throw new qb0();
                    }
                    i = tg1Var.e;
                    tg1Var.e = i + 2;
                    ah1Var = new ah1(i, tg1Var, z3, false, null);
                    z = !z2 || tg1Var.t >= tg1Var.u || ah1Var.e >= ah1Var.f;
                    if (ah1Var.h()) {
                        tg1Var.b.put(Integer.valueOf(i), ah1Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            tg1Var.w.h(z3, i, arrayList);
        }
        if (z) {
            tg1Var.w.flush();
        }
        this.d = ah1Var;
        boolean z4 = this.f;
        ah1 ah1Var2 = this.d;
        if (z4) {
            ah1Var2.getClass();
            ah1Var2.e(9);
            zz0.j("Canceled");
        } else {
            ah1Var2.getClass();
            ah1Var2.k.g(this.b.g);
            ah1 ah1Var3 = this.d;
            ah1Var3.getClass();
            ah1Var3.l.g(this.b.h);
        }
    }

    @Override // defpackage.tx0
    public final void h() {
        this.c.flush();
    }
}
