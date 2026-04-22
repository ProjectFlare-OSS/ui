package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ep0 implements Executor {
    public static final ep0 a;
    public static final /* synthetic */ ep0[] b;

    static {
        ep0 ep0Var = new ep0("INSTANCE", 0);
        a = ep0Var;
        b = new ep0[]{ep0Var};
    }

    public static ep0 valueOf(String str) {
        return (ep0) Enum.valueOf(ep0.class, str);
    }

    public static ep0[] values() {
        return (ep0[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
