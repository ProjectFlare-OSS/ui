package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class za2 extends ge0 {
    public ad2 t;
    public FileInputStream u;
    public FileLock v;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ab2 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za2(ab2 ab2Var, ge0 ge0Var) {
        super(ge0Var);
        this.y = ab2Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.d(null, this);
    }
}
