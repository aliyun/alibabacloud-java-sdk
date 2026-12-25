// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetServerlessAuthSummaryRequest extends TeaModel {
    /**
     * <p>The region ID of the application.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("AppRegionId")
    public String appRegionId;

    /**
     * <p>The server type. Valid values:</p>
     * <ul>
     * <li><strong>RunD</strong></li>
     * <li><strong>ECI</strong>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>RunD</p>
     */
    @NameInMap("MachineType")
    public String machineType;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The cloud service to which the resource belongs. Valid values:</p>
     * <ul>
     * <li><strong>ASK</strong></li>
     * <li><strong>SAE</strong></li>
     * <li><strong>ACS</strong>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SAE</p>
     */
    @NameInMap("VendorType")
    public String vendorType;

    public static GetServerlessAuthSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        GetServerlessAuthSummaryRequest self = new GetServerlessAuthSummaryRequest();
        return TeaModel.build(map, self);
    }

    public GetServerlessAuthSummaryRequest setAppRegionId(String appRegionId) {
        this.appRegionId = appRegionId;
        return this;
    }
    public String getAppRegionId() {
        return this.appRegionId;
    }

    public GetServerlessAuthSummaryRequest setMachineType(String machineType) {
        this.machineType = machineType;
        return this;
    }
    public String getMachineType() {
        return this.machineType;
    }

    public GetServerlessAuthSummaryRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetServerlessAuthSummaryRequest setVendorType(String vendorType) {
        this.vendorType = vendorType;
        return this;
    }
    public String getVendorType() {
        return this.vendorType;
    }

}
