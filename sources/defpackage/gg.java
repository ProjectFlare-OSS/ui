package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gg implements mg {
    public final dg a;
    public final dg b;

    public gg(dg dgVar, dg dgVar2) {
        this.a = dgVar;
        this.b = dgVar2;
    }

    @Override // defpackage.mg
    public final or g() {
        return new np3(this.a.g(), this.b.g());
    }

    @Override // defpackage.mg
    public final List h() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // defpackage.mg
    public final boolean i() {
        return this.a.i() && this.b.i();
    }
}
