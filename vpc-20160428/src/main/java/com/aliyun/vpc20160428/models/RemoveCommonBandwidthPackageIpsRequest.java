// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpc20160428.models;

import com.aliyun.tea.*;

public class RemoveCommonBandwidthPackageIpsRequest extends TeaModel {
    /**
     * <p>The ID of the Internet Shared Bandwidth instance from which you want to remove public IP addresses.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cbwp-2ze2ic1xd2qeqk145****</p>
     */
    @NameInMap("BandwidthPackageId")
    public String bandwidthPackageId;

    /**
     * <p>The client token that is used to ensure idempotence. To retry a request, use the same ClientToken. To send a different request, use a different ClientToken.</p>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-426655440000</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The list of IDs of the public IP resource instances to be removed. You can specify up to 10 IDs in each request, and all IDs must correspond to the same resource type specified by IpType.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("IpInstanceIds")
    public java.util.List<String> ipInstanceIds;

    /**
     * <p>The type of the public IP resource to be removed. Valid values:</p>
     * <ul>
     * <li>EIP (default): elastic IP address.</li>
     * <li>VpcIpv6: VPC IPv6 address.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>EIP</p>
     */
    @NameInMap("IpType")
    public String ipType;

    /**
     * <p>The region ID of the Internet Shared Bandwidth instance. You can call the DescribeRegions operation to query region IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static RemoveCommonBandwidthPackageIpsRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveCommonBandwidthPackageIpsRequest self = new RemoveCommonBandwidthPackageIpsRequest();
        return TeaModel.build(map, self);
    }

    public RemoveCommonBandwidthPackageIpsRequest setBandwidthPackageId(String bandwidthPackageId) {
        this.bandwidthPackageId = bandwidthPackageId;
        return this;
    }
    public String getBandwidthPackageId() {
        return this.bandwidthPackageId;
    }

    public RemoveCommonBandwidthPackageIpsRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public RemoveCommonBandwidthPackageIpsRequest setIpInstanceIds(java.util.List<String> ipInstanceIds) {
        this.ipInstanceIds = ipInstanceIds;
        return this;
    }
    public java.util.List<String> getIpInstanceIds() {
        return this.ipInstanceIds;
    }

    public RemoveCommonBandwidthPackageIpsRequest setIpType(String ipType) {
        this.ipType = ipType;
        return this;
    }
    public String getIpType() {
        return this.ipType;
    }

    public RemoveCommonBandwidthPackageIpsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
