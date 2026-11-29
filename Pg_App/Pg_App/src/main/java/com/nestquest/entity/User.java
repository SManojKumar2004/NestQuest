package com.nestquest.entity;

import java.util.List;

import com.nestquest.enums.Role;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer userId;

	private String name;

	@Column(unique = true)
	private String email;

	private String password;
	
	@Column(unique = true)
	private String phone;

	@Enumerated(EnumType.STRING)
	private Role role;

	@OneToMany(mappedBy = "owner")
	private List<Property> properties;

	@OneToMany(mappedBy = "tenant")
	private List<Review> reviews;

	@OneToMany(mappedBy = "raisedBy")
	private List<Complaint> complaints;

	@OneToMany(mappedBy = "tenant")
	private List<Booking> bookings;

	@Column(nullable = false)
	private Boolean isActive = true;
}
