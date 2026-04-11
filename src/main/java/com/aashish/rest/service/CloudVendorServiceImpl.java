package com.aashish.rest.service;

import com.aashish.rest.Model.CloudVendor;
import com.aashish.rest.repository.CloudVendorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CloudVendorServiceImpl extends CloudVendorService{
    CloudVendorRepository cloudVendorRepository;
    public CloudVendorServiceImpl(CloudVendorRepository cloudVendorRepository) {
        this.cloudVendorRepository = cloudVendorRepository;
    }
    @Override
    public String createCloudVendor(CloudVendor cloudVendor){
        cloudVendorRepository.save(cloudVendor);
        return "success";
    }
    @Override
    public String updateCloudVendor(CloudVendor cloudVendor){
        cloudVendorRepository.save(cloudVendor);
        return "success";

    }
    @Override
    public String deleteCloudVendor(String cloudVendorId){
        cloudVendorRepository.deleteById(cloudVendorId);
        return "success";
    }
    @Override
    public CloudVendor getCloudVendor(String cloudVendorId){
        return cloudVendorRepository.findById(cloudVendorId).get();
    }
    @Override
    public List<CloudVendor> getAllCloudVendors(){
        return cloudVendorRepository.findAll();
    }

}
