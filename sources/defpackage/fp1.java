package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fp1 extends CancellationException {
    public final transient lp1 a;

    public fp1(String str, Throwable th, lp1 lp1Var) {
        super(str);
        this.a = lp1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fp1)) {
            return false;
        }
        fp1 fp1Var = (fp1) obj;
        if (!um1.d(fp1Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = fp1Var.a;
        if (obj2 == null) {
            obj2 = cg2.b;
        }
        Object obj3 = this.a;
        if (obj3 == null) {
            obj3 = cg2.b;
        }
        return um1.d(obj2, obj3) && um1.d(fp1Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int iHashCode = message.hashCode() * 31;
        Object obj = this.a;
        if (obj == null) {
            obj = cg2.b;
        }
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.a;
        if (obj == null) {
            obj = cg2.b;
        }
        sb.append(obj);
        return sb.toString();
    }
}
