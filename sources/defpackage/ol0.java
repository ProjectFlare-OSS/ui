package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ol0 extends xy {
    public final Executor a;

    public ol0(Executor executor) {
        this.a = executor;
    }

    @Override // defpackage.xy
    public final yy a(Type type, Annotation[] annotationArr) {
        if (qg0.A(type) != vy.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new xg0(2, qg0.y(0, (ParameterizedType) type), qg0.D(annotationArr, hm3.class) ? null : this.a);
        }
        xw.l("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        return null;
    }
}
