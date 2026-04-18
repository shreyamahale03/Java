class Inventory <T>{
    T product;

    void addProduct(T product){
        this.product=product;
    }
    T getProduct(){
        return product;
    }
}
class Electronics{
    String name;
    double price;

    Electronics(String name, double price){
        this.name=name;
        this.price=price;
    }
    public String toString(){
        return "Clothing :"+name +",Price :"+price;

}}
class Clothing{
    String name;
    String size;

    Clothing(String name, String size){
        this.name=name;
        this.size=size;
    }
    public String toString(){
        return "Clothing :"+name +"Size :"+size;

}}
class Test {
    public static void main(String[] args) {
        Inventory<Electronics>env1= new Inventory<>();
        Electronics e1 = new Electronics("Laptop",85000);
        env1.addProduct(e1);

        Inventory<Clothing>clth= new Inventory<>();
        Clothing c1 = new Clothing("Jeans","M");
        clth.addProduct(c1);

        System.out.println(env1.getProduct());
        System.out.println(clth.getProduct());
        
    }

    
}