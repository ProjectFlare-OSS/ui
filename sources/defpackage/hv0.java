package defpackage;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hv0 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile hv0 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new ip3(cls, charSequence) : super.newEditable(charSequence);
    }
}
