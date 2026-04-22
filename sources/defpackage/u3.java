package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u3 implements wy0 {
    public final Object a;

    public /* synthetic */ u3(Object obj) {
        this.a = obj;
    }

    public static u3 a(Object obj) {
        if (obj != null) {
            return new u3(obj);
        }
        ki4.q("instance cannot be null");
        return null;
    }

    public static u3 b(boolean z, int i, int i2, int i3, int i4) {
        return new u3(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, false, z));
    }

    @Override // defpackage.zy2
    public Object get() {
        return this.a;
    }
}
