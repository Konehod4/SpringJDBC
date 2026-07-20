package org.example.tennisplayer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

@SpringBootApplication
public class TennisPlayerApplication implements CommandLineRunner  {

    @Autowired
    PlayerDao playerDao;
    private static final Logger log = LoggerFactory.getLogger(TennisPlayerApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(TennisPlayerApplication.class, args);
    }

    public void run(String[] args) throws Exception{
        log.info("All Players Data {}", playerDao.getAllPlayers());
        System.out.println();
        log.info("{}",playerDao.getPlayerById(2));

        log.info("{}", playerDao.insertPlayer(new Player(4, "Thiem", "Austria", new Date(System.currentTimeMillis()), 17)));
        log.info("All Players Data {}", playerDao.getAllPlayers());
    }
}
