package club.model;

import java.util.concurrent.StructuredTaskScope.FailedException;

public interface Freezable {

    void freeze(int days) throws FailedException, Exception;
    int getFrozenDays();

}
