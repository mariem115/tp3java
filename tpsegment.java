public class tpsegment {
    public class Point {
        int abs;
        int ord;
        String nom;

        public Point() {
            this.abs = 0;
            this.ord = 0;
            this.nom = "O";
        }

        public Point(int x, int y, String nom) {
            this.abs = x;
            this.ord = y;
            this.nom = nom;
        }

        public void affiche() {
            System.out.println(nom + "(" + abs + ", " + ord + ")");
        }

        public double distance(Point autre) {
            int dx = this.abs - autre.abs;
            int dy = this.ord - autre.ord;
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    public class Segment {
        Point extr1;
        Point extr2;

        public Segment() {
            this.extr1 = new Point();
            this.extr2 = new Point();
        }

        public Segment(Point p1, Point p2) {
            this.extr1 = p1;
            this.extr2 = p2;
        }

        public String toString() {
            return "[" + extr1.nom + " " + extr2.nom + "]";
        }

        public double longueur() {
            return extr1.distance(extr2);
        }

        public boolean appartient(Point p) {
            return (p.abs == extr1.abs && p.ord == extr1.ord) ||
                    (p.abs == extr2.abs && p.ord == extr2.ord);
        }

        public void translaterSeg(int a, int b) {
            extr1.abs += a;
            extr1.ord += b;
            extr2.abs += a;
            extr2.ord += b;
        }
    }

    public class TestSegment {
        public static void main(String[] args) {
            Point A = new Point(1, 2, "A");
            Point B = new Point(4, 6, "B");
            Point C = new Point(0, 0, "C");

            Segment seg1 = new Segment(A, B);
            Segment seg2 = new Segment();

            A.affiche();
            B.affiche();

            System.out.println("Segment 1 : " + seg1.toString());
            System.out.println("Longueur de seg1 : " + seg1.longueur());

            System.out.println("Segment 2 : " + seg2.toString());
            System.out.println("Longueur de seg2 : " + seg2.longueur());

            System.out.println("Le point A appartient à seg1 ? " + seg1.appartient(A));
            System.out.println("Le point C appartient à seg1 ? " + seg1.appartient(C));

            seg1.translaterSeg(1, 1);
            System.out.println("Après translation :");
            A.affiche();
            B.affiche();
            System.out.println("Nouvelle longueur de seg1 : " + seg1.longueur());
        }
    }
}
