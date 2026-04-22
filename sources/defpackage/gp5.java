package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gp5 implements Cloneable {
    public final mp5 a;
    public mp5 b;

    public gp5(mp5 mp5Var) {
        this.a = mp5Var;
        if (mp5Var.e()) {
            xw.l("Default instance must be immutable.");
            throw null;
        }
        this.b = (mp5) mp5Var.n(4);
    }

    public static void a(int i, List list) {
        int size = list.size() - i;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String string = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    public final void c() {
        if (this.b.e()) {
            return;
        }
        mp5 mp5Var = (mp5) this.a.n(4);
        kr5.c.a(mp5Var.getClass()).a(mp5Var, this.b);
        this.b = mp5Var;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final gp5 clone() {
        gp5 gp5Var = (gp5) this.a.n(5);
        boolean zE = this.b.e();
        mp5 mp5Var = this.b;
        if (zE) {
            mp5Var.getClass();
            kr5.c.a(mp5Var.getClass()).e(mp5Var);
            mp5Var.f();
            mp5Var = this.b;
        }
        gp5Var.b = mp5Var;
        return gp5Var;
    }

    public final mp5 f() {
        boolean zE = this.b.e();
        mp5 mp5Var = this.b;
        if (zE) {
            mp5Var.getClass();
            kr5.c.a(mp5Var.getClass()).e(mp5Var);
            mp5Var.f();
            mp5Var = this.b;
        }
        mp5Var.getClass();
        boolean zB = true;
        byte bByteValue = ((Byte) mp5Var.n(1)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                zB = false;
            } else {
                zB = kr5.c.a(mp5Var.getClass()).b(mp5Var);
                mp5Var.n(2);
            }
        }
        if (zB) {
            return mp5Var;
        }
        throw new x70("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final void g(mp5 mp5Var) {
        mp5 mp5Var2 = this.a;
        if (mp5Var2.equals(mp5Var)) {
            return;
        }
        if (!this.b.e()) {
            mp5 mp5Var3 = (mp5) mp5Var2.n(4);
            kr5.c.a(mp5Var3.getClass()).a(mp5Var3, this.b);
            this.b = mp5Var3;
        }
        mp5 mp5Var4 = this.b;
        kr5.c.a(mp5Var4.getClass()).a(mp5Var4, mp5Var);
    }

    public final void h(byte[] bArr, int i, oo5 oo5Var) throws dq5 {
        if (!this.b.e()) {
            mp5 mp5Var = (mp5) this.a.n(4);
            kr5.c.a(mp5Var.getClass()).a(mp5Var, this.b);
            this.b = mp5Var;
        }
        try {
            pr5 pr5VarA = kr5.c.a(this.b.getClass());
            mp5 mp5Var2 = this.b;
            pl plVar = new pl();
            oo5Var.getClass();
            pr5VarA.g(mp5Var2, bArr, 0, i, plVar);
        } catch (dq5 e) {
            throw e;
        } catch (IOException e2) {
            ki4.m("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            ki4.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
