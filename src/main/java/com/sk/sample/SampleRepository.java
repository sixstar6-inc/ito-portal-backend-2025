package com.sk.sample;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SampleRepository {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	private String ALL_QUERY = 
			"select sample_id, name, use_yn, amount, create_dt, update_dt from samples";
	
	private String ONE_QUERY = 
			"select sample_id, name, use_yn, amount, create_dt, update_dt from samples where sample_id = ?";
	
	private String UPDATE_QUERY = 
			"update samples set name = ? where sample_id = ?";
	
	private String INSERT_QUERY = 
			"insert into samples(name, use_yn, amount) values(?,?,?)";

	public List<SampleDto> selectAll() {
		return jdbcTemplate.query(ALL_QUERY, (rs, row) -> {
			return new SampleDto(rs.getInt("sample_id")
					           , rs.getString("name")
					           , rs.getString("use_yn")
					           , rs.getLong("amount")
					           , rs.getTimestamp("create_dt").toLocalDateTime()
					           , rs.getTimestamp("update_dt").toLocalDateTime());
		});
	}
	
	public Optional<SampleDto> selectOneBy(int sampleId) {
		return jdbcTemplate.query(ONE_QUERY, (rs, row) -> {
			return new SampleDto(rs.getInt("sample_id")
					           , rs.getString("name")
					           , rs.getString("use_yn")
					           , rs.getLong("amount")
					           , rs.getTimestamp("create_dt").toLocalDateTime()
					           , rs.getTimestamp("update_dt").toLocalDateTime());
		}, sampleId).stream().findAny();
	}
	
	public void update(String name, int sampleId) {
		jdbcTemplate.update(UPDATE_QUERY, name, sampleId);
	}
	
	public void insert(SampleDto dto) {
		jdbcTemplate.update(INSERT_QUERY, dto.getName(), dto.getUseYn(), dto.getAmount());
	}
}