package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iz3 implements hz3 {
    public final Object a;
    public final ThreadLocal b;
    public final kz3 c;

    public iz3(Object obj, ThreadLocal threadLocal) {
        this.a = obj;
        this.b = threadLocal;
        this.c = new kz3(threadLocal);
    }

    @Override // defpackage.ye0
    public final Object fold(Object obj, e91 e91Var) {
        return e91Var.invoke(obj, this);
    }

    @Override // defpackage.ye0
    public final we0 get(xe0 xe0Var) {
        if (this.c.equals(xe0Var)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.we0
    public final xe0 getKey() {
        return this.c;
    }

    @Override // defpackage.ye0
    public final ye0 minusKey(xe0 xe0Var) {
        return this.c.equals(xe0Var) ? zv0.a : this;
    }

    @Override // defpackage.ye0
    public final ye0 plus(ye0 ye0Var) {
        return z34.J(this, ye0Var);
    }

    @Override // defpackage.hz3
    public final void restoreThreadContext(ye0 ye0Var, Object obj) {
        this.b.set(obj);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.a + ", threadLocal = " + this.b + ')';
    }

    @Override // defpackage.hz3
    public final Object updateThreadContext(ye0 ye0Var) {
        ThreadLocal threadLocal = this.b;
        Object obj = threadLocal.get();
        threadLocal.set(this.a);
        return obj;
    }
}
