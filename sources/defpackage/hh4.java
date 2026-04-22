package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hh4 implements ew1, n91 {
    public final /* synthetic */ v90 a;

    public hh4(v90 v90Var) {
        this.a = v90Var;
    }

    @Override // defpackage.n91
    public final a91 a() {
        return new q91(1, this.a, v90.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ew1) && (obj instanceof n91)) {
            return a().equals(((n91) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
