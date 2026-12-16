abstract class PaymentMethod{
    protected double balance;
    
    public abstract  boolean hasEnough(double totalcost);
    public abstract  void getBalance(double input);
    public abstract  boolean pay(double totalcost);
    public abstract  void addBalance(double input);
}

class Cash extends PaymentMethod{
    @Override
    public boolean hasEnough(double totalcost){
        return this.balance >= totalcost;
    }
    @Override
    public boolean pay(double totalcost){
        if(this.balance < totalcost){
            return false;
        }
        this.balance -= totalcost;
        return true;
    }
   @Override
    public void getBalance(double input){
        this.balance = input;
        return;
    }
    @Override
    public void addBalance(double input){
        this.balance += input;
        return;
    }
    
}

class Maya extends PaymentMethod{
    @Override
    public boolean hasEnough(double totalcost){
        return this.balance >= totalcost;
    }
    @Override
    public boolean pay(double totalcost){
        if(this.balance < totalcost){
            return false;
        }
        this.balance -= totalcost;
        return true;
    }
   @Override
    public void getBalance(double input){
        this.balance = input;
        return;
    }
    @Override
    public void addBalance(double input){
        this.balance += input;
        return;
    }
}
class GCash extends PaymentMethod{
    @Override
    public boolean hasEnough(double totalcost){
        return this.balance >= totalcost;
    }
    @Override
    public boolean pay(double totalcost){
        if(this.balance < totalcost){
            return false;
        }
        this.balance -= totalcost;
        return true;
    }
   @Override
    public void getBalance(double input){
        this.balance = input;
        return;
    }
    @Override
    public void addBalance(double input){
        this.balance += input;
        return;
    }
}