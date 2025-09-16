package com.example.job.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="images")
public class ProfileImage {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	 private String fileName;
	    private String fileType;

	    @Lob
	    @Column(columnDefinition = "LONGBLOB")
	    private byte[] data;

	    private LocalDateTime uploadDate = LocalDateTime.now();

	    
	
	 @OneToOne
	  @JoinColumn(name = "user_id", referencedColumnName = "id")
	   private User user;
     
	 public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getFileName() { return fileName; }
	    public void setFileName(String fileName) { this.fileName = fileName; }

	    public String getFileType() { return fileType; }
	    public void setFileType(String fileType) { this.fileType = fileType; }

	    public byte[] getData() { return data; }
	    public void setData(byte[] data) { this.data = data; }

	    public LocalDateTime getUploadDate() { return uploadDate; }
	    public void setUploadDate(LocalDateTime uploadDate) { this.uploadDate = uploadDate; }
      
	    public User getUser() {return user;}
	    public void setUser(User user) {this.user=user;}
	    public ProfileImage() {
	    }
	    public ProfileImage(Long id,String fileName,String fileType,byte[]data,LocalDateTime uploadDate,User user) {
          	    	this.id=id;
          	    	this.fileName=fileName;
          	    	this.fileType=fileType;
          	    	this.data=data;
          	    	this.uploadDate=uploadDate;
          	    	this.user=user;
	    }
	
}
