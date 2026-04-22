package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class az implements wq1, Serializable {
    public static final Object NO_RECEIVER = zy.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient wq1 reflected;
    private final String signature;

    public az(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.wq1
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.wq1
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public wq1 compute() {
        wq1 wq1Var = this.reflected;
        if (wq1Var != null) {
            return wq1Var;
        }
        wq1 wq1VarComputeReflected = computeReflected();
        this.reflected = wq1VarComputeReflected;
        return wq1VarComputeReflected;
    }

    public abstract wq1 computeReflected();

    @Override // defpackage.vq1
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public xq1 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return x33.a(cls);
        }
        x33.a.getClass();
        return new bm2(cls);
    }

    @Override // defpackage.wq1
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract wq1 getReflected();

    @Override // defpackage.wq1
    public fr1 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.wq1
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.wq1
    public gr1 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.wq1
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.wq1
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.wq1
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
