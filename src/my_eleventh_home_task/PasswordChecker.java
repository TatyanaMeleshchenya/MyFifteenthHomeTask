package my_eleventh_home_task;

public class PasswordChecker {
    private Integer minLength = null;
    private Integer maxRepeats = null;

    public void setMinLength(int length) {
        if (length < 0) {
            throw new IllegalArgumentException
                    ("Минимальная длина пароля не может быть отрицательной.");
        }
        this.minLength = length;
    }

    public void setMaxRepeats(int maxRepeats) {
        if (maxRepeats <= 0) {
            throw new IllegalArgumentException
                    ("Максимальное количество повторений символа должно быть больше 0.");
        }
        this.maxRepeats = maxRepeats;
    }

    public boolean verify(String password) {
        if (minLength == null || maxRepeats == null) {
            throw new IllegalStateException
                    ("Настройки минимальной длины и максимального количества повторений должны быть установлены перед проверкой пароля.");
        }
        if (password == null || password.length() < minLength) {
            return false;
        }


        int currentRepeats = 1;
        for (int i = 1; i < password.length(); i++) {
            if (password.charAt(i) == password.charAt(i - 1)) {
                currentRepeats++;
                if (currentRepeats > maxRepeats) {
                    return false;
                }
            } else {
                currentRepeats = 1;
            }
        }
        return true;
    }
}
