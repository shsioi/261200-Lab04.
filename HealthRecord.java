//680610797 Sutinnawat Jantaraworachet
public class HealthRecord {
    // Instance field
    private int height;  // person's height in centimeters

    // Constants (static final)
    private static final int MIN_PERMITTED_HEIGHT = 30;         //ตั้งความสูงคนแบบเปลี่ยนแปลงไม่ได้
    private static final int MAX_PERMITTED_HEIGHT = 275;         //static คงที่
    private static final int DEFAULT_HEIGHT = 165;             //final สุดท้าย

    // TODO: Initialize appropriately
    // Class-level tracking (static)
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;        //ค่าเริ่มต้นก่อนรับค่าแรกสุด
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;                               // count number of objects/updates
    private static double averageHeight = 0.0;

    public HealthRecord(int height) {
        this.setHeight(height);
    }

    public int getHeight() {
        return height;
    } //บอกความสูงเหมือนกันแต่ ไม่มีคำนำ

    public void setHeight(int height) {
        if (MIN_PERMITTED_HEIGHT <= height && MAX_PERMITTED_HEIGHT >= height)//ถ้า สูง มากกว่าเท่ากับ สูงน้อยสุด และ สูง น้อยกว่าเท่ากับ สูงมากสุด
            this.height = height;
        else
            this.height = DEFAULT_HEIGHT; //ถ้าเกินหรือน้อยกว่าเป็นdefault

        if (this.height > tallestHeight)//check tallest
            tallestHeight = this.height;//setnew tallest

        if (this.height < shortestHeight)// check small
            shortestHeight = this.height;//set sallest

        // `สูตรการคำนวนค่าเฉลี่ย ในกรณีเพิ่มค่าได้ y' = (y * n + x) / (n + 1)
        averageHeight = (averageHeight * counter + this.height) / (counter + 1);
        counter++;

    }

    public static int getTallestHeight() {
        return tallestHeight; //send msg
    }

    public static int getShortestHeight() {
        return shortestHeight; //send msg
    }

    public String getDetails() {
        return "Height (cm): " + getHeight(); //บอกความสูง
    }

    public static double getAverageHeight() { return averageHeight; }//บอกค่าเฉลี่ย ของ ความสูง

    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight()+
                "The average height (cm): " + getAverageHeight();//บอกความสูงเหมือนกันแต่บอกสูงสุดต่ำสุด และ ค่าเฉลี่ย
    }
}