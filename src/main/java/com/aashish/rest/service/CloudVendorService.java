package com.aashish.rest.service;

import com.aashish.rest.Model.CloudVendor;

import java.util.List;

public abstract class CloudVendorService {
    public abstract String createCloudVendor(CloudVendor cloudVendor);

    public abstract String updateCloudVendor(CloudVendor cloudVendor);

    public abstract String deleteCloudVendor(CloudVendor cloudVendor);

    public abstract String getCloudVendor(CloudVendor cloudVendor);

    public abstract String deleteCloudVendor(String cloudVendorId);

    public abstract String  getCloudVendor(String cloudVendorId);

    public abstract List<CloudVendor> getAllCloudVendors();
}
