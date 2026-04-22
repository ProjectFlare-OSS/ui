package defpackage;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a50 extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a50(long j, long j2, int i, IndexOutOfBoundsException indexOutOfBoundsException, int i2) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat("Pos: " + j + ", limit: " + j2 + ", len: " + i), indexOutOfBoundsException);
        switch (i2) {
            case 5:
                Locale locale = Locale.US;
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat("Pos: " + j + ", limit: " + j2 + ", len: " + i), indexOutOfBoundsException);
                break;
            case 6:
                Locale locale2 = Locale.US;
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat("Pos: " + j + ", limit: " + j2 + ", len: " + i), indexOutOfBoundsException);
                break;
            default:
                Locale locale3 = Locale.US;
                break;
        }
    }

    public /* synthetic */ a50(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public a50(int i, int i2, int i3, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder("Pos: ");
        sb.append(i);
        sb.append(", limit: ");
        sb.append(i2);
        sb.append(", len: ");
        sb.append(i3);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sb.toString()), indexOutOfBoundsException);
    }
}
