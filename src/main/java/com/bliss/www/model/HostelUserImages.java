package com.bliss.www.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "hostel_UserImages_tables")
public class HostelUserImages {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "app_seq")
    @SequenceGenerator(name = "app_seq", sequenceName = "app_sequence", allocationSize = 1, initialValue = 1)
    private Long id;

    private String name1;
    private String contentType1;
    @Lob
    private byte[] data1;

    private String name2;
    private String contentType2;
    @Lob
    private byte[] data2;

    private String name3;
    private String contentType3;
    @Lob
    private byte[] data3;

    private String role;
    private String hostelname;
    
     
}
