package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t3 {
    public Object a;

    public /* synthetic */ t3(Object obj) {
        this.a = obj;
    }

    public static t3 a(int i, int i2, int i3) {
        return new t3(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, false, i3));
    }
}
