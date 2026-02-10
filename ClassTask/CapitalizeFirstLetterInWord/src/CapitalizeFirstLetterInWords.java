
public class CapitalizeFirstLetterInWords {

    public String capitalizeFirstLetterInWords(String word) {

        char[] character = word.toCharArray();

        if (character.length > 0) {
            character[0] = Character.toUpperCase(character[0]);
        }

        for (int index = 1; index < character.length; index++) {
            if (character[index - 1] == ' ') {
                character[index] = Character.toUpperCase(character[index]);
            }
        }

        return new String(character);
    }

    public static void main(String[] args) {
        CapitalizeFirstLetterInWords obj = new CapitalizeFirstLetterInWords();
        System.out.println(obj.capitalizeFirstLetterInWords("a b c hello my friend"));
        System.out.println(obj.capitalizeFirstLetterInWords("okay y or n "));
        System.out.println(obj.capitalizeFirstLetterInWords("so bye"));

    }
}
