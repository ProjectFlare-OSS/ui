package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zq3 extends q2 implements i31, r91, xq3, qc2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(zq3.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    public int e;

    public zq3(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.r91
    public final i31 a(ye0 ye0Var, int i, gx gxVar) {
        return (((i < 0 || i >= 2) && i != -2) || gxVar != gx.b) ? vl5.p(this, ye0Var, i, gxVar) : this;
    }

    @Override // defpackage.qc2
    public final void c() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0097, code lost:
    
        if (r13.equals(r15) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x007d, code lost:
    
        if (r15 != r2) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:39:0x0093, B:41:0x0099], limit reached: 70 */
    /* JADX WARN: Path cross not found for [B:41:0x0099, B:39:0x0093], limit reached: 70 */
    /* JADX WARN: Path cross not found for [B:41:0x0099, B:49:0x00b7], limit reached: 70 */
    /* JADX WARN: Path cross not found for [B:61:0x00fc, B:62:0x00fd], limit reached: 70 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0036, B:31:0x007d, B:33:0x0085, B:36:0x008c, B:37:0x0090, B:39:0x0093, B:49:0x00b7, B:52:0x00c7, B:53:0x00e6, B:59:0x00f6, B:56:0x00ed, B:58:0x00f3, B:41:0x0099, B:45:0x00a0, B:21:0x004f), top: B:66:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0093 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0036, B:31:0x007d, B:33:0x0085, B:36:0x008c, B:37:0x0090, B:39:0x0093, B:49:0x00b7, B:52:0x00c7, B:53:0x00e6, B:59:0x00f6, B:56:0x00ed, B:58:0x00f3, B:41:0x0099, B:45:0x00a0, B:21:0x004f), top: B:66:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c7 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0036, B:31:0x007d, B:33:0x0085, B:36:0x008c, B:37:0x0090, B:39:0x0093, B:49:0x00b7, B:52:0x00c7, B:53:0x00e6, B:59:0x00f6, B:56:0x00ed, B:58:0x00f3, B:41:0x0099, B:45:0x00a0, B:21:0x004f), top: B:66:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [ar3] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [r2] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [ar3] */
    /* JADX WARN: Type inference failed for: r1v7, types: [ar3] */
    /* JADX WARN: Type inference failed for: r1v8, types: [ar3] */
    /* JADX WARN: Type inference failed for: r8v1, types: [q2] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [zq3] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, zq3] */
    /* JADX WARN: Type inference failed for: r8v7, types: [zq3] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00c6 -> B:31:0x007d). Please report as a decompilation issue!!! */
    @Override // defpackage.i31
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(defpackage.j31 r14, defpackage.ee0 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq3.collect(j31, ee0):java.lang.Object");
    }

    @Override // defpackage.qc2
    public final boolean d(Object obj) {
        j(null, obj);
        return true;
    }

    @Override // defpackage.q2
    public final r2 e() {
        return new ar3();
    }

    @Override // defpackage.j31
    public final Object emit(Object obj, ee0 ee0Var) {
        i(obj);
        return y44.a;
    }

    @Override // defpackage.q2
    public final r2[] f() {
        return new ar3[2];
    }

    @Override // defpackage.xq3
    public final Object getValue() {
        n9 n9Var = yi1.b;
        Object obj = f.get(this);
        if (obj == n9Var) {
            return null;
        }
        return obj;
    }

    public final void i(Object obj) {
        if (obj == null) {
            obj = yi1.b;
        }
        j(null, obj);
    }

    public final boolean j(Object obj, Object obj2) {
        int i;
        r2[] r2VarArr;
        n9 n9Var;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !um1.d(obj3, obj)) {
                return false;
            }
            if (um1.d(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.e;
            if ((i2 & 1) != 0) {
                this.e = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.e = i3;
            r2[] r2VarArr2 = this.a;
            while (true) {
                ar3[] ar3VarArr = (ar3[]) r2VarArr2;
                if (ar3VarArr != null) {
                    for (ar3 ar3Var : ar3VarArr) {
                        if (ar3Var != null) {
                            AtomicReference atomicReference = ar3Var.a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (n9Var = rd.m)) {
                                    n9 n9Var2 = rd.l;
                                    if (obj4 != n9Var2) {
                                        while (!atomicReference.compareAndSet(obj4, n9Var2)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        ((rz) obj4).resumeWith(y44.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, n9Var)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.e;
                    if (i == i3) {
                        this.e = i3 + 1;
                        return true;
                    }
                    r2VarArr = this.a;
                }
                r2VarArr2 = r2VarArr;
                i3 = i;
            }
        }
    }
}
