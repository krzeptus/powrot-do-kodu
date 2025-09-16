import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class WczytywanieListyQuicksort {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Integer> liczby = new ArrayList<>();
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Wprowadz liste liczb do posortowania (wprowadz '.', aby zakonczyc)");

        while(scanner.hasNextLine()){
            String linia = scanner.nextLine();
            if(linia.equalsIgnoreCase(".")){
                break;
            }
            try{
                int liczba = Integer.parseInt(linia);
                liczby.add(liczba);
            } catch (NumberFormatException e){
                System.out.println("Nieprawidlowy format liczby, prosze wpisac liczbe calkowita lub zakonczyc '.'");
            }
        }
        int[] array = new int[liczby.size()];
        for ( int i = 0; i < liczby.size(); i++){
            array[i] = liczby.get(i);
        }
        QuickSortRandomPivot quickSort = new QuickSortRandomPivot();
        System.out.println(" Przed sortowaniem: ");
        quickSort.printArray(array);
        quickSort.quickSort(array, 0 , liczby.size() - 1);
        System.out.println("Posortowana lista: ");
        quickSort.printArray(array);
        }
    }

