package com.nt.entity.prodentity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@Table(name = "MDB_OFFERS")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
public class Offers {
	@Id
	@SequenceGenerator(name = "gen1",sequenceName = "OFFER_ID_SEQ1",initialValue = 1000,allocationSize = 1)
	@GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
	private Integer offerid;
	@NonNull
	@Column(length = 30)
	private String pname;
	@NonNull
	private Double discount;
	@NonNull
	private LocalDateTime expireDate;
	
}
