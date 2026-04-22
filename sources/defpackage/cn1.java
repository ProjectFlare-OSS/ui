package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class cn1 extends IOException {
    public static cn1 a() {
        return new cn1("Protocol message had invalid UTF-8.");
    }

    public static zm1 b() {
        return new zm1("Protocol message tag had invalid wire type.");
    }

    public static cn1 c() {
        return new cn1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static cn1 d() {
        return new cn1("Failed to parse the message.");
    }

    public static cn1 e() {
        return new cn1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
