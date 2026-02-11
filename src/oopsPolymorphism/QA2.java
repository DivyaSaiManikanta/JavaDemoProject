package oopsPolymorphism;
//Run Time Polymorphism decision was made at RUN TIME
public class QA2 extends QA1 {

    @Override
    public void testApplication() {
        System.out.println("QA2 performs automation testing");
    }

    public static void main(String[] args) {

        QA2 qa = new QA2();   // Parent reference, Child object
        qa.testApplication(); // Runtime polymorphism
    }
}


