package com.example.lucknow_loginpage.model;


import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;



@Entity
@Table(name = "lucknow_cwr_jalkal_updated_images")
public class CWRJalkalLucknowUpdatedImagesModal {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    // foreign key to main table
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "cwr_id", nullable = false)
	    private CWRJalkalLucknowUpdatedModal cwr;

	    @Column(name = "image_path")
	    private String imagePath;

	    @Column(name = "image_order")
	    private Integer imageOrder;

	    @Column(name = "created_by")
	    private String createdBy;

	    @Column(name = "created_at")
	    private LocalDateTime createdAt;

	    @PrePersist
	    protected void onCreate() {
	        this.createdAt = LocalDateTime.now();
	    }

	    @Column(name = "latitude")
	    private Double latitude;

	    @Column(name = "longitude")
	    private Double longitude;
	    
		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public CWRJalkalLucknowUpdatedModal getCWR() {
			return cwr;
		}

		public void setCWR(CWRJalkalLucknowUpdatedModal cwr) {
			this.cwr = cwr;
		}

		public String getImagePath() {
			return imagePath;
		}

		public void setImagePath(String imagePath) {
			this.imagePath = imagePath;
		}

		public Integer getImageOrder() {
			return imageOrder;
		}

		public void setImageOrder(Integer imageOrder) {
			this.imageOrder = imageOrder;
		}

		public String getCreatedBy() {
			return createdBy;
		}

		public void setCreatedBy(String createdBy) {
			this.createdBy = createdBy;
		}

		public LocalDateTime getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}

		 public Double getLatitude() {
			return latitude;
		}

		public void setLatitude(Double latitude) {
			this.latitude = latitude;
		}

		public Double getLongitude() {
			return longitude;
		}

		public void setLongitude(Double longitude) {
			this.longitude = longitude;
		}

		 @Override
		    public String toString() {
		        return "CWRJalkalUpdatedImages{" +
		                "id=" + id +
		                ", cwrId=" + (cwr != null ? cwr.getId() : null) +
		                ", imagePath='" + imagePath + '\'' +
		                ", imageOrder=" + imageOrder +
		                ", createdBy='" + createdBy + '\'' +
		                ", createdAt=" + createdAt +
		                ", latitude=" + latitude +
		                ", longitude=" + longitude +
		                '}';
		    } 
	}
