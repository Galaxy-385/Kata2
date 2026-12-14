package software.ulpgc;

public enum Gender {
    Male, Female, Unknown;

    public static Gender from(String value) {
        if (value == null || value.isBlank()) {
            return Unknown;
        }

        try {
            return Gender.valueOf(value.trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Unsupported gender: " + value, e);
        }
    }
}