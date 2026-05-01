public enum StudentLevel {

    // enum constants
    FRESHMAN(1),
    SOPHOMORE(2),
    JUNIOR (2),
    SENIOR(4);

    //private file
    private int code;


    // A constructor
    StudentLevel (int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }


}
