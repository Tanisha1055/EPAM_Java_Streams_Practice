package org.child1;
import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        List<Integer> arrls = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Optional<Integer> evenNum = arrls.stream()
                .filter((Integer val) -> val % 2 == 0)
                .reduce((Integer a, Integer b) -> a + b);
        System.out.println("Even sum :" + evenNum.orElse(0));
        List<String> ls = Arrays.asList("Anmol", "Ansh", "Rahul", "Kunal");
        List<String> als = ls.stream()
                .map((String val) -> val.toUpperCase())
                .filter((String val) -> val.startsWith("A"))
                .collect(Collectors.toList());
        System.out.println("Capital A:" + als);
        List<Employee> employees = List.of(new Employee("Anmol", 30, 5000),
                new Employee("Rahul", 35, 4000),
                new Employee("Kunal", 29, 4500));
        double totalSal = employees.stream()
                .filter((e) -> e.getAge() >= 30)
                .mapToDouble((e) -> e.getSal())
                .sum();
        System.out.println("Total sal of >30 age employees:" + totalSal);
        List<Integer> list1 = List.of(1, 3, 5, 6, 7);
        List<Integer> list2 = List.of(4, 5, 6, 8, 9);
        List<Integer> sortls = Stream.concat(list1.stream(), list2.stream())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Sorted Merged list:" + sortls);
        List<String> ostr = List.of("Ansh", "Atul", "Hemant", "Kunal");
//       ostr.stream()
//               .forEach((String str)-> System.out.println("Length of String:"+str+":"+str.length()));
//
        Map<Integer, List<String>> mp = ostr.stream()
                .collect((Collectors.groupingBy(String::length)));
        mp.forEach((key, val) -> System.out.println("Length:" + key + ",Names:" + val));
        List<Integer> arls = List.of(1, 3, 2, 4, 4, 4, 5, 5, 6, 7, 7, 8, 9, 9, 9, 9);
        Map<Integer, Long> freqmap = arls.stream()
                .collect(Collectors.groupingBy((num) -> num, Collectors.counting()));
        Optional<Map.Entry<Integer, Long>> maxEn = freqmap.entrySet().stream()
                .max(Map.Entry.comparingByValue());
        maxEn.ifPresent((entry) -> System.out.println("Max element:" + entry.getKey() + ",with freq:" + entry.getValue()));
        HashMap<String,Integer> hmp=new HashMap<>();
        hmp.put("5",5);
        hmp.put("6",13);
        hmp.put("7",14);
        hmp.put("8",8);
        hmp.put("9",9);
        List<String> lsh=hmp.entrySet().stream()
                .filter((Map.Entry<String,Integer> entry)->entry.getKey().equals(String.valueOf(entry.getValue())))
                .map((Map.Entry<String,Integer> entry)->entry.getKey()+"="+entry.getValue())
                .collect(Collectors.toList());
        System.out.println("String with equal val of key and val pairs:"+lsh);
        List<String> listr=List.of("Rahul","Sam","KunalKeshav","Piyush");
        Map<String,Integer> lmp=listr.stream()
                .collect(Collectors.toMap((String str)->str,String::length));
        Optional<Map.Entry<String,Integer>> lstrmp =lmp.entrySet().stream()
                .max((Map.Entry.comparingByValue()));
        lstrmp.ifPresent((entry)-> System.out.println("Longest string:"+entry.getKey()));
        List<Integer> lis=List.of(1,3,4,5,7,8,9);
        int[] slis=lis.stream().sorted()
                .mapToInt(Integer::intValue)
                .toArray();
        System.out.println("Third Largest number:"+slis[slis.length-3]);
        List<String> arrstr=List.of("Samir","Kunal","Damon");
        String constr=arrstr.stream().collect(Collectors.joining());
        System.out.println("Concatenated single string:"+constr);
        List<List<Integer>> lsls=new ArrayList<>();
        lsls.add(List.of(1,2,3));
        lsls.add(List.of(5,6,7));
        List<Integer> lsarr=lsls.stream()
                .flatMap((List<Integer> lsa)->lsa.stream())
                .collect(Collectors.toList());
        System.out.println("FatMap:"+lsarr);
        List<String> lstr=List.of("Str","Stri","String");
        Map<String,Integer> lst=lstr.stream().collect(Collectors.toMap((str)->str,String::length));
        Optional<Map.Entry<String,Integer>> longstr=lst.entrySet().stream()
                .filter((Map.Entry<String,Integer> mmp)->mmp.getKey().contains("Str"))
                .max(Map.Entry.comparingByValue());
        longstr.ifPresent((Map.Entry<String,Integer>lstring)->System.out.println("Longest matching string:"+lstring.getKey()));
        List<Integer> parInt=List.of(1,2,3,4,5,6,7,8,9);
        Map<Boolean,List<Integer>> par=parInt.stream().collect(Collectors.partitioningBy((num)->num%3==0));
        List<Integer> of3=par.get(true);
        List<Integer> other=par.get(false);
        System.out.println("Mul of 3 list:"+of3);
        System.out.println("other list:"+other);
        List<Integer> ars=List.of(1,2,3,4);
        String cstr=ars.stream().map((num)->num*num)
                .map(String::valueOf)
                .collect(Collectors.joining(","));
        System.out.println("Converted squared string:"+cstr);
        String ogstr="Hey there!";
        Map<Character,Long> freq=ogstr.chars()
                .mapToObj((c)->(char) c)
                .collect(Collectors.groupingBy((cha)->cha,Collectors.counting()));
        System.out.println("Freq of each element:"+freq);
        List<String> words=List.of("Hello","I","am","good!");
        Map<String,Long> freqw=words.stream().collect(Collectors.groupingBy((String word)->word,Collectors.counting()));
        System.out.println("Freq of each word:"+freqw);

    }

}