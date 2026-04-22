package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s70 extends xy {
    @Override // defpackage.xy
    public final yy a(Type type, Annotation[] annotationArr) {
        if (qg0.A(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            xw.p("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
            return null;
        }
        Type typeY = qg0.y(0, (ParameterizedType) type);
        int i = 15;
        if (qg0.A(typeY) != z63.class) {
            return new b93(i, typeY);
        }
        if (typeY instanceof ParameterizedType) {
            return new te2(i, qg0.y(0, (ParameterizedType) typeY));
        }
        xw.p("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        return null;
    }
}
