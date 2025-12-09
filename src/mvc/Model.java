package mvc;

import java.io.Serializable;

public class Model extends Publisher implements Serializable {
	//Utilities needs these functions, add private variables implied by getters and setters

	private boolean unsavedChanges;
	private String fileName;

	public Model () {
		this.unsavedChanges = false;
		this.fileName = null;
	}

	public boolean getUnsavedChanges() {
		return this.unsavedChanges;
	}

	public String getFileName() {
		return this.fileName;
	}

	public void setFileName(String fName) {
		this.fileName = fName;
		
	}

	public void setUnsavedChanges(boolean b) {
		this.unsavedChanges=b;
		
	}

	public void changed() {
		unsavedChanges = true;
		notifySubscribers();
		System.out.println("Notifying");
	}

}
