public class Processing {
    private  int num;
    private String date;
     private int cost;
       public void setNum(int num) {
        this.num = num;
    }
    public Processing() {
        
    }
    public int getNum() {
        return num;
    }
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public int getCost() {
        return cost;
    }
    public void setCost(int cost) {
        this.cost = cost;
    }
    public Processing(int num ,String date, int cost) {
        this.num = num;
        this.date = date;
        this.cost = cost;
    }
    @Override
    public String toString() {
        return "num=" + num + ", date=" + date + ", cost=" + cost ;
    }
}
