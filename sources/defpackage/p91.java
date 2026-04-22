package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p91 extends az implements o91, yq1 {
    private final int arity;
    private final int flags;

    public p91(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // defpackage.az
    public wq1 computeReflected() {
        x33.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p91) {
            p91 p91Var = (p91) obj;
            return getName().equals(p91Var.getName()) && getSignature().equals(p91Var.getSignature()) && this.flags == p91Var.flags && this.arity == p91Var.arity && um1.d(getBoundReceiver(), p91Var.getBoundReceiver()) && um1.d(getOwner(), p91Var.getOwner());
        }
        if (obj instanceof yq1) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.o91
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.az
    public yq1 getReflected() {
        wq1 wq1VarCompute = compute();
        if (wq1VarCompute != this) {
            return (yq1) wq1VarCompute;
        }
        throw new it1("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.yq1
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.yq1
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.yq1
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.yq1
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.yq1
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        wq1 wq1VarCompute = compute();
        if (wq1VarCompute != this) {
            return wq1VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
