import java.util.ArrayList;
import java.util.List;

public class ContactDatabase {
  private ArrayList<Contact> contactList = new ArrayList<>();

  public void addContact(Contact contact) {
    contactList.add(contact);
  }

  public List<Contact> getAllContacts() {
    return contactList;
  }

  public Contact searchContact(String name) {
    for (Contact contact : contactList) {
      if (contact.getName().equalsIgnoreCase(name)) {
        return contact;
      }
    }
    return null;
  }

  public void deleteAllContacts() {
    contactList.clear();
  }

  public boolean isEmpty() {
    return contactList.isEmpty();
  }
}
