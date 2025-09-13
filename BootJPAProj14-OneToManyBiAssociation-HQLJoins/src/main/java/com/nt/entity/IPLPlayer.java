package com.nt.entity;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "JPA_PLAYER")
@Setter
@Getter
@AllArgsConstructor
@RequiredArgsConstructor
public class IPLPlayer {
	@Id
	@SequenceGenerator(name = "gen1", sequenceName = "PID_SEQ",initialValue = 100,allocationSize = 1)
	@GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
	private Integer pid;
	@NonNull
	@Column(length = 30)
	private String pname;
	@NonNull
	@Column(length = 30)
	private String paddrs;
	@NonNull
	private Double price;
	
	
	
	@ManyToOne(targetEntity = IPLTeam.class,cascade = CascadeType.ALL)
	@JoinColumn(name = "TEAM_ID",referencedColumnName = "TID")	
	private IPLTeam team;

	@Override
	public String toString() {
		return "IPLPlayer [tid=" + pid + ", pname=" + pname + ", paddrs=" + paddrs + ", price=" + price +"]";
	}

	public IPLPlayer() {
		super();
		System.out.println("IPLTeam::0-Param Constructor");
	}
	
	
}
