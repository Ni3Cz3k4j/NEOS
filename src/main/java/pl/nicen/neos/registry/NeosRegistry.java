package pl.nicen.neos.registry;

import org.jetbrains.annotations.NotNull;
import pl.nicen.neos.util.NeosIdentifier;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public interface NeosRegistry<T> {
    void register(@NotNull NeosIdentifier id, @NotNull T value);
    @NotNull Optional<T> find(@NotNull NeosIdentifier id);

    @NotNull default T require(@NotNull NeosIdentifier id) {
        Objects.requireNonNull(id, "Registry identifier must not be null");

        return find(id).orElseThrow(() -> new IllegalArgumentException("Unknown registry identifier: " + id));
    }

    boolean contains(@NotNull NeosIdentifier id);
    @NotNull Set<NeosIdentifier> identifiers();
    int size();
}