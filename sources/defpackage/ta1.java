package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ta1 {
    public final boolean a;

    public ta1(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ta1) && this.a == ((ta1) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a) - 1244118056;
    }

    public final String toString() {
        return "GetTopicsRequest: adsSdkName=com.google.android.libraries.ads.mobile.sdk, shouldRecordObservation=" + this.a;
    }
}
