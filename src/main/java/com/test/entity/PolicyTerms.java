package com.test.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "PolicyTerms")
public class PolicyTerms {
	
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long termId;

	    private String title;
	    private String description;

	    // Many terms belong to one policy
	    @JsonIgnore
	    @ManyToOne
	    @JoinColumn(name = "policy_id", nullable = false)
	    private Policy policy;

		public Long getTermId() {
			return termId;
		}

		public void setTermId(Long termId) {
			this.termId = termId;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public Policy getPolicy() {
			return policy;
		}

		public void setPolicy(Policy policy) {
			this.policy = policy;
		}

		@Override
		public String toString() {
			return "PolicyTerms [termId=" + termId + ", title=" + title + ", description=" + description + ", policy="
					+ policy + "]";
		}
	    
	    
	    
}
