public class KirLat {
        public static String cyrillicToLatin(String text) {
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);
                result.append(mapChar(ch));
            }
            return result.toString();
        }
        private static String mapChar(char ch) {
            return switch (ch) {
                case 'А' -> "A"; case 'а' -> "a";
                case 'Б' -> "B"; case 'б' -> "b";
                case 'В' -> "V"; case 'в' -> "v";
                case 'Г' -> "G"; case 'г' -> "g";
                case 'Д' -> "D"; case 'д' -> "d";
                case 'Е' -> "E"; case 'е' -> "e";
                case 'Ё' -> "Yo"; case 'ё' -> "yo";
                case 'Ж' -> "Zh"; case 'ж' -> "zh";
                case 'З' -> "Z"; case 'з' -> "z";
                case 'И' -> "I"; case 'и' -> "i";
                case 'Й' -> "Y"; case 'й' -> "y";
                case 'К' -> "K"; case 'к' -> "k";
                case 'Л' -> "L"; case 'л' -> "l";
                case 'М' -> "M"; case 'м' -> "m";
                case 'Н' -> "N"; case 'н' -> "n";
                case 'О' -> "O"; case 'о' -> "o";
                case 'П' -> "P"; case 'п' -> "p";
                case 'Р' -> "R"; case 'р' -> "r";
                case 'С' -> "S"; case 'с' -> "s";
                case 'Т' -> "T"; case 'т' -> "t";
                case 'У' -> "U"; case 'у' -> "u";
                case 'Ф' -> "F"; case 'ф' -> "f";
                case 'Х' -> "Kh"; case 'х' -> "kh";
                case 'Ц' -> "Ts"; case 'ц' -> "ts";
                case 'Ч' -> "Ch"; case 'ч' -> "ch";
                case 'Ш' -> "Sh"; case 'ш' -> "sh";
                case 'Щ' -> "Shch"; case 'щ' -> "shch";
                case 'Ъ' -> ""; case 'ъ' -> "";
                case 'Ы' -> "Y"; case 'ы' -> "y";
                case 'Ь' -> ""; case 'ь' -> "";
                case 'Э' -> "E"; case 'э' -> "e";
                case 'Ю' -> "Yu"; case 'ю' -> "yu";
                case 'Я' -> "Ya"; case 'я' -> "ya";
                default -> String.valueOf(ch);
            };
        }
        public static void main(String[] args) {
            String text = "Привет, программирование!";
            System.out.println("Кириллица: " + text);
            System.out.println("Латиница: " + cyrillicToLatin(text));
        }
    }

