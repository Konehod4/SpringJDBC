package org.example.tennisplayer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class PlayerDao {
    @Autowired
    JdbcTemplate jdbcTemplate;

    private static final class PlayerMapper implements RowMapper <Player> {

        public Player mapRow(ResultSet resultSet, int rowNum) throws SQLException {
            Player player = new Player();
            player.setId(resultSet.getInt("id"));
            player.setName(resultSet.getString("name"));
            player.setNationality(resultSet.getString("nationality"));
            player.setBirthDate(resultSet.getDate("birth_date"));
            player.setTitles(resultSet.getInt("titles"));
            return player;
        }

    }

    public List<Player> getAllPlayers(){
        String sql = "SELECT * FROM Player";
        return jdbcTemplate.query(sql, new PlayerMapper());
    }
    public Player getPlayerById(int id){
        String sql = "SELECT * FROM Player WHERE ID = ?";
        return jdbcTemplate.queryForObject(sql, new PlayerMapper(), new Object[] {id});
    }

    public int insertPlayer(Player player){
        String sql = "INSERT INTO PLAYER (ID, Name, Nationality, Birth_date, Titles) VALUES (?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, new Object[]{player.getId(), player.getName(), player.getNationality(), player.getBirthDate(), player.getTitles()});

    }
    public int updatePlayer(Player player){
        String sql = "UPDATE PLAYER SET Name = ?, Nationality = ?, Birth_date = ?, Titles = ? WHERE ID = ?";
        return jdbcTemplate.update(sql, new Object[]{ player.getName(), player.getNationality(), player.getBirthDate(), player.getTitles() , player.getId()});

    }
    public int deletePlayer(int id){
        String sql = "DELETE FROM Player WHERE ID = ?";
        return jdbcTemplate.update(sql, new Object[] {id});
    }

    public void createTable(){
        String sql = "CREATE TABLE TOURNAMENT(ID INTEGER)";
        jdbcTemplate.execute(sql);
    }


}
