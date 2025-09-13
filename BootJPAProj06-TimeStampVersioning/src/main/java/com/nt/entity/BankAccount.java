package com.nt.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.lang.NonNull;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class BankAccount {
	
	@SequenceGenerator(name="gen1",sequenceName="acno_seq",initialValue=1000000000,allocationSize=1)
	@GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)
	@Id
	private Long acno;
	@NonNull
	@Column(length = 30)
	private String owner;
	@NonNull
	@Column(length = 30)
	private String type;
	@NonNull
	private Double balance;
	
	@Version
	private int updateCount;
	@CreationTimestamp
	@Column(updatable=false,insertable = true)
	private LocalDateTime createdOn;
	@UpdateTimestamp
	@Column(updatable = true,insertable = false)
	private LocalDateTime lastUpdatedOn;
	@Column(length = 10)
	private String activeSW="Active";
	@Column(length = 20,updatable = true,insertable = false)
	private String createdBy;
	@Column(length = 20,updatable = true,insertable = false)
	private String updatedBy;
}
