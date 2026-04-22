package ads_mobile_sdk;

import defpackage.du4;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class sa1 extends IOException {
    public boolean a;

    public sa1(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public static sa1 a() {
        return new sa1("Protocol message had invalid UTF-8.");
    }

    public static sa1 b() {
        return new sa1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static sa1 c() {
        return new sa1("Failed to parse the message.");
    }

    public static sa1 d() {
        return new sa1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public sa1(du4 du4Var) {
        super("Unable to parse map entry.", du4Var);
    }

    public sa1(String str) {
        super(str);
    }
}
