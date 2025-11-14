package com.nt.modal;

import java.util.List;

public class ResponseMessege {
	
	private Integer statuscode;
	private String status;
	private String messege;
  
	
	private Object data;
	
	private List<?> list;

	public Integer getStatuscode() {
		return statuscode;
	}

	public void setStatuscode(Integer statuscode) {
		this.statuscode = statuscode;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessege() {
		return messege;
	}

	public void setMessege(String messege) {
		this.messege = messege;
	}

	public Object getData() {
		return data;
	}

	public void setData(Object data) {
		this.data = data;
	}

	public List<?> getList() {
		return list;
	}

	public void setList(List<?> list) {
		this.list = list;
	}

	public ResponseMessege(Integer statuscode, String status, String messege, Object data) {
		super();
		this.statuscode = statuscode;
		this.status = status;
		this.messege = messege;
		this.data = data;
		this.list = list;
	}

	public ResponseMessege(Integer statuscode, String status, String messege) {
		super();
		this.statuscode = statuscode;
		this.status = status;
		this.messege = messege;
		this.data = data;
		this.list = list;
	}

	public ResponseMessege(Integer statuscode, String status, String messege,List<?> list) {
		super();
		this.statuscode = statuscode;
		this.status = status;
		this.messege = messege;
		this.data = data;
		this.list = list;
	}
	
}
