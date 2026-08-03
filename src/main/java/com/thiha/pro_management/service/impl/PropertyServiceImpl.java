package com.thiha.pro_management.service.impl;

import com.thiha.pro_management.conventer.PropertyConventer;
import com.thiha.pro_management.dto.PropertyDTO;
import com.thiha.pro_management.entity.PropertyEntity;
import com.thiha.pro_management.entity.UserEntity;
import com.thiha.pro_management.exception.BusinessException;
import com.thiha.pro_management.exception.ErrorModel;
import com.thiha.pro_management.repository.PropertyRepository;
import com.thiha.pro_management.repository.UserRepository;
import com.thiha.pro_management.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PropertyServiceImpl implements PropertyService {

    @Value("${pws.dummy:}")
    private String dummy;

    @Value("${spring.datasource.url:}")
    private String dbUrl;

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private PropertyConventer propertyConventer;

    @Autowired
    private UserRepository userRepository;

    @Override
    public PropertyDTO saveProperty(PropertyDTO propertyDTO) {

        Optional<UserEntity> optUe = userRepository.findById(propertyDTO.getUserId());

        PropertyDTO dto;
        if (optUe.isPresent()) {
            PropertyEntity pe = propertyConventer.convertDTOtoEntity(propertyDTO);
            pe.setUserEntity(optUe.get());
            pe = propertyRepository.save(pe);

            dto = propertyConventer.convertEntitytoDTO(pe);

        } else {
            List<ErrorModel> errorModelList = new ArrayList<>();
            ErrorModel errorModel = new ErrorModel();
            errorModel.setCode("USER_ID_NOT_EXIT");
            errorModel.setMessage("User does not exit");
            errorModelList.add(errorModel);

            throw new BusinessException(errorModelList);
        }
        return dto;
    }

    @Override
    public List<PropertyDTO> getAllProperties() {

        System.out.println("Inside service " + dummy);

        System.out.println("Inside service " + dbUrl);

        //System.out.println(dbUrl);

        List<PropertyEntity> listofProps = (List<PropertyEntity>) propertyRepository.findAll();

        List<PropertyDTO> propList = new ArrayList<>();
        for( PropertyEntity pe : listofProps){
            PropertyDTO dto =  propertyConventer.convertEntitytoDTO(pe);
            propList.add(dto);
        }
        return propList;
    }

    @Override
    public List<PropertyDTO> getAllPropertiesForUser(Long userId) {
        List<PropertyEntity> listofProps = (List<PropertyEntity>) propertyRepository.findAllByUserEntityId(userId);

        List<PropertyDTO> propList = new ArrayList<>();
        for( PropertyEntity pe : listofProps){
            PropertyDTO dto =  propertyConventer.convertEntitytoDTO(pe);
            propList.add(dto);
        }
        return propList;
    }

    @Override
    public PropertyDTO updateProperty(PropertyDTO propertyDTO, Long propertyId) {

      Optional<PropertyEntity> optEn = propertyRepository.findById(propertyId);

      PropertyDTO dto = null;

      if(optEn.isPresent()){
          PropertyEntity pe = optEn.get();//data from database
          //pe.setId(propertyDTO.getId());
          pe.setTitle(propertyDTO.getTitle());
          pe.setAddress(propertyDTO.getAddress());
//          pe.setOwnerEmail(propertyDTO.getOwnerEmail());
//          pe.setOwnerName(propertyDTO.getOwnerName());
          pe.setPrice(propertyDTO.getPrice());
          pe.setDescription(propertyDTO.getDescription());
          dto = propertyConventer.convertEntitytoDTO(pe);

          propertyRepository.save(pe);
      }
        return dto;
    }

    @Override
    public PropertyDTO updatePropertyDescription(PropertyDTO propertyDTO, Long propertyId) {

        Optional<PropertyEntity> optEn = propertyRepository.findById(propertyId);

        PropertyDTO dto = null;

        if(optEn.isPresent()){
            PropertyEntity pe = optEn.get();//data from database
            pe.setDescription(propertyDTO.getDescription());
            dto = propertyConventer.convertEntitytoDTO(pe);
            propertyRepository.save(pe);
        }

        return dto;
    }

    @Override
    public PropertyDTO updatePropertyPrice(PropertyDTO propertyDTO, Long propertyId) {

        Optional<PropertyEntity> optEn = propertyRepository.findById(propertyId);

        PropertyDTO dto = null;

        if(optEn.isPresent()){
            PropertyEntity pe = optEn.get();//data from database
            pe.setPrice(propertyDTO.getPrice());
            dto = propertyConventer.convertEntitytoDTO(pe);

            propertyRepository.save(pe);
        }
        return dto;
    }

    @Override
    public void deleteProperty(Long propertyId) {
        propertyRepository.deleteById(propertyId);

    }


}
