package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class dn1 extends IOException {
    public boolean a;

    public static dn1 a() {
        return new dn1("Protocol message had invalid UTF-8.");
    }

    public static an1 b() {
        return new an1("Protocol message tag had invalid wire type.");
    }

    public static dn1 c() {
        return new dn1("CodedInputStream encountered a malformed varint.");
    }

    public static dn1 d() {
        return new dn1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static dn1 e() {
        return new dn1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
