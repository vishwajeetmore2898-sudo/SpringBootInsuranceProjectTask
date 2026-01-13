package com.test.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="PolicyDetails")
public class PolicyDetails {

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long detailId;

	    @OneToOne
	    @JoinColumn(name = "policy_id", nullable = false)
	    private Policy policy;

	    private Integer viewCount = 0;

		public Long getDetailId() {
			return detailId;
		}

		public void setDetailId(Long detailId) {
			this.detailId = detailId;
		}

		public Policy getPolicy() {
			return policy;
		}

		public void setPolicy(Policy policy) {
			this.policy = policy;
		}

		public Integer getViewCount() {
			return viewCount;
		}

		public void setViewCount(Integer viewCount) {
			this.viewCount = viewCount;
		}

		@Override
		public String toString() {
			return "PolicyDetails [detailId=" + detailId + ", policy=" + policy + ", viewCount=" + viewCount + "]";
		}
	    
	    
}
