package pl.nicen.neos.registry;

import org.jetbrains.annotations.NotNull;
import pl.nicen.neos.util.NeosIdentifier;

import java.util.*;

public final class NeosSimpleRegistry<T> implements NeosRegistry<T> {
    private final Map<NeosIdentifier, T> entries = new LinkedHashMap<>();

    private boolean frozen;

    public void freeze() {
        frozen = true;
    }

    @Override
    public void register(@NotNull NeosIdentifier id, @NotNull T value) {
        Objects.requireNonNull(id, "Registry identifier must not be null");
        Objects.requireNonNull(value, "Registry value must not be null");

        if (frozen) {
            throw new IllegalStateException("Cannot register " + id + ": registry is frozen");
        }

        if (entries.containsKey(id)) {
            throw new IllegalArgumentException("Identifier already registered: " + id);
        }

        entries.put(id, value);
    }

    @Override
    public @NotNull Optional<T> find(@NotNull NeosIdentifier id) {
        Objects.requireNonNull(id, "Registry identifier must not be null");

        return Optional.ofNullable(entries.get(id));
    }

    @Override
    public boolean contains(@NotNull NeosIdentifier id) {
        Objects.requireNonNull(id, "Registry identifier must not be null");

        return entries.containsKey(id);
    }

    @Override
    public @NotNull Set<NeosIdentifier> identifiers() {
        return Collections.unmodifiableSet(entries.keySet());
    }

    @Override
    public int size() {
        return entries.size();
    }

    public boolean isFrozen() {
        return frozen;
    }
}