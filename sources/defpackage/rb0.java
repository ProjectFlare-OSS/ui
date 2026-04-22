package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rb0 {
    public static final rb0 e;
    public static final rb0 f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        g30 g30Var = g30.r;
        g30 g30Var2 = g30.s;
        g30 g30Var3 = g30.t;
        g30 g30Var4 = g30.l;
        g30 g30Var5 = g30.n;
        g30 g30Var6 = g30.m;
        g30 g30Var7 = g30.o;
        g30 g30Var8 = g30.q;
        g30 g30Var9 = g30.p;
        g30[] g30VarArr = {g30Var, g30Var2, g30Var3, g30Var4, g30Var5, g30Var6, g30Var7, g30Var8, g30Var9};
        g30[] g30VarArr2 = {g30Var, g30Var2, g30Var3, g30Var4, g30Var5, g30Var6, g30Var7, g30Var8, g30Var9, g30.j, g30.k, g30.h, g30.i, g30.f, g30.g, g30.e};
        du duVar = new du(1);
        duVar.b((g30[]) Arrays.copyOf(g30VarArr, 9));
        p04 p04Var = p04.b;
        p04 p04Var2 = p04.c;
        duVar.d(p04Var, p04Var2);
        duVar.b = true;
        duVar.a();
        du duVar2 = new du(1);
        duVar2.b((g30[]) Arrays.copyOf(g30VarArr2, 16));
        duVar2.d(p04Var, p04Var2);
        duVar2.b = true;
        e = duVar2.a();
        du duVar3 = new du(1);
        duVar3.b((g30[]) Arrays.copyOf(g30VarArr2, 16));
        duVar3.d(p04Var, p04Var2, p04.d, p04.e);
        duVar3.b = true;
        duVar3.a();
        f = new rb0(false, false, null, null);
    }

    public rb0(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(g30.b.n(str));
        }
        return l50.e0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !k74.h(strArr, sSLSocket.getEnabledProtocols(), zd2.b)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || k74.h(strArr2, sSLSocket.getEnabledCipherSuites(), g30.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(rx.w(str));
        }
        return l50.e0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rb0)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        rb0 rb0Var = (rb0) obj;
        boolean z = rb0Var.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, rb0Var.c) && Arrays.equals(this.d, rb0Var.d) && this.b == rb0Var.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
