package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class anroiduser {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String title;
	private String section1;
	private String section2;
	private String section3;
	private String featured;
	private String src1;
	private String alt1;
	private String src2;
	private String alt2;
	private String src3;
	private String alt3;
	private String src4;
	private String alt4;
	private String src5;
	private String alt5;
	private String src6;
	private String alt6;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getSection1() {
		return section1;
	}
	public void setSection1(String section1) {
		this.section1 = section1;
	}
	public String getSection2() {
		return section2;
	}
	public void setSection2(String section2) {
		this.section2 = section2;
	}
	public String getSection3() {
		return section3;
	}
	public void setSection3(String section3) {
		this.section3 = section3;
	}
	public String getFeatured() {
		return featured;
	}
	public void setFeatured(String featured) {
		this.featured = featured;
	}
	public String getSrc1() {
		return src1;
	}
	public void setSrc1(String src1) {
		this.src1 = src1;
	}
	public String getAlt1() {
		return alt1;
	}
	public void setAlt1(String alt1) {
		this.alt1 = alt1;
	}
	public String getSrc2() {
		return src2;
	}
	public void setSrc2(String src2) {
		this.src2 = src2;
	}
	public String getAlt2() {
		return alt2;
	}
	public void setAlt2(String alt2) {
		this.alt2 = alt2;
	}
	public String getSrc3() {
		return src3;
	}
	public void setSrc3(String src3) {
		this.src3 = src3;
	}
	public String getAlt3() {
		return alt3;
	}
	public void setAlt3(String alt3) {
		this.alt3 = alt3;
	}
	public String getSrc4() {
		return src4;
	}
	public void setSrc4(String src4) {
		this.src4 = src4;
	}
	public String getAlt4() {
		return alt4;
	}
	public void setAlt4(String alt4) {
		this.alt4 = alt4;
	}
	public String getSrc5() {
		return src5;
	}
	public void setSrc5(String src5) {
		this.src5 = src5;
	}
	public String getAlt5() {
		return alt5;
	}
	public void setAlt5(String alt5) {
		this.alt5 = alt5;
	}
	public String getSrc6() {
		return src6;
	}
	public void setSrc6(String src6) {
		this.src6 = src6;
	}
	public String getAlt6() {
		return alt6;
	}
	public void setAlt6(String alt6) {
		this.alt6 = alt6;
	}
	public anroiduser() {
		super();
		// TODO Auto-generated constructor stub
	}
	public anroiduser(Integer id, String title, String section1, String section2, String section3, String featured,
			String src1, String alt1, String src2, String alt2, String src3, String alt3, String src4, String alt4,
			String src5, String alt5, String src6, String alt6) {
		super();
		this.id = id;
		this.title = title;
		this.section1 = section1;
		this.section2 = section2;
		this.section3 = section3;
		this.featured = featured;
		this.src1 = src1;
		this.alt1 = alt1;
		this.src2 = src2;
		this.alt2 = alt2;
		this.src3 = src3;
		this.alt3 = alt3;
		this.src4 = src4;
		this.alt4 = alt4;
		this.src5 = src5;
		this.alt5 = alt5;
		this.src6 = src6;
		this.alt6 = alt6;
	}
	
	

}
