public class atv11 {

    public int contarPares(int n) {
        int cont = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) cont++;
        }
        return cont;
    }
}
