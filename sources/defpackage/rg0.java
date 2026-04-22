package defpackage;

import android.os.Process;
import android.os.Trace;
import android.util.Log;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rg0 extends k85 {
    public final AtomicInteger j;
    public final n00 k;

    public rg0() {
        n00 n00Var = new n00(1);
        this.j = new AtomicInteger();
        this.k = n00Var;
    }

    @Override // defpackage.k85
    public final long i() {
        long jNextLong = ThreadLocalRandom.current().nextLong(-9223372036854775807L, 9223372036854775805L);
        return jNextLong >= -1 ? jNextLong + 2 : jNextLong;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032 A[PHI: r4
      0x0032: PHI (r4v7 int) = (r4v0 int), (r4v8 int), (r4v9 int) binds: [B:11:0x0028, B:13:0x002b, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.k85
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(defpackage.ng0 r18) {
        /*
            r17 = this;
            r0 = r18
            java.lang.String r1 = "CronetLoggerImpl#logCronetEngineBuilderInitializedInfo"
            defpackage.ud3.b(r1)
            long r2 = r0.a     // Catch: java.lang.Throwable -> L72
            int r1 = r0.b     // Catch: java.lang.Throwable -> L72
            int r1 = defpackage.nm4.q(r1)     // Catch: java.lang.Throwable -> L72
            r4 = 2
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L1c
            if (r1 == r6) goto L19
            r1 = r5
            r7 = r1
            goto L1e
        L19:
            r1 = r4
            r7 = r5
            goto L1e
        L1c:
            r7 = r5
            r1 = r6
        L1e:
            int r5 = r0.c     // Catch: java.lang.Throwable -> L72
            og0 r8 = r0.d     // Catch: java.lang.Throwable -> L72
            int r8 = r8.ordinal()     // Catch: java.lang.Throwable -> L72
            if (r8 == r6) goto L33
            if (r8 == r4) goto L32
            r4 = 3
            if (r8 == r4) goto L32
            r4 = 4
            if (r8 == r4) goto L32
            r6 = r7
            goto L33
        L32:
            r6 = r4
        L33:
            java.lang.Boolean r4 = r0.e     // Catch: java.lang.Throwable -> L72
            int r4 = defpackage.s82.e(r4)     // Catch: java.lang.Throwable -> L72
            int r7 = defpackage.nm4.q(r4)     // Catch: java.lang.Throwable -> L72
            ru r4 = r0.f     // Catch: java.lang.Throwable -> L72
            int r8 = r4.b     // Catch: java.lang.Throwable -> L72
            int r9 = r4.c     // Catch: java.lang.Throwable -> L72
            int r10 = r4.d     // Catch: java.lang.Throwable -> L72
            int r11 = r4.e     // Catch: java.lang.Throwable -> L72
            ru r4 = r0.g     // Catch: java.lang.Throwable -> L72
            r12 = -1
            if (r4 != 0) goto L4e
            r13 = r12
            goto L50
        L4e:
            int r13 = r4.b     // Catch: java.lang.Throwable -> L72
        L50:
            if (r4 != 0) goto L54
            r14 = r12
            goto L56
        L54:
            int r14 = r4.c     // Catch: java.lang.Throwable -> L72
        L56:
            if (r4 != 0) goto L5a
            r15 = r12
            goto L5c
        L5a:
            int r15 = r4.d     // Catch: java.lang.Throwable -> L72
        L5c:
            if (r4 != 0) goto L5f
            goto L61
        L5f:
            int r12 = r4.e     // Catch: java.lang.Throwable -> L72
        L61:
            int r0 = r0.h     // Catch: java.lang.Throwable -> L72
            r4 = r15
            r15 = r12
            r12 = r13
            r13 = r14
            r14 = r4
            r16 = r0
            r4 = r1
            defpackage.wg0.a(r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L72
            android.os.Trace.endSection()
            return
        L72:
            r0 = move-exception
            r1 = r0
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L78
            goto L7c
        L78:
            r0 = move-exception
            r1.addSuppressed(r0)
        L7c:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg0.u(ng0):void");
    }

    @Override // defpackage.k85
    public final void v(long j, mg0 mg0Var, ru ruVar) {
        int i;
        int i2;
        try {
            ud3.b("CronetLoggerImpl#writeCronetEngineCreation");
            try {
                dy0 dy0Var = new dy0(mg0Var.f);
                int i3 = ruVar.b;
                int i4 = ruVar.c;
                int i5 = ruVar.d;
                int i6 = ruVar.e;
                boolean z = mg0Var.d;
                boolean z2 = mg0Var.c;
                int i7 = mg0Var.e;
                int i8 = 1;
                if (i7 != 0) {
                    i = i6;
                    if (i7 == 1) {
                        i2 = 2;
                    } else if (i7 == 2) {
                        i2 = 3;
                    } else {
                        if (i7 != 3) {
                            throw new IllegalArgumentException("Expected httpCacheMode to range from 0 to 3");
                        }
                        i8 = 4;
                    }
                    wg0.c(j, i3, i4, i5, i, 3, z, z2, i2, mg0Var.a, mg0Var.b, mg0Var.g, dy0Var.a(), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "store_server_configs_in_properties", null, Boolean.class))), ((Integer) dy0Var.c("QUIC", "max_server_configs_stored_in_properties", -1, Integer.class)).intValue(), ((Integer) dy0Var.c("QUIC", "idle_connection_timeout_seconds", -1, Integer.class)).intValue(), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "goaway_sessions_on_ip_change", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "close_sessions_on_ip_change", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "migrate_sessions_on_network_change_v2", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "migrate_sessions_early_v2", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "disable_bidirectional_streams", null, Boolean.class))), ((Integer) dy0Var.c("QUIC", "max_time_before_crypto_handshake_seconds", -1, Integer.class)).intValue(), ((Integer) dy0Var.c("QUIC", "max_idle_time_before_crypto_handshake_seconds", -1, Integer.class)).intValue(), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "enable_socket_recv_optimization", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("AsyncDNS", "enable", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("StaleDNS", "enable", null, Boolean.class))), ((Integer) dy0Var.c("StaleDNS", "delay_ms", -1, Integer.class)).intValue(), ((Integer) dy0Var.c("StaleDNS", "max_expired_time_ms", -1, Integer.class)).intValue(), ((Integer) dy0Var.c("StaleDNS", "max_stale_uses", -1, Integer.class)).intValue(), nm4.q(s82.e((Boolean) dy0Var.c("StaleDNS", "allow_other_network", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("StaleDNS", "persist_to_disk", null, Boolean.class))), ((Integer) dy0Var.c("StaleDNS", "persist_delay_ms", -1, Integer.class)).intValue(), nm4.q(s82.e((Boolean) dy0Var.c("StaleDNS", "use_stale_on_name_not_resolved", null, Boolean.class))), nm4.q(dy0Var.b()), mg0Var.h, Process.myUid());
                    Trace.endSection();
                }
                i = i6;
                i2 = i8;
                wg0.c(j, i3, i4, i5, i, 3, z, z2, i2, mg0Var.a, mg0Var.b, mg0Var.g, dy0Var.a(), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "store_server_configs_in_properties", null, Boolean.class))), ((Integer) dy0Var.c("QUIC", "max_server_configs_stored_in_properties", -1, Integer.class)).intValue(), ((Integer) dy0Var.c("QUIC", "idle_connection_timeout_seconds", -1, Integer.class)).intValue(), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "goaway_sessions_on_ip_change", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "close_sessions_on_ip_change", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "migrate_sessions_on_network_change_v2", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "migrate_sessions_early_v2", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "disable_bidirectional_streams", null, Boolean.class))), ((Integer) dy0Var.c("QUIC", "max_time_before_crypto_handshake_seconds", -1, Integer.class)).intValue(), ((Integer) dy0Var.c("QUIC", "max_idle_time_before_crypto_handshake_seconds", -1, Integer.class)).intValue(), nm4.q(s82.e((Boolean) dy0Var.c("QUIC", "enable_socket_recv_optimization", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("AsyncDNS", "enable", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("StaleDNS", "enable", null, Boolean.class))), ((Integer) dy0Var.c("StaleDNS", "delay_ms", -1, Integer.class)).intValue(), ((Integer) dy0Var.c("StaleDNS", "max_expired_time_ms", -1, Integer.class)).intValue(), ((Integer) dy0Var.c("StaleDNS", "max_stale_uses", -1, Integer.class)).intValue(), nm4.q(s82.e((Boolean) dy0Var.c("StaleDNS", "allow_other_network", null, Boolean.class))), nm4.q(s82.e((Boolean) dy0Var.c("StaleDNS", "persist_to_disk", null, Boolean.class))), ((Integer) dy0Var.c("StaleDNS", "persist_delay_ms", -1, Integer.class)).intValue(), nm4.q(s82.e((Boolean) dy0Var.c("StaleDNS", "use_stale_on_name_not_resolved", null, Boolean.class))), nm4.q(dy0Var.b()), mg0Var.h, Process.myUid());
                Trace.endSection();
            } finally {
            }
        } catch (Exception e) {
            if (Log.isLoggable("rg0", 3)) {
                Log.d("rg0", "Failed to log CronetEngine:" + j + " creation: " + e.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.k85
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(long r33, defpackage.pg0 r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg0.w(long, pg0):void");
    }
}
