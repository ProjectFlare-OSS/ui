package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hq3 {
    public static final /* synthetic */ int a = 0;

    static {
        Object i73Var;
        Object i73Var2;
        Exception exc = new Exception();
        String simpleName = ei4.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            i73Var = yq.class.getCanonicalName();
        } catch (Throwable th) {
            i73Var = new i73(th);
        }
        if (j73.a(i73Var) != null) {
            i73Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            i73Var2 = hq3.class.getCanonicalName();
        } catch (Throwable th2) {
            i73Var2 = new i73(th2);
        }
        if (j73.a(i73Var2) != null) {
            i73Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
