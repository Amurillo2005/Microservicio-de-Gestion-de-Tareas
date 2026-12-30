package demo.microservicio_gestion_de_tareas_jdbc.Converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;
import demo.microservicio_gestion_de_tareas_jdbc.TaskStatus.TaskStatus;

@Component
public class StringToTaskStatusConverter implements Converter<String, TaskStatus> {

    @Override
    public TaskStatus convert(String source) {
        return TaskStatus.fromValue(source);
    }
    
}
