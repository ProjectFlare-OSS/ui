package defpackage;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d2 extends z03 {
    @Override // defpackage.z03
    public final int a(int i) {
        return (f().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.z03
    public final double b() {
        return f().nextDouble();
    }

    @Override // defpackage.z03
    public final float e() {
        return f().nextFloat();
    }

    public abstract Random f();
}
