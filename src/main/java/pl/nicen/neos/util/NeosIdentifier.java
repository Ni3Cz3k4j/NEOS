package pl.nicen.neos.util;

import pl.nicen.neos.exception.InvalidNeosIdentifierException;

public final class NeosIdentifier {
    public static final char NAMESPACE_SEPARATOR = ':'; //this is not going to change probably never ever

    private final String namespace;
    private final String path;

    public NeosIdentifier(String namespace, String path) {
        this.namespace = validateNamespace(namespace, path);
        this.path = validatePath(namespace, path);
    }

    public static NeosIdentifier of(String namespace, String path) {
        return new NeosIdentifier(namespace, path);
    }

    public static NeosIdentifier of(String id) {
        if (id == null) {
            throw new InvalidNeosIdentifierException("Identifier ID must not be null");
        }

        int separator = id.indexOf(NAMESPACE_SEPARATOR);

        if (separator <= 0 || separator == id.length() - 1 || id.indexOf(NAMESPACE_SEPARATOR, separator + 1) != -1) {
            throw new InvalidNeosIdentifierException("Expected namespace:path got: " + id);
        }

        return of(id.substring(0, separator), id.substring(separator + 1));
    }

    private static String validateNamespace(String namespace, String path) {
        if (!isNamespaceValid(namespace)) {
            throw new InvalidNeosIdentifierException("Non a-z, 0-9, _.- character in namespace of location: " + namespace + ":" + path);
        }

        return namespace;
    }

    private static String validatePath(String namespace, String path) {
        if (!isPathValid(path)) {
            throw new InvalidNeosIdentifierException("Non a-z, 0-9, _.-/ character in path of location: " + namespace + ":" + path);
        }

        return path;
    }

    public static boolean isNamespaceValid(String namespace) {
        if (namespace == null || namespace.isEmpty()) {
            return false;
        }

        for (int i = 0; i < namespace.length(); i++) {
            if (!isNamespaceCharacterValid(namespace.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    public static boolean isNamespaceCharacterValid(char character) {
        return character == '_'
                || character == '-'
                || character == '.'
                || character >= 'a' && character <= 'z'
                || character >= '0' && character <= '9';
    }

    public static boolean isPathValid(String path) {
        if (path == null || path.isEmpty()) {
            return false;
        }

        for (int i = 0; i < path.length(); i++) {
            if (!isPathCharacterValid(path.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    public static boolean isPathCharacterValid(char character) {
        return character == '/' //the only differnce between path characters and namespace chars is the slash - '/'
                || isNamespaceCharacterValid(character);
    }

    public String getNamespace() {
        return namespace;
    }

    public String getPath() {
        return path;
    }

    @Override
    public String toString() {
        return namespace + NAMESPACE_SEPARATOR + path;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof NeosIdentifier other)) {
            return false;
        }

        return namespace.equals(other.namespace) && path.equals(other.path);
    }

    @Override
    public int hashCode() {
        return 31 * namespace.hashCode() + path.hashCode();
    }
}