package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pk0 extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ gl0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pk0(gl0 gl0Var, int i) {
        super(0);
        this.i = i;
        this.j = gl0Var;
    }

    @Override // defpackage.o81
    public final Object invoke() throws IOException {
        switch (this.i) {
            case 0:
                return ((uz0) this.j.j.getValue()).c;
            default:
                rz0 rz0Var = this.j.a;
                File canonicalFile = ((File) rz0Var.c.invoke()).getCanonicalFile();
                synchronized (rz0.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = rz0.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new uz0(canonicalFile, rz0Var.a, (fm1) rz0Var.b.invoke(canonicalFile), new q(2, canonicalFile));
        }
    }
}
