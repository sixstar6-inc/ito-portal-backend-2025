package com.sk.sample;

import java.time.LocalDateTime;

public class SampleDto {
	
	private int sampleId;
	private String name;
	private String useYn;
	private long amount;
	private LocalDateTime createDt;
	private LocalDateTime updateDt;
	
	public SampleDto(int sampleId, String name, String useYn, long amount, LocalDateTime createDt,
			LocalDateTime updateDt) {
		this.sampleId = sampleId;
		this.name = name;
		this.useYn = useYn;
		this.amount = amount;
		this.createDt = createDt;
		this.updateDt = updateDt;
	}
	
	public static SampleDto createInsertSampleDto(String name, String useYn, int amount) {
		return new SampleDto(0, name, useYn, amount, null, null);
	}
	
	public int getSampleId() {
		return sampleId;
	}
	public String getName() {
		return name;
	}
	public String getUseYn() {
		return useYn;
	}
	public long getAmount() {
		return amount;
	}
	public LocalDateTime getCreateDt() {
		return createDt;
	}
	public LocalDateTime getUpdateDt() {
		return updateDt;
	}
	public void setSampleId(int sampleId) {
		this.sampleId = sampleId;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setUseYn(String useYn) {
		this.useYn = useYn;
	}
	public void setAmount(long amount) {
		this.amount = amount;
	}
	public void setCreateDt(LocalDateTime createDt) {
		this.createDt = createDt;
	}
	public void setUpdateDt(LocalDateTime updateDt) {
		this.updateDt = updateDt;
	}
	@Override
	public String toString() {
		return "SampleDto [sampleId=" + sampleId + ", name=" + name + ", useYn=" + useYn + ", amount=" + amount
				+ ", createDt=" + createDt + ", updateDt=" + updateDt + "]";
	}
}