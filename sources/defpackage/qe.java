package defpackage;

import android.net.http.ConnectionMigrationOptions;
import android.net.http.DnsOptions;
import android.net.http.QuicOptions;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class qe {
    public static /* synthetic */ ConnectionMigrationOptions.Builder b() {
        return new ConnectionMigrationOptions.Builder();
    }

    public static /* synthetic */ DnsOptions.Builder d() {
        return new DnsOptions.Builder();
    }

    public static /* synthetic */ DnsOptions.StaleDnsOptions.Builder e() {
        return new DnsOptions.StaleDnsOptions.Builder();
    }

    public static /* synthetic */ QuicOptions.Builder g() {
        return new QuicOptions.Builder();
    }
}
