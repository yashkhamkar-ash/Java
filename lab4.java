interface Banking {
    void display(int balance,int withdraw);

}
class transaction implements Banking {
    
    public void display(int balance, int withdraw) {
        try {
            if (balance > withdraw) {
                System.out.println(balance+" Amount is withdraw successfully");

            }else{
                System.out.println("low balance");
            }

        }
        catch (Exception i){
            throw new RuntimeException(i);
        }


    }
}
class main{
    public static void main (String[]args){
        transaction tr=new transaction();
        tr.display(5000,1000);


    }
}
