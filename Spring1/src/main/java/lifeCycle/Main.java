package lifeCycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        /*we use abstract application context method bcz we want to call destroy method */

        AbstractApplicationContext context = new ClassPathXmlApplicationContext("lifeCycle.xml");
        Samosa S1 =(Samosa) context.getBean("S1");
        System.out.println(S1);
        context.registerShutdownHook();
    }
}
