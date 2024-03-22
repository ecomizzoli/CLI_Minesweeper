package Model.Custom_DS;

public class CharedInt implements CharedIntInterface {

    private int value;
    private Character character;

    public CharedInt(int value) {
        char letter = 'A';
        int index = letter;

        index += value;
        letter = (char) index;

        this.value = index;
        this.character = Character.valueOf(letter);
    }

    @Override
    public int getInteger() {
        return this.value;
    }
    @Override
    public char getChar() {
        return this.character;
    }
}
