package sk.martiska.taskmanager.task_manager_app.config;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.zalando.problem.spring.web.advice.ProblemHandling;

@ControllerAdvice
public class ErrorHandlerConfig implements ProblemHandling {

}
