class Complexnumber{
    int real;
    int iotha;

    Complexnumber(int r, int i){
        this.real=r;
        this.iotha=i;
    }

    static Complexnumber sum(Complexnumber x, Complexnumber y){
        return new Complexnumber((x.real + y.real) , (x.iotha + y.iotha));
    }
    // Complexnumber difference(Complexnumber x, Complexnumber y){
    //     return new Complexnumber ((x.real - y.real) , (x.iotha - y.iotha));
    // }
    // Complexnumber product(Complexnumber x, Complexnumber y){
    //     return new Complexnumber ((x.real * y.real) - (x.iotha * y.iotha), (x.real * y.iotha) - (y.real * x.iotha));
    // }

    void printt(){
        System.out.println(real + " + "+ iotha+"i");
    }
}

public class SP_76 {
    public static void main(String[] args){
        Complexnumber a = new Complexnumber(5, 10);
        Complexnumber b = new Complexnumber(5, 10);
        
        Complexnumber ans = Complexnumber.sum(a, b);

        ans.printt();
    }
}