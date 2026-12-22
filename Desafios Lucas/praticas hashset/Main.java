import java.util.HashSet;
import java.util.Set;

public class Main {

    public static boolean isDuplicateNumber(int[] lista){
        //para cada numero(valor ou tipo selecionado) apos os :(algo vai acontecer) em lista(de onde vai acontecer)
        Set<Integer> nums = new HashSet<>();
        for (int num:lista){
            if(nums.contains(num)) return true;
            nums.add(num);
        }
        return false;
    } 
    public static void main(String[] args) {
        int[] numeros = {1,2,3,4,5,7,8,9,};
        int[] primos = {2,2,3,5,7,9,};
       System.out.println(isDuplicateNumber(primos));
       System.out.println(isDuplicateNumber(numeros));
    }
}
