package Reference;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("reference.xml");
      A temp = (A)  context.getBean("aref");
        System.out.println(temp.getX());
    }
}
