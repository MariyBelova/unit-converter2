import java.util.Scanner;

public class Converter {

    static double convertTemperature(double v, char from, char to) {
        if (from == to) return v;
        double k = switch (from) {
            case 'C' -> v + 273.15;
            case 'F' -> (v - 32) * 5.0 / 9.0 + 273.15;
            case 'K' -> v;
            default -> Double.NaN;
        };
        return switch (to) {
            case 'C' -> k - 273.15;
            case 'F' -> (k - 273.15) * 9.0 / 5.0 + 32;
            case 'K' -> k;
            default -> Double.NaN;
        };
    }

    static double convertLength(double v, String from, String to) {
        double[] m = {1.0, 1000.0, 0.3048, 1609.344, 0.0254};
        String[] u = {"m", "km", "ft", "mi", "in"};
        int fi = -1, ti = -1;
        for (int i = 0; i < u.length; i++) {
            if (u[i].equals(from)) fi = i;
            if (u[i].equals(to)) ti = i;
        }
        if (fi < 0 || ti < 0) return Double.NaN;
        return v * m[fi] / m[ti];
    }

    static double parseNumber(String s) {
        String c = s.trim().replace(',', '.');
        if (c.indexOf('.') != c.lastIndexOf('.')) return Double.NaN;
        try {
            return Double.parseDouble(c);
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    public static void main(String[] args) {
        try {
            run();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Ошибка: ввод прерван.");
        }
    }

    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Конвертер единиц: 1 — температура, 2 — длина");
        String choice = sc.nextLine().trim();
        if (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Ошибка: выберите 1 или 2.");
            return;
        }
        boolean temp = choice.equals("1");
        String[] units = temp ? new String[]{"C", "F", "K"} : new String[]{"m", "km", "ft", "mi", "in"};
        System.out.println("Доступные единицы: " + String.join(", ", units));
        System.out.print("Из какой единицы: ");
        String from = sc.nextLine().trim();
        System.out.print("В какую единицу: ");
        String to = sc.nextLine().trim();
        boolean knownFrom = false, knownTo = false;
        for (String u : units) {
            if (u.equals(from)) knownFrom = true;
            if (u.equals(to)) knownTo = true;
        }
        if (!knownFrom || !knownTo) {
            System.out.println("Ошибка: неизвестная единица.");
            return;
        }
        System.out.print("Значение (можно с запятой): ");
        double value = parseNumber(sc.nextLine());
        if (Double.isNaN(value)) {
            System.out.println("Ошибка: значение должно быть числом.");
            return;
        }
        double result = temp ? convertTemperature(value, from.charAt(0), to.charAt(0))
                : convertLength(value, from, to);
        if (Double.isNaN(result)) {
            System.out.println("Ошибка перевода.");
            return;
        }
        long rounded = Math.round(result);
        if (Math.abs(result - rounded) < 1e-9) result = rounded;
        else result = Math.round(result * 100.0) / 100.0;
        System.out.println(value + " " + from + " = " + result + " " + to);
    }
}
