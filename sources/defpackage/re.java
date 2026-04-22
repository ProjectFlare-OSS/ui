package defpackage;

import android.net.http.ConnectionMigrationOptions;
import android.net.http.DnsOptions;
import android.net.http.HttpEngine;
import android.net.http.QuicOptions;
import android.util.Log;
import java.time.Duration;
import java.util.Date;
import java.util.Set;
import org.chromium.net.CronetEngine;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.ICronetEngineBuilder;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class re extends ICronetEngineBuilder {
    public static boolean b;
    public static boolean c;
    public final HttpEngine.Builder a;

    public re(HttpEngine.Builder builder) {
        this.a = builder;
    }

    public static int a(int i) {
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return 0;
        }
        if (iQ == 1) {
            return 1;
        }
        if (iQ == 2) {
            return 2;
        }
        xw.i("Invalid OptionalBoolean value: ".concat(i != 1 ? i != 2 ? i != 3 ? "null" : "FALSE" : "TRUE" : "UNSET"));
        return 0;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder addPublicKeyPins(String str, Set set, boolean z, Date date) {
        this.a.addPublicKeyPins(str, set, z, date.toInstant());
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder addQuicHint(String str, int i, int i2) {
        this.a.addQuicHint(str, i, i2);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ExperimentalCronetEngine build() {
        return new te(this.a.build());
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableBrotli(boolean z) {
        this.a.setEnableBrotli(z);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableHttp2(boolean z) {
        this.a.setEnableHttp2(z);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableHttpCache(int i, long j) {
        this.a.setEnableHttpCache(i, j);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableNetworkQualityEstimator(boolean z) {
        if (!c) {
            Log.i("HttpEngBuilderWrap", "NetworkQualityEstimator is unsupported when HttpEngineNativeProvider is used");
            c = true;
        }
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z) {
        this.a.setEnablePublicKeyPinningBypassForLocalTrustAnchors(z);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableQuic(boolean z) {
        this.a.setEnableQuic(z);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder enableSdch(boolean z) {
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final String getDefaultUserAgent() {
        return this.a.getDefaultUserAgent();
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setExperimentalOptions(String str) {
        dy0 dy0Var = new dy0(str);
        HttpEngine.Builder builder = this.a;
        ConnectionMigrationOptions.Builder builderB = qe.b();
        builderB.setDefaultNetworkMigration(a(s82.e((Boolean) dy0Var.c("QUIC", "migrate_sessions_on_network_change_v2", null, Boolean.class))));
        builderB.setPathDegradationMigration(a(s82.e((Boolean) dy0Var.c("QUIC", "allow_port_migration", null, Boolean.class))));
        int iE = s82.e((Boolean) dy0Var.c("QUIC", "migrate_sessions_early_v2", null, Boolean.class));
        builderB.setAllowNonDefaultNetworkUsage(a(iE));
        if (iE == 2) {
            builderB.setPathDegradationMigration(a(2));
        }
        builder.setConnectionMigrationOptions(builderB.build());
        HttpEngine.Builder builder2 = this.a;
        DnsOptions.StaleDnsOptions.Builder builderE = qe.e();
        int iIntValue = ((Integer) dy0Var.c("StaleDNS", "delay_ms", -1, Integer.class)).intValue();
        if (iIntValue != -1) {
            builderE.setFreshLookupTimeout(Duration.ofMillis(iIntValue));
        }
        int iIntValue2 = ((Integer) dy0Var.c("StaleDNS", "max_expired_time_ms", -1, Integer.class)).intValue();
        if (iIntValue2 != -1) {
            builderE.setMaxExpiredDelay(Duration.ofMillis(iIntValue2));
        }
        builderE.setAllowCrossNetworkUsage(a(s82.e((Boolean) dy0Var.c("StaleDNS", "allow_other_network", null, Boolean.class)))).setUseStaleOnNameNotResolved(a(s82.e((Boolean) dy0Var.c("StaleDNS", "use_stale_on_name_not_resolved", null, Boolean.class))));
        DnsOptions.Builder builderD = qe.d();
        builderD.setUseHttpStackDnsResolver(a(s82.e((Boolean) dy0Var.c("AsyncDNS", "enable", null, Boolean.class)))).setStaleDns(a(s82.e((Boolean) dy0Var.c("StaleDNS", "enable", null, Boolean.class)))).setStaleDnsOptions(builderE.build()).setPreestablishConnectionsToStaleDnsResults(a(s82.e((Boolean) dy0Var.c("QUIC", "race_stale_dns_on_connection", null, Boolean.class)))).setPersistHostCache(a(s82.e((Boolean) dy0Var.c("StaleDNS", "persist_to_disk", null, Boolean.class))));
        int iIntValue3 = ((Integer) dy0Var.c("StaleDNS", "persist_delay_ms", -1, Integer.class)).intValue();
        if (iIntValue3 != -1) {
            builderD.setPersistHostCachePeriod(Duration.ofMillis(iIntValue3));
        }
        builder2.setDnsOptions(builderD.build());
        HttpEngine.Builder builder3 = this.a;
        QuicOptions.Builder builderG = qe.g();
        if (((String) dy0Var.c("QUIC", "host_whitelist", null, String.class)) != null) {
            for (String str2 : ((String) dy0Var.c("QUIC", "host_whitelist", null, String.class)).split(",")) {
                builderG.addAllowedQuicHost(str2);
            }
        }
        int iIntValue4 = ((Integer) dy0Var.c("QUIC", "max_server_configs_stored_in_properties", -1, Integer.class)).intValue();
        if (iIntValue4 != -1) {
            builderG.setInMemoryServerConfigsCacheSize(iIntValue4);
        }
        String str3 = (String) dy0Var.c("QUIC", "user_agent_id", null, String.class);
        if (str3 != null) {
            builderG.setHandshakeUserAgent(str3);
        }
        int iIntValue5 = ((Integer) dy0Var.c("QUIC", "idle_connection_timeout_seconds", -1, Integer.class)).intValue();
        if (iIntValue5 != -1) {
            builderG.setIdleConnectionTimeout(Duration.ofSeconds(iIntValue5));
        }
        builder3.setQuicOptions(builderG.build());
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setLibraryLoader(CronetEngine.Builder.LibraryLoader libraryLoader) {
        if (!b) {
            Log.i("HttpEngBuilderWrap", "Custom library loader is unsupported when HttpEngineNativeProvider is used.");
            b = true;
        }
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setStoragePath(String str) {
        this.a.setStoragePath(str);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setThreadPriority(int i) {
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final ICronetEngineBuilder setUserAgent(String str) {
        this.a.setUserAgent(str);
        return this;
    }
}
