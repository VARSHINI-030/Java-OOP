public class Basic {
        int rollno = 0;
        int marks= 0;
        int cutoff=0;
        void play(){
            System.out.println("District Player");
        }
        public static void main(String[] args){
            Basic a1 = new Basic();
            Basic a2 = new Basic();
            a1.rollno = 10;
            a1.marks = 90;
            a1.cutoff = 180;
            a2.rollno = 20;
            a2.marks = 95;
            a2.cutoff = 190;
            System.out.println(a1.rollno);
            System.out.println(a1.marks);
            System.out.println(a1.cutoff);
            System.out.println(a2.rollno);
            System.out.println(a2.marks);
            System.out.println(a2.cutoff);
        }
    }
