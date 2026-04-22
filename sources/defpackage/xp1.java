package defpackage;

import com.google.gson.internal.bind.b;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xp1 {
    public abstract xp1 a();

    public boolean b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public float d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final pp1 k() {
        if (this instanceof pp1) {
            return (pp1) this;
        }
        zz0.s(this, "Not a JSON Array: ");
        return null;
    }

    public final fq1 o() {
        if (this instanceof fq1) {
            return (fq1) this;
        }
        zz0.s(this, "Not a JSON Object: ");
        return null;
    }

    public final iq1 p() {
        if (this instanceof iq1) {
            return (iq1) this;
        }
        zz0.s(this, "Not a JSON Primitive: ");
        return null;
    }

    public long q() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number r() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String s() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            uq1 uq1Var = new uq1(new e02(sb));
            uq1Var.h = 1;
            b.z.c(uq1Var, this);
            return sb.toString();
        } catch (IOException e) {
            xw.i(e);
            return null;
        }
    }
}
