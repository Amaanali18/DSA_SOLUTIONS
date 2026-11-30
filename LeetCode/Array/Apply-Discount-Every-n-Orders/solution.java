class Cashier {

    int n , call = 0 , discount;
    HashMap<Integer,Integer> map;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        map = new HashMap<>();
        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        call += 1;
        double bill = 0;
        for(int i=0;i<amount.length;i++){
            bill += (amount[i]*map.get(product[i]));
        }
        if(call == n){
            call = 0;
            bill /= 100;
            bill *= (100-discount);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */