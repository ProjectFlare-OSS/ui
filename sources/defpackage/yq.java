package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yq implements ee0, mf0, Serializable {
    private final ee0<Object> completion;

    public yq(ee0 ee0Var) {
        this.completion = ee0Var;
    }

    public ee0<y44> create(Object obj, ee0<?> ee0Var) {
        ee0Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public mf0 getCallerFrame() {
        ee0<Object> ee0Var = this.completion;
        if (ee0Var instanceof mf0) {
            return (mf0) ee0Var;
        }
        return null;
    }

    public final ee0<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        kl0 kl0Var = (kl0) getClass().getAnnotation(kl0.class);
        String str = null;
        if (kl0Var == null || kl0Var.v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? kl0Var.l()[iIntValue] : -1;
        k40 k40Var = dk0.b;
        k40 k40Var2 = dk0.c;
        if (k40Var2 == null) {
            try {
                k40 k40Var3 = new k40(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                dk0.c = k40Var3;
                k40Var2 = k40Var3;
            } catch (Exception unused2) {
                dk0.c = k40Var;
                k40Var2 = k40Var;
            }
        }
        if (k40Var2 != k40Var && (method = k40Var2.a) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = k40Var2.b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = k40Var2.c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = kl0Var.c();
        } else {
            strC = str + '/' + kl0Var.c();
        }
        return new StackTraceElement(strC, kl0Var.m(), kl0Var.f(), i);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.ee0
    public final void resumeWith(Object obj) {
        ?? r2 = this;
        while (true) {
            yq yqVar = (yq) r2;
            ee0<Object> ee0Var = yqVar.completion;
            ee0Var.getClass();
            try {
                obj = yqVar.invokeSuspend(obj);
                if (obj == lf0.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new i73(th);
            }
            yqVar.releaseIntercepted();
            if (!(ee0Var instanceof yq)) {
                ee0Var.resumeWith(obj);
                return;
            }
            r2 = ee0Var;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }
}
