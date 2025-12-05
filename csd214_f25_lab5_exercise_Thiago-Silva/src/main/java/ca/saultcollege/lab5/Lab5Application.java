package ca.saultcollege.lab5;

import ca.saultcollege.lab5.entities.*;
import ca.saultcollege.lab5.repositories.*;
import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;
import java.util.Random;

/**
 * Lab5Application loads sample data into the database at startup
 * using CommandLineRunner and Faker.
 */
@SpringBootApplication
public class Lab5Application implements CommandLineRunner {

    @Autowired
    private BookEntityRepository bookRepository;

    @Autowired
    private MagazineEntityRepository magazineRepository;

    @Autowired
    private DiscMagEntityRepository discMagRepository;

    @Autowired
    private TicketEntityRepository ticketRepository;

    private final Faker faker = new Faker();
    private final Random random = new Random();

    public static void main(String[] args) {
        SpringApplication.run(Lab5Application.class, args);
    }

    /**
     * run() is executed once the application starts.
     * It seeds the database with random sample data.
     */
    @Override
    public void run(String... args) {

        //Seed Books
        for (int i = 0; i < 5; i++) {
            BookEntity b = new BookEntity(
                    faker.book().title(),
                    faker.number().randomDouble(2, 10, 50),
                    faker.number().numberBetween(1, 20),
                    faker.book().author()
            );
            bookRepository.save(b);
        }

        // Seed Magazines =
        for (int i = 0; i < 5; i++) {
            MagazineEntity m = new MagazineEntity(
                    faker.commerce().productName(),
                    faker.number().randomDouble(2, 5, 20),
                    faker.number().numberBetween(1, 30),
                    faker.number().numberBetween(10, 100),
                    new Date()
            );
            magazineRepository.save(m);
        }

        //Seed DiscMags
        for (int i = 0; i < 5; i++) {
            DiscMagEntity d = new DiscMagEntity(
                    faker.commerce().productName(),
                    faker.number().randomDouble(2, 5, 20),
                    faker.number().numberBetween(1, 30),
                    faker.number().numberBetween(5, 50),
                    new Date(),
                    random.nextBoolean()
            );
            discMagRepository.save(d);
        }

        //Seed Tickets
        for (int i = 0; i < 5; i++) {
            TicketEntity t = new TicketEntity(
                    faker.commerce().department(),
                    faker.number().randomDouble(2, 20, 200)
            );
            ticketRepository.save(t);
        }

        System.out.println("=== Database Seeding Complete ===");
    }
}
