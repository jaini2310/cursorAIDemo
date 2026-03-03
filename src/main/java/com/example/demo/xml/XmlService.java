package com.example.demo.xml;
import com.example.demo.Entity.User;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import org.springframework.stereotype.Service;
import java.io.InputStream;
import java.io.File;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Service
public class XmlService {

    private static final String FILE_PATH = "users.xml";

    public void saveUsersToXml(List<User> users) throws JAXBException{
        JAXBContext context = JAXBContext.newInstance(UserListWrapper.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT,true);

        UserListWrapper wrapper = new UserListWrapper();
        marshaller.marshal(wrapper,new File(FILE_PATH));
    }

    public List<User> loadUsersFromXml(InputStream inputStream) throws JAXBException{
        JAXBContext context = JAXBContext.newInstance(UserListWrapper.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();
        UserListWrapper wrapper = (UserListWrapper) unmarshaller.unmarshal(inputStream);
        if(wrapper==null||wrapper.getUsers()==null||wrapper.getUsers().isEmpty()){
            throw new JAXBException("File not found or empty.");
        }
        return wrapper.getUsers();
    }
}
