package org.scoutant.polyline;

import static org.junit.Assert.assertThrows;

import org.junit.Test;
import org.junit.function.ThrowingRunnable;

public class PolylineDecoderMalformedTest {

    private final PolylineDecoder decoder = new PolylineDecoder();

    @Test
    public void missingLongitudeIsRejectedAsMalformedInput() {
        assertThrows(IllegalArgumentException.class, new ThrowingRunnable() {
            @Override
            public void run() {
                decoder.decode("?");
            }
        });
    }

    @Test
    public void unterminatedLongitudeIsRejectedAsMalformedInput() {
        assertThrows(IllegalArgumentException.class, new ThrowingRunnable() {
            @Override
            public void run() {
                decoder.decode("m||rGurjb");
            }
        });
    }
}
