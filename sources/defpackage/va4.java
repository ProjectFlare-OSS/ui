package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class va4 extends xa4 {
    public static va4 c;
    public static final z14 d = new z14(2);
    public final Application b;

    public va4(Application application) {
        this.b = application;
    }

    @Override // defpackage.xa4, defpackage.wa4
    public final ta4 a(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        ki4.t("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    @Override // defpackage.xa4, defpackage.wa4
    public final ta4 b(Class cls, pb2 pb2Var) {
        if (this.b != null) {
            return a(cls);
        }
        Application application = (Application) pb2Var.a.get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (!zf.class.isAssignableFrom(cls)) {
            return rd.k(cls);
        }
        xw.l("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    public final ta4 d(Class cls, Application application) {
        if (!zf.class.isAssignableFrom(cls)) {
            return rd.k(cls);
        }
        try {
            ta4 ta4Var = (ta4) cls.getConstructor(Application.class).newInstance(application);
            ta4Var.getClass();
            return ta4Var;
        } catch (IllegalAccessException e) {
            m23.o("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            m23.o("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            m23.o("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            m23.o("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
