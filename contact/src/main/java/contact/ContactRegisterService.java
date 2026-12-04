package contact;

public class ContactRegisterService {

	final private ContactDao contactDao;
	
	public ContactRegisterService(ContactDao contactDao) {
		this.contactDao = contactDao;
	}
	
	public void register(ContactSet contactSet) {
		
		String name = contactSet.getName();
		
		if (verify(name)) {
			
			contactDao.insert(contactSet);

		} else {
			
			System.out.println("The name has already registered.");
			
		}
		
	}
	
	public boolean verify(String name) {
		
		ContactSet contactSet = contactDao.select(name);
		
		return contactSet == null ? true : false;
		
	}
	
}
