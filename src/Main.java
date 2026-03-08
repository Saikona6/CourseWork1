import java.util.ArrayDeque; // ПОДКЛЮЧАЮТСЯ ГОТОВЫЕ ИНСТРУМЕНТЫ ДЖАВЫ
import java.util.HashMap;
import java.util.Scanner;

public class Main {
//СОЗДАЮ ПЕРЕМЕННЫЕ И МАССИВЫ
    static ArrayDeque<String> line = new ArrayDeque<>();
    static HashMap<String, Integer> whenarrived = new HashMap<>();
    static int time = 0;
    static int served = 0;
    static long wait = 0;
    static String h = "(S)HE IS ALREADY CAME.";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("__CAFETERIA LINE MANAGER__");
        System.out.println("DO YOU NEED SOME HELP?");

        while (true) {   // СОЗДАЮ ЦИКЛ
            String menu = sc.nextLine();
            if (menu.isEmpty()) continue;
                                                                //МЕНЮ
            if (menu.equalsIgnoreCase("HELP")) {
                System.out.println("HERE YOUR COMMANDS");
                System.out.println("ARRIVE");
                System.out.println("VIP");
                System.out.println("SERVE");
                System.out.println("LEAVE");
                System.out.println("PEEK");
                System.out.println("SIZE");
                System.out.println("PRINT");
                System.out.println("TICK");
                System.out.println("STATS");
                System.out.println("EXIT");
            }

                            // ARRIVE COMMAND
        else if (menu.equalsIgnoreCase("ARRIVE")) {
            String name = sc.nextLine();
if (name.isEmpty()|| name.contains(" ")) { //ПРОВЕРКА НА ПРАВИЛЬНОСТЬ ВВОДА ПОЛЬЗОВАТЕЛЯ
    System.out.println("YOU DID SOMETHING WRONG. TRY AGAIN.");
}
else if(whenarrived.containsKey(name)) {
    System.out.println("(S)HE IS ALREADY CAME"); }
else {
    line.addLast(name);
    whenarrived.put(name, time);
    System.out.println(name + " " +  "CAME.");
}
        }

                          //VIP_ARRIVE
else if (menu.equalsIgnoreCase("VIP")) {
String name = sc.nextLine();
if (name.isEmpty() || name.contains(" ")) {
    System.out.println("YOU DID SOMETHING WRONG. TRY AGAIN.");
}else if(whenarrived.containsKey(name)){
    System.out.println("(S)HE IS ALREADY CAME");}
else {
    line.addFirst(name);
    whenarrived.put(name, time);
    System.out.println("OUR SUPER COOL VIP " + name + " CAME!");
}
                }

                                        //SERVE
        else if (menu.equalsIgnoreCase("SERVE")){
            if (line.isEmpty()){
                System.out.println("NOBODY CAME...");
            } else {
            String name = line.removeFirst();
int waiting = time - whenarrived.get(name);
wait += waiting;
served++;
whenarrived.remove(name);
                System.out.println("SERVED " + name + " (WAITED" + " " + waiting + ")");
            }
     }
                                     //LEAVE
        else if (menu.equalsIgnoreCase("LEAVE")){
                System.out.println("WHO IS GONE?");
                String name = sc.nextLine();
                if (line.removeFirstOccurrence(name)) {
                    whenarrived.remove(name);
                    System.out.println(name + " LEFT.");
                } else {
                    System.out.println("WE DON'T KNOW HIM.");
                }
            }

                                     //PEEK
        else if (menu.equalsIgnoreCase("PEEK")) {
            if(line.isEmpty())
                System.out.println("LINE IS EMPTY.");
            else System.out.println("NEXT " + line.peekFirst());

            }

                                     //SIZE
else if (menu.equalsIgnoreCase("SIZE")){
                System.out.println("LINE: " + line + " : " + "("+line.size()+")");
            }

                                     //PRINT
else if (menu.equalsIgnoreCase("PRINT")){
                System.out.println(line);
            }
                                     //TICK
else if (menu.equalsIgnoreCase("TICK")){
                System.out.println("MINUTES: ");
                int minute = Integer.parseInt(sc.nextLine());
                if (minute >= 0) {
                    time += minute;
                    System.out.println("TIME INCREASED BY " + minute);
                }else{
                    System.out.println("YOU DID SOMETHING WRONG.");
                }
            }

                                     //STATS
else if (menu.equalsIgnoreCase("STATS")){
                System.out.println("SERVED: " + served);
                System.out.println("IN LINE: " + line.size());
                if (served > 0){
                    //double avgwait = (double) wait / served;
                    System.out.println("AVERAGE WAIT " + (double) wait / served + " MINUTES.");
                } else {
                    System.out.println("AVERAGE WAIT: 0.");
                }
            }

                                    //EXIT
else if(menu.equalsIgnoreCase("EXIT")){
                System.out.println("GOOD BYE!");
                break;
            }


//TESTING. EXPERIMENT
else if(menu.equalsIgnoreCase("TEST")){
                System.out.println("RUNNING TEST...");
                System.out.println("testing on 1000 students...");

                long timetime = 0; // ОБЩЕЕ ВРЕМЯ ВСЕХ ТЕСТОВ
                int trys = 5; // КОЛИЧЕСТВО ПОПЫТОК

                for (int t = 0; t < trys; t++){
                    ArrayDeque<String> test = new ArrayDeque<>();
                    long start = System.nanoTime();
                    for(int i = 0; i < 1000; i++) {
                        test.addLast("STUDENT" + i);
                    }

                long end = System.nanoTime();
                System.out.println("RUN" + (t+1) + ": " + (end - start) + " ns.");
                timetime += (end - start);
            }
                System.out.println("AVERAGE TIME: " + (timetime / trys) + " ns.");
                System.out.println("TEST FINISHED!");
        }}}}



