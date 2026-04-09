package fsad.lab04b;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import fsad.lab04b_annotationconfig.Student;
import config.AppConfig;
//import fsad.lab04b_annotationconfig.*;

public class App {

    public static void main(String[] args) {

        @SuppressWarnings("resource")
		ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Student student = context.getBean(Student.class);
        student.display();
    }
}