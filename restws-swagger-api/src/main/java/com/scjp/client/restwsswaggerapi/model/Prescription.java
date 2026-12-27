package com.scjp.client.restwsswaggerapi.model;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.xml.bind.annotation.XmlRootElement;


import java.util.HashMap;
import java.util.Map;

@XmlRootElement(name = "Prescription")
public class Prescription {
	private long id;
	private String description;
	private Map<Long, Medicine> prescriptions = new HashMap<Long, Medicine>();

	public Prescription() {
		init();
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@GET
	@Path("medicines/{id}/")
	public Medicine getMedicine(@PathParam("id") int medicineid) {
		System.out.println("----invoking getMedicine with id: "
				+ medicineid);
		Medicine medicine = prescriptions.get(new Long(medicineid));
		return medicine;
	}

	final void init() {
		Medicine medicine = new Medicine();
		medicine.setId(323);
		medicine.setDescription("Medicine 323");
		prescriptions.put(medicine.getId(), medicine);
	}
}
