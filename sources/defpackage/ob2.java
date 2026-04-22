package defpackage;

import java.io.EOFException;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ob2 extends v53 {
    public static final e72 e;
    public static final e72 f;
    public static final byte[] g;
    public static final byte[] h;
    public static final byte[] i;
    public final ly a;
    public final List b;
    public final e72 c;
    public long d;

    static {
        Pattern pattern = e72.d;
        e = jw.o("multipart/mixed");
        jw.o("multipart/alternative");
        jw.o("multipart/digest");
        jw.o("multipart/parallel");
        f = jw.o("multipart/form-data");
        g = new byte[]{58, 32};
        h = new byte[]{13, 10};
        i = new byte[]{45, 45};
    }

    public ob2(ly lyVar, e72 e72Var, List list) {
        lyVar.getClass();
        e72Var.getClass();
        this.a = lyVar;
        this.b = list;
        Pattern pattern = e72.d;
        this.c = jw.o(e72Var + "; boundary=" + lyVar.h());
        this.d = -1L;
    }

    @Override // defpackage.v53
    public final long a() throws EOFException {
        long j = this.d;
        if (j != -1) {
            return j;
        }
        long jD = d(null, true);
        this.d = jD;
        return jD;
    }

    @Override // defpackage.v53
    public final e72 b() {
        return this.c;
    }

    @Override // defpackage.v53
    public final void c(ox oxVar) throws EOFException {
        oxVar.getClass();
        d(oxVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d(ox oxVar, boolean z) throws EOFException {
        ex exVar;
        ox exVar2;
        if (z) {
            exVar2 = new ex();
            exVar = exVar2;
        } else {
            exVar = 0;
            exVar2 = oxVar;
        }
        List list = this.b;
        int size = list.size();
        long j = 0;
        int i2 = 0;
        while (true) {
            ly lyVar = this.a;
            byte[] bArr = i;
            byte[] bArr2 = h;
            if (i2 >= size) {
                exVar2.getClass();
                exVar2.write(bArr);
                exVar2.S(lyVar);
                exVar2.write(bArr);
                exVar2.write(bArr2);
                if (!z) {
                    return j;
                }
                exVar.getClass();
                long j2 = j + exVar.b;
                exVar.c();
                return j2;
            }
            nb2 nb2Var = (nb2) list.get(i2);
            ge1 ge1Var = nb2Var.a;
            v53 v53Var = nb2Var.b;
            exVar2.getClass();
            exVar2.write(bArr);
            exVar2.S(lyVar);
            exVar2.write(bArr2);
            int size2 = ge1Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                exVar2.x(ge1Var.b(i3)).write(g).x(ge1Var.d(i3)).write(bArr2);
            }
            e72 e72VarB = v53Var.b();
            if (e72VarB != null) {
                exVar2.x("Content-Type: ").x(e72VarB.a).write(bArr2);
            }
            long jA = v53Var.a();
            if (jA != -1) {
                exVar2.x("Content-Length: ").P(jA).write(bArr2);
            } else if (z) {
                exVar.getClass();
                exVar.c();
                return -1L;
            }
            exVar2.write(bArr2);
            if (z) {
                j += jA;
            } else {
                v53Var.c(exVar2);
            }
            exVar2.write(bArr2);
            i2++;
        }
    }
}
