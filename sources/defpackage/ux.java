package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ux extends ie0 {
    public final /* synthetic */ int a;

    public /* synthetic */ ux(int i) {
        this.a = i;
    }

    @Override // defpackage.ie0
    public je0 a(Type type) {
        switch (this.a) {
            case 0:
                if (v53.class.isAssignableFrom(qg0.A(type))) {
                    return ju0.c;
                }
                return null;
            default:
                return super.a(type);
        }
    }

    @Override // defpackage.ie0
    public final je0 b(Type type, Annotation[] annotationArr, jg jgVar) {
        switch (this.a) {
            case 0:
                if (type == c73.class) {
                    return qg0.D(annotationArr, vr3.class) ? ke1.c : tx.l;
                }
                if (type == Void.class) {
                    return ju0.d;
                }
                if (qg0.f && type == y44.class) {
                    return tx.m;
                }
                return null;
            default:
                if (qg0.A(type) != Optional.class) {
                    return null;
                }
                return new wa1(29, jgVar.z(qg0.y(0, (ParameterizedType) type), annotationArr));
        }
    }
}
