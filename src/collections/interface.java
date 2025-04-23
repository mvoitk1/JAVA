//////Liides
//////Liides (interface) on abstraktne klassilaadne struktuur, mis võib sisaldada erinevaid meetode
////// või konstantseid muutujaid. Liidest ennast otse kasutada ei saa, selle kasutamiseks tuleb mingis teises
////// konkreetses klassis liidese poolt ette antud meetodid implementeerida. Algses liideses defineeritakse
////// ainult meetodite nimed, parameetrid ja tagastustüübid, kuid meetodite sisu jäetakse tühjaks. Liidese
////// eesmärk on kirjeldada mingit objekti ning määrata, milline üldine funktsionaalsus sellel peaks olema.
//////
//////
//////Üldiselt saab liidese luua järnevalt:
//////
//////interface InterfaceNameHere {
//////    // Liidese sisu: muutujad, meetodid
//////}
//////Näiteks erinevate sõidukite jaoks võib esmalt luua üldise liidese sõiduki jaoks.
//////
//////public interface Vehicle {
//////    void start();
//////    void increaseSpeed(int increaseAmount);
//////}
//////Edaspidi saavad konkreetsed seda liidest implementeerida, kasutades implements võtmesõna.
//////
//////        Note
//////
//////Hea tava kohaselt tasub kasutada @Override annotatsiooni meetodi kohal mis implementeerib liidese meetodit.
//////
//////public class Car implements Vehicle {
//////
//////    int speed;
//////
//////    @Override
//////    public void start() {
//////        System.out.println("Car is starting");
//////    }
//////
//////    @Override
//////    public void increaseSpeed(int increaseAmount){
//////        speed = speed + increaseAmount;
//////    }
//////}
//////
//////public class Bike implements Vehicle {
//////
//////    int speed;
//////
//////    @Override
//////    public void start() {
//////        System.out.println("Bike is starting");
//////    }
//////
//////    @Override
//////    public void increaseSpeed(int increaseAmount){
//////        speed = speed + increaseAmount;
//////    }
//////}
//////Note
//////
//////Juhul kui liidest implementeeriv klass on abstraktne, siis ei pea kõiki liideses defineeritud meetodeid realiseerima.
//////
//////Üks klass saab implementeerida mitu liidest korraga.
//////
//////public class Plane implements Vehicle, SomeOtherInterface {
//////
//////    int speed;
//////
//////    @Override
//////    public void start() {
//////        System.out.println("Plane is starting");
//////    }
//////
//////    @Override
//////    public void increaseSpeed(int increaseAmount){
//////        speed = speed + increaseAmount;
//////    }
//////
//////    // Implement some other method from SomeOtherInterface
//////}
//////Liides saab ka teist liidest laiendada (extends).
//////
//////interface BaseVehicle {
//////    public void start();
//////}
//////
//////interface AirVehicle extends BaseVehicle {
//////    public void fly();
//////}
//////
//////public class Helicopter implements AirVehicle {
//////    @Override
//////    public void start() {
//////        System.out.println("Helicopter is starting");
//////    }
//////
//////    @Override
//////    public void fly() {
//////        System.out.println("Helicopter is taking off");
//////    }
//////}
//////Liides võib sisaldada default ja static meetodeid.
//////
//////interface TestInterface {
//////
//////    // abstract method (must be overridden)
//////    void calculateSum(int value1, int value2);
//////
//////    // default method (can be overridden)
//////    default void defaultPrint() {
//////        System.out.println("Default method executed");
//////    }
//////
//////    static void staticPrint() {
//////        System.out.println("Static method executed");
//////    }
//////}
//////
//////public class TestClass implements TestInterface {
//////
//////    @Override
//////    public void calculateSum(int value1, int value2) {
//////        System.out.println(value1 + value2);
//////    }
//////
//////    public static void main(String[] args) {
//////        TestClass testClass = new TestClass();
//////        testClass.calculateSum(4, 2);
//////        testClass.defaultPrint();
//////        TestInterface.staticPrint();
//////    }
//////}
////Loend ehk List
////Loend on korrastatud andmekogum, mis tähendab, et see säilitab elementide järjekorra.
//// Kui lisada elemendid loendisse, siis hiljem on nad lugemisel täpselt samas järjekorras kui sisestamisel.
////
////Javas on mitmeid erinevaid loendeid, kuid enim kasutatavad on Arraylist ning List.
////
////        ArrayList
////ArrayList on dünaamiline masiiv. See töötab enamjaolt nagu massiiv, kuid selle pikkus on dünaamiline.
//// Kui massiivis peab loomisel teadma, kui suur ta on, siis ArrayList'is ei ole seda tarvis teada.
//// Loend suureneb ise vastavalt vajadusele.
////
////ArrayList vs LinkedList
////Nii ArrayList kui ka LinkedList on kaks enimkasutatud listi tüüpi, mõlemal on omad eelised.
//// - ArrayList - ArrayListi on parem kasutada, kui võtta elemente suvalises järjekorras - LinkedList - LinkedListi
//// on parem kasutada, kui on vaja kiirelt lisada või eemaldada järjest listi elemente.
//Enum - konstantide loend
//enum tüüp on eriline andmetüüp, kus saab hoida eeldefineeritud konstante. Seda tüüpi muutuja saab sisaldada
// vaid ühte väärtust eeldefineeritud loendist.
//
//enum kirjeldatakse sarnaselt klassile. See sisaldab konstante, mis kirjutatakse Javas läbivalt suurte tähtedega.
//
//Näiteks kirjeldame ära liikumissuuna (kus diagonaalne liikumine pole lubatud):
//
//public enum Direction {
//    UP, DOWN, LEFT, RIGHT
//}
//enum'i tuleks kasutada juhul, kui on teada lõplik hulk võimalikke väärtusi. Näiteks eelneva liikumise näite
// puhul ei saa sellise koodi puhul esitada üles-vasakule liikumist.
//
//Kasutamine koodis
//enum väärtusi on võimalik võrrelda kas == võrdluse, equals() meetodi või switch valikuga. Näiteks:
//
//public enum DirectionExample {
//
//    public static Direction getDirection() {
//        // return something meaningful
//        return Direction.UP;
//    }
//    public static void main() {
//        Direction dir = getDirection();
//        if (dir == Direction.UP) {
//            // move up
//        } else if (dir == Direction.DOWN) {
//            // move down
//        } // etc
//    }
//    }
//Allpool kasutame switch'i.
//
//enum näide - nädalapäevad
//Kirjeldame enum'i:
//
//public enum Weekday {
//    MONDAY, TUESDAY, WEDNESDAY, THURSDAY,
//    FRIDAY, SATURDAY, SUNDAY
//}
//ja kasutame mingis meetodis järgnevat (getWeekday() tagastab näiteks aktiivse nädalapäeva):
//
//Weekday weekday = getWeekday();
//switch (weekday) {
//        case MONDAY:
//        case TUESDAY:
//        case WEDNESDAY:
//        case THURSDAY:
//        case FRIDAY:
//        System.out.println("work!");
//        break;
//                case SUNDAY:
//        case SATURDAY:
//        System.out.println("party!");
//        break;
//                }
//Kuna enum saab sisaldada vaid piiratud koguse väärtusi, siis eelmise näite võib kirjutada ka selliselt:
//
//        switch (weekday) {
//        case SATURDAY:
//        case SUNDAY:
//        System.out.println("party!");
//        break;
//default:
//        System.out.println("work!");
//        break;
//                }
//Lisainformatsioon koos enum tüübiga
//Lisaks konstandi nimele on võimalik igale väärtusele kaasa anda erinevaid lisaväärtusi.
//
//Järgnevas näites loome Weekday enum'i teise klassi sees. Sama kood võiks olla eraldi failis Weekday.java.
//
//public class WeekdayUsageAdvanced {
//    enum Weekday {
//        MONDAY(true), TUESDAY(true), WEDNESDAY(true), THURSDAY(true),
//        FRIDAY(true), SATURDAY(false), SUNDAY(false);
//
//        private final boolean workingDay;
//
//        Weekday(boolean workingDay) {
//            this.workingDay = workingDay;
//        }
//
//        public boolean isWorkingDay() {
//            return workingDay;
//        }
//    }
//
//    public static Weekday getWeekday() {
//        // do something here
//        return Weekday.SUNDAY;
//    }
//
//    public static void main(String[] args) {
//        Weekday weekday = getWeekday();
//        if (weekday.isWorkingDay()) {
//            System.out.println("work!");
//        } else {
//            System.out.println("party!");
//        }
//    }
//}
//Nüüd on iga enum konstandiga määratud lisaväärtus - kas tegemist on tööpäevaga.
// MONDAY(true) käivitab konstruktori, kuhu antakse argument true ette. Selle väärtus määratakse workingDay muutujasse.
// final muutuja tähendab seda, et selle väärtust enam muuta ei saa. Weekday enum'il on avalik meetod isWorkingDay(),
// mis iga nädalapäeva kohta tagastab vastava väärtuse. Laupäev ja pühapäev ei ole tööpäevad, ülejäänud on.
//
//Alternatiiv - kasutada tavalisi konstante
//Nädalapäevade esitamiseks võib kasutada näiteks täisarv tüüpi (int) konstante:
//
//public static final int MONDAY = 1;
//public static final int TUESDAY = 2;
//public static final int WEDNESDAY = 3;
//public static final int THURSDAY = 4;
//public static final int FRIDAY = 5;
//public static final int SATURDAY = 6;
//public static final int SUNDAY = 7;
//
//
//public static void getSchedule() {
//    int weekday = getWeekday();
//    if (weekday < SATURDAY) {
//        // working days
//    } else {
//        // weekend
//    }
//}
//Aga mis juhtub, kui getWeekday() tagastab 8? Sellisel juhul meie kood arvestaks, et tegemist on nädalavahetusega.
// Sellist väärtust ei tohiks üldse lubada. enum'i kasutades sellist probleemi ei teki.
// Samuti on ühte tüüpi asjad grupeeritud ühe enum'i alla. Kui viimases näiteks oleks veel konstandid kuude kohta,
// siis võivad konstandid segamini minna (antud näites saab nime järgi üheselt aru, millega tegemist,
// aga mõne muu näite puhul ei pruugi saada). enum'i puhul oleks eraldi Weekday ja Month tüübid.