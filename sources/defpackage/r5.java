package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r5 implements o81 {
    public final /* synthetic */ int a;

    public /* synthetic */ r5(int i) {
        this.a = i;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        Class<?> returnType;
        int i = this.a;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                d2 d2Var = z03.a;
                return Integer.valueOf(z03.a.f().nextInt(2147418112) + 65536);
            case 1:
                mr3 mr3Var = ba0.a;
                return null;
            case 2:
                s90.b("Unexpected call to default provider");
                throw new x70();
            case 3:
                return CrashlyticsWorkers.Companion.checkBackgroundThread$lambda$2();
            case 4:
                return CrashlyticsWorkers.Companion.checkNotMainThread$lambda$0();
            case 5:
                return CrashlyticsWorkers.Companion.checkBlockingThread$lambda$1();
            case 6:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 7:
                try {
                    String[] strArr = e81.b;
                    Method method = (Method) e81.c.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 8:
                return new wb2();
            case 9:
                mr3 mr3Var2 = il1.a;
                return null;
            case 10:
            case 11:
                return y44Var;
            case 12:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 13:
                mr3 mr3Var3 = lz1.a;
                return ke1.j;
            case 14:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 15:
                return t83.h(new ArrayList(0));
            case 16:
                mr3 mr3Var4 = gc3.a;
                return null;
            case 17:
                return new wb2();
            case 18:
                return new wb2();
            case 19:
                return Boolean.TRUE;
            default:
                return cg0.b;
        }
    }

    public /* synthetic */ r5(int i, Object obj) {
        this.a = i;
    }
}
