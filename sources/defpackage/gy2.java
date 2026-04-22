package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gy2 extends az implements dr1 {
    public final boolean a;

    public gy2(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // defpackage.az
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dr1 getReflected() {
        if (this.a) {
            ki4.t("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        wq1 wq1VarCompute = compute();
        if (wq1VarCompute != this) {
            return (dr1) wq1VarCompute;
        }
        throw new it1("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // defpackage.az
    public final wq1 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gy2) {
            gy2 gy2Var = (gy2) obj;
            return getOwner().equals(gy2Var.getOwner()) && getName().equals(gy2Var.getName()) && getSignature().equals(gy2Var.getSignature()) && um1.d(getBoundReceiver(), gy2Var.getBoundReceiver());
        }
        if (obj instanceof dr1) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        wq1 wq1VarCompute = compute();
        if (wq1VarCompute != this) {
            return wq1VarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
