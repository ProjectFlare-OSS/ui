package defpackage;

import com.google.gson.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cd1 extends ie0 {
    public final a a;

    public cd1(a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.ie0
    public final je0 a(Type type) {
        a44 a44Var = new a44(type);
        a aVar = this.a;
        return new dd1(aVar, aVar.e(a44Var));
    }

    @Override // defpackage.ie0
    public final je0 b(Type type, Annotation[] annotationArr, jg jgVar) {
        a44 a44Var = new a44(type);
        a aVar = this.a;
        return new wa1(aVar, aVar.e(a44Var));
    }
}
