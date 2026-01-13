package com.test.entity;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "Policy")
public class Policy {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long policyId;
	private String policyName;
	private String policyType;
	private Double coverageAmount;
	private Double premiumAmount;
	private Integer tenureInYears;
	@Column(nullable = false)
	private LocalDate createdDate;

	@ManyToOne
	@JoinColumn(name = "category_id", nullable = false)
	private PolicyCategory category;

	public PolicyCategory getCategory() {
		return category;
	}

	public void setCategory(PolicyCategory category) {
		this.category = category;
	}

	@OneToMany(mappedBy = "policy", cascade = CascadeType.ALL)
	@JsonIgnoreProperties("policy")
	private List<PolicyTerms> terms;


	public List<PolicyTerms> getTerms() {
		return terms;
	}

	public void setTerms(List<PolicyTerms> terms) {
		this.terms = terms;
	}

	@PrePersist
	public void onCreate() {
		this.createdDate = LocalDate.now();
	}

	public long getPolicyId() {
		return policyId;
	}

	public void setPolicyId(Long policyId) {
		this.policyId = policyId;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

	public String getPolicyType() {
		return policyType;
	}

	public void setPolicyType(String policyType) {
		this.policyType = policyType;
	}

	public Double getCoverageAmount() {
		return coverageAmount;
	}

	public void setCoverageAmount(Double coverageAmount) {
		this.coverageAmount = coverageAmount;
	}

	public Double getPremiumAmount() {
		return premiumAmount;
	}

	public void setPremiumAmount(Double premiumAmount) {
		this.premiumAmount = premiumAmount;
	}

	public Integer getTenureInYears() {
		return tenureInYears;
	}

	public void setTenureInYears(Integer tenureInYears) {
		this.tenureInYears = tenureInYears;
	}

	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}
	
	public void addTerm(PolicyTerms term) {
	    term.setPolicy(this);
	    this.terms.add(term);
	}

	@Override
	public String toString() {
		return "Policy [policyId=" + policyId + ", policyName=" + policyName + ", policyType=" + policyType
				+ ", coverageAmount=" + coverageAmount + ", premiumAmount=" + premiumAmount + ", tenureInYears="
				+ tenureInYears + ", createdDate=" + createdDate + ", category=" + category + ", terms=" + terms + "]";
	}
}
