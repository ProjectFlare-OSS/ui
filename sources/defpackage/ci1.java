package defpackage;

import com.tombayley.preferences.IconPreference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ci1 {
    public final IconPreference a;
    public final int b;

    public ci1(IconPreference iconPreference, int i) {
        iconPreference.getClass();
        this.a = iconPreference;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci1)) {
            return false;
        }
        ci1 ci1Var = (ci1) obj;
        return um1.d(this.a, ci1Var.a) && this.b == ci1Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "IconPrefData(iconPref=" + this.a + ", defaultShortcutType=" + this.b + ")";
    }
}
