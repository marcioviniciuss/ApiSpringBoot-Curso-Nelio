package com.marcioviniciuss.springcurso.configuration;

import com.marcioviniciuss.springcurso.entities.Order;
import com.marcioviniciuss.springcurso.entities.User;
import com.marcioviniciuss.springcurso.repositories.OrderRepository;
import com.marcioviniciuss.springcurso.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.Instant;
import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public void run(String... args) throws Exception {
        User u1 = new User(null, "Maria Brown", "maria@gmail.com", "988888888", "123456");
        User u2 = new User(null, "Alex Green", "alex@gmail.com", "977777777", "123456");
        User u3  = new User(null, "John Smith", "john@gmail.com", "966666666", "123456");
        User u4  = new User(null, "Ana Silva", "ana@gmail.com", "955555555", "123456");
        User u5  = new User(null, "Lucas Pereira", "lucas@gmail.com", "944444444", "123456");
        User u6  = new User(null, "Emily Johnson", "emily@gmail.com", "933333333", "123456");

        Order o1 = new Order(null, Instant.parse("2019-06-20T19:53:07Z"), u1);
        Order o2 = new Order(null, Instant.parse("2019-07-21T03:42:10Z"), u2);
        Order o3 = new Order(null, Instant.parse("2019-07-22T15:21:22Z"), u1);
        Order o4 = new Order(null, Instant.parse("2019-08-01T10:15:30Z"), u3);
        Order o5 = new Order(null, Instant.parse("2019-08-02T14:47:00Z"), u4);
        Order o6 = new Order(null, Instant.parse("2019-08-03T09:05:12Z"), u5);
        Order o7 = new Order(null, Instant.parse("2019-08-04T22:18:45Z"), u6);
        Order o8 = new Order(null, Instant.parse("2019-08-05T16:33:20Z"), u2);
        Order o9 = new Order(null, Instant.parse("2019-08-06T11:59:59Z"), u1);
        Order o10 = new Order(null, Instant.parse("2019-08-07T08:41:10Z"), u4);
        Order o11 = new Order(null, Instant.parse("2019-08-08T19:26:50Z"), u6);

        userRepository.saveAll(Arrays.asList(u1, u2, u3, u4, u5, u6));
        orderRepository.saveAll(Arrays.asList(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11));
    }

}
