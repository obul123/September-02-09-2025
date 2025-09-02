package com.projectOne.projectOne.entities;

import java.util.List;

public class PaginationStucture<T> {
	
	private int pageNum;
	private int pageSize;
	private int totalNoOfPages;
	private int totalNoOfRecords;
	private char hasNext;
	private List<T> data;
	public PaginationStucture() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getPageNum() {
		return pageNum;
	}
	public void setPageNum(int pageNum) {
		this.pageNum = pageNum;
	}
	public int getPageSize() {
		return pageSize;
	}
	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}
	public int getTotalNoOfPages() {
		return totalNoOfPages;
	}
	public void setTotalNoOfPages(int totalNoOfPages) {
		this.totalNoOfPages = totalNoOfPages;
	}
	public int getTotalNoOfRecords() {
		return totalNoOfRecords;
	}
	public void setTotalNoOfRecords(int totalNoOfRecords) {
		this.totalNoOfRecords = totalNoOfRecords;
	}
	public char getHasNext() {
		return hasNext;
	}
	public void setHasNext(char hasNext) {
		this.hasNext = hasNext;
	}
	public List<T> getData() {
		return data;
	}
	public void setData(List<T> data) {
		this.data = data;
	}
	@Override
	public String toString() {
		return "PaginationStucture [pageNum=" + pageNum + ", pageSize=" + pageSize + ", totalNoOfPages="
				+ totalNoOfPages + ", totalNoOfRecords=" + totalNoOfRecords + ", hasNext=" + hasNext + ", data=" + data
				+ "]";
	}
	
	

}
